package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    @Override
    public List<Employee> getAll() {
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();

            HashMap<Integer, ArrayList<EmployeeRole>> rolesMap = new HashMap<>();
            String selectEmployeeRoles = "SELECT employee, role FROM ais.roles_for_employees();";
            ResultSet resultSetRoles = statement.executeQuery(selectEmployeeRoles);
            while (resultSetRoles.next()) {
                if (!rolesMap.containsKey(resultSetRoles.getInt(0))) {
                    ArrayList<EmployeeRole> employeeRolesList = new ArrayList<EmployeeRole>();
                    rolesMap.put(resultSetRoles.getInt(0), employeeRolesList);
                }
                rolesMap.get(resultSetRoles.getInt(0)).add(EmployeeRole.valueOf(resultSetRoles.getString(1)));
            }
            List<Employee> employees = new ArrayList<>();
            String selectEmployees = "SELECT id, firstname, lastname FROM ais.employee";
            ResultSet resultSetEmployee = statement.executeQuery(selectEmployees);
            while (resultSetEmployee.next()) {
                employees.add(new Employee(resultSetEmployee.getInt(0), resultSetEmployee.getString(1), resultSetEmployee.getString(2), rolesMap.get(resultSetEmployee.getInt(0))));
            }
            return employees;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public Employee getById(int id) {
        try {
            Connection connection = DatabaseProvider.getConnection();
            String preparedSelectEmployee = "SELECT firstname, lastname FROM ais.employee WHERE id = ?";
            PreparedStatement selectEmployee = connection.prepareStatement(preparedSelectEmployee);
            selectEmployee.setInt(1, id);
            ResultSet resultSetEmployee = selectEmployee.executeQuery();

            String preparedSelectEmployeeRole = "SELECT role FROM ais.roles_for_employees() WHERE employee = ?;";
            PreparedStatement selectEmployeeRole = connection.prepareStatement(preparedSelectEmployeeRole);
            selectEmployeeRole.setInt(1, id);
            ResultSet resultSetRoles = selectEmployeeRole.executeQuery();
            ArrayList<EmployeeRole> employeeRolesList = new ArrayList<EmployeeRole>();

            while (resultSetRoles.next()) {
                employeeRolesList.add(EmployeeRole.valueOf(resultSetRoles.getString(0)));
            }
            
            return new Employee(id, resultSetEmployee.getString(0), resultSetEmployee.getString(1), employeeRolesList);

        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public Employee insert(Employee employee) {
        if (employee.id != null) {
            throw new IllegalArgumentException("ID provided");
        }
        try {
            Connection connection = DatabaseProvider.getConnection();
            String preparedInsertEmployee = "INSERT INTO ais.employee (firstname, lastname) VALUES(?, ?)";
            PreparedStatement insertEmployee = connection.prepareStatement(preparedInsertEmployee);
            insertEmployee.setString(1, employee.getFirstname());
            insertEmployee.setString(2, employee.getLastname());

            String preparedCreateRole = "CREATE ROLE ? WITH PASSWORD ?";
            PreparedStatement createRole = connection.prepareStatement(preparedCreateRole);
            createRole.setString(1, "employee_" + employee.getId());
            createRole.setString(2, employee.password);
            PreparedStatement grantRoles = connection.prepareStatement(preparedCreateRole);
            String preparedGrantRoles = "";
            for (int i = 0; i < employee.getRoles().size(); i++) {
                preparedGrantRoles += "GRANT ? TO ? ; ";
            }
            int index = 1;
            for (EmployeeRole role : employee.getRoles()) {
                grantRoles.setString(index, "ais_" + role.name().toLowerCase());
                index++;
                grantRoles.setString(index, "employee_" + employee.getId());
                index++;
            }
            if (createRole.executeUpdate() == 0 || grantRoles.executeUpdate() == 0) {
                throw new IllegalArgumentException("Creating role and granting roles not successful");
            }
            if (insertEmployee.executeUpdate() == 0) { //is there -1 oder smth possible?
                throw new IllegalArgumentException("Insert not successful");
            }
            // do we want to receive the inserted employee (with the auto-created id)?
            return employee;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }

    }

    @Override
    public void updateById(Employee employee) {
        if (employee.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }
        try {
            Connection connection = DatabaseProvider.getConnection();
            String preparedUpdateById = "UPDATE employee.ais SET firstname = ?, lastname = ? WHERE id = ?;";
            PreparedStatement updateById = connection.prepareStatement(preparedUpdateById);
            updateById.setString(1, employee.getFirstname());
            updateById.setString(2, employee.getLastname());
            updateById.setInt(3, employee.getId());
            if (updateById.executeUpdate() == 0) {
                throw new IllegalArgumentException("Nothing updated");
            }
        } catch (PersistenceDatabaseConnectionException e) {

        } catch (SQLException e) {

        }
    }

    @Override
    public void deleteById(int id) {
        try {
            Connection connection = DatabaseProvider.getConnection();
            String preparedDeleteById = "DELETE employee.ais WHERE id= ?;";
            PreparedStatement deleteById = connection.prepareStatement(preparedDeleteById);
            deleteById.setInt(1, id);
            if (!(deleteById.executeUpdate() == 0)) {
                throw new IllegalArgumentException("Nothing deleted");
            }
        } catch (PersistenceDatabaseConnectionException e) {

        } catch (SQLException e) {

        }
    }
}
