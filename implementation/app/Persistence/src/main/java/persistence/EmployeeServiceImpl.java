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

                if (!employeeRoles.containsKey(roleResult.getInt(1))) {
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
                    throw PersistenceDatabaseQueryException.stateError(roleQuery);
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
        ArrayList<EmployeeRole> roles = new ArrayList<>();

        String roleQuery = "SELECT role FROM ais.roles_for_employee(?)";
        try {
            PreparedStatement roleStatement = connection.prepareStatement(roleQuery);
            roleStatement.setInt(1, id);
            ResultSet roleResult = roleStatement.executeQuery();

            while (roleResult.next()) {
                roles.add(EmployeeRole.valueOf(roleResult.getString(0)));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(roleQuery);
        }

        String employeeQuery = "SELECT firstname, lastname FROM ais.employees WHERE id = ? LIMIT 1";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setInt(1, id);
            ResultSet employeeResult = employeeStatement.executeQuery();

            if (employeeResult.next()) {
                firstname = employeeResult.getString(1);
                lastname = employeeResult.getString(2);
            } else {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        return new Employee(id, firstname, lastname, roles);
    }

    @Override
    public Employee insert(Employee employee) throws PersistenceDatabaseException {
        if (employee == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (employee.id == null) {
            throw new IllegalArgumentException("ID provided");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String employeeQuery = "INSERT INTO ais.employees (firstname, lastname) VALUES(?, ?)";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setString(1, employee.getFirstname());
            employeeStatement.setString(2, employee.getLastname());
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }

        String userQuery = "CREATE USER ? WITH PASSWORD ?";
        try {
            PreparedStatement userStatement = connection.prepareStatement(userQuery);
            userStatement.setString(1, "employee_" + employee.getId());
            userStatement.setString(2, employee.password);
            userStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(userQuery);
        }

        String roleQuery = "GRANT ? TO ?";
        for (EmployeeRole role : employee.getRoles()) {
            try {
                PreparedStatement roleStatement = connection.prepareStatement(roleQuery);
                roleStatement.setString(1, "ais_" + role.name().toLowerCase());
                roleStatement.setString(2, "employee_" + employee.getId());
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
            employeeStatement.setString(1, employee.getFirstname());
            employeeStatement.setString(2, employee.getLastname());
            employeeStatement.setInt(3, employee.getId());

            if (employeeStatement.executeUpdate() == 0) {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }
    }

    @Override
    public void deleteById(int id) throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        String employeeQuery = "DELETE FROM ais.employees WHERE id = ?";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(employeeQuery);
            employeeStatement.setInt(1, id);

            if (employeeStatement.executeUpdate() != 0) {
                throw PersistenceDatabaseQueryException.resultError(employeeQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(employeeQuery);
        }
    }
}
