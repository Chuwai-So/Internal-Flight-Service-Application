package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private final Persistence persistence;

    EmployeeServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Employee> getAll() throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Employee> employees = new ArrayList<>();
        HashMap<Integer, List<EmployeeRole>> employeeRoles = new HashMap<>();

        String roleQuery = "SELECT employee, role FROM ais.roles_for_employees() ORDER BY employee";
        try {
            Statement roleStatement = connection.createStatement();
            ResultSet roleResult = roleStatement.executeQuery(roleQuery);

            while (roleResult.next()) {
                Integer employee = roleResult.getInt(1);
                String role = roleResult.getString(2);

                if (!employeeRoles.containsKey(employee)) {
                    employeeRoles.put(employee, new ArrayList<>());
                }
                employeeRoles.get(employee).add(EmployeeRole.valueOf(role.toUpperCase()));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(roleQuery);
        }

        String employeeQuery = "SELECT id, firstname, lastname FROM ais.employees ORDER BY id";
        try {
            Statement employeeStatement = connection.createStatement();
            ResultSet employeeResult = employeeStatement.executeQuery(employeeQuery);

            while (employeeResult.next()) {
                Integer id = employeeResult.getInt(1);
                String firstname = employeeResult.getString(2);
                String lastname = employeeResult.getString(3);

                if (!employeeRoles.containsKey(id)) {
                    throw PersistenceDatabaseQueryException.stateError(employeeQuery);
                }

                employees.add(new Employee(id, firstname, lastname, employeeRoles.get(id)));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        return employees;
    }

    @Override
    public Employee getById(int id) throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        String firstname;
        String lastname;
        List<EmployeeRole> roles = new ArrayList<>();

        String employeeQuery = "SELECT firstname, lastname FROM ais.employees WHERE id = ? LIMIT 1";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setInt(1, id);
            ResultSet employeeResult = employeeStatement.executeQuery();

            if (employeeResult.next()) {
                firstname = employeeResult.getString(1);
                lastname = employeeResult.getString(2);
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        String roleQuery = "SELECT role FROM ais.roles_for_employee(" + id + ")";
        try {
            PreparedStatement roleStatement = connection.prepareStatement(roleQuery);
            ResultSet roleResult = roleStatement.executeQuery();

            while (roleResult.next()) {
                roles.add(EmployeeRole.valueOf(roleResult.getString(1).toUpperCase()));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(roleQuery);
        }

        return new Employee(id, firstname, lastname, roles);
    }

    private Employee getLast() throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        int id;
        String firstname;
        String lastname;
        ArrayList<EmployeeRole> roles = new ArrayList<>();

        String employeeQuery = "SELECT id, firstname, lastname FROM ais.employees ORDER BY id DESC LIMIT 1";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            ResultSet employeeResult = employeeStatement.executeQuery();

            if (employeeResult.next()) {
                id = employeeResult.getInt(1);
                firstname = employeeResult.getString(2);
                lastname = employeeResult.getString(3);
            } else {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        String roleQuery = "SELECT role FROM ais.roles_for_employee(" + id + ")";
        try {
            PreparedStatement roleStatement = connection.prepareStatement(roleQuery);
            ResultSet roleResult = roleStatement.executeQuery();

            while (roleResult.next()) {
                roles.add(EmployeeRole.valueOf(roleResult.getString(1).toUpperCase()));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(roleQuery);
        }

        return new Employee(id, firstname, lastname, roles);
    }

    @Override
    public Employee insert(Employee employee) throws PersistenceDatabaseException {
        if (employee == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (employee.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        if (employee.password == null) {
            throw new IllegalArgumentException("No password provided");
        }

        if (employee.roles == null || employee.roles.isEmpty()) {
            throw new IllegalArgumentException("No role(s) provided");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String employeeQuery = "INSERT INTO ais.employees (firstname, lastname) VALUES(?, ?)";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setString(1, employee.firstname);
            employeeStatement.setString(2, employee.lastname);
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        employee.id = getLast().id;

        String userQuery = "CREATE USER employee_" + employee.id + " WITH PASSWORD '" + employee.password + "'";
        try {
            PreparedStatement userStatement = connection.prepareStatement(userQuery);
            userStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(userQuery);
        }

        for (EmployeeRole role : employee.getRoles()) {
            String roleQuery = "GRANT ais_" + role.name().toLowerCase() + " TO employee_" + employee.id;
            try {
                PreparedStatement roleStatement = connection.prepareStatement(roleQuery);
                roleStatement.executeUpdate();
            } catch (SQLException e) {
                throw PersistenceDatabaseQueryException.queryError(roleQuery);
            }
        }

        return getById(employee.getId());
    }

    @Override
    public void updateById(Employee employee) throws PersistenceDatabaseException {
        if (employee == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (employee.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String employeeQuery = "UPDATE ais.employees SET firstname = ?, lastname = ? WHERE id = ?";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setInt(3, employee.getId());
            employeeStatement.setString(1, employee.getFirstname());
            employeeStatement.setString(2, employee.getLastname());

            if (employeeStatement.executeUpdate() != 1) {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        if (employee.roles != null) {
            for (EmployeeRole role : EmployeeRole.values()) {
                String roleRevokeQuery = "REVOKE ais_" + role.name().toLowerCase() + " FROM employee_" + employee.id;
                try {
                    PreparedStatement roleStatement = connection.prepareStatement(roleRevokeQuery);
                    roleStatement.executeUpdate();
                } catch (SQLException e) {
                    throw PersistenceDatabaseQueryException.queryError(roleRevokeQuery);
                }
            }

            for (EmployeeRole role : employee.roles) {
                String roleGrantQuery = "GRANT ais_" + role.name().toLowerCase() + " TO employee_" + employee.id;
                try {
                    PreparedStatement roleStatement = connection.prepareStatement(roleGrantQuery);
                    roleStatement.executeUpdate();
                } catch (SQLException e) {
                    throw PersistenceDatabaseQueryException.queryError(roleGrantQuery);
                }
            }
        }

        if (employee.password != null) {
            String userQuery = "ALTER USER employee_" + employee.id + " WITH PASSWORD '" + employee.password + "'";
            try {
                PreparedStatement userStatement = connection.prepareStatement(userQuery);
                userStatement.executeUpdate();
            } catch (SQLException e) {
                throw PersistenceDatabaseQueryException.queryError(userQuery);
            }
        }
    }

    @Override
    public void deleteById(int id) throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        String employeeQuery = "DELETE FROM ais.employees WHERE id = ?";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setInt(1, id);

            if (employeeStatement.executeUpdate() != 1) {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }
    }
}
