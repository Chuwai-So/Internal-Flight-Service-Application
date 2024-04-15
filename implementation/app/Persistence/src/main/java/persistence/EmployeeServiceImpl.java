package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    @Override
    public List<Employee> getAll() {
        String selectEmployees = "SELECT id, firstname, lastname FROM ais.employee";
        String selectEmployeeRoles = "";
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();
            List<Employee> employees = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(selectEmployees);
            while (resultSet.next()) {
                employees.add(new Employee(resultSet.getInt(0), resultSet.getString(1), resultSet.getString(2), null));//getEmployeeRoles   hasRole()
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
        return getAll().stream().filter(element -> element.id.equals(id)).findFirst().orElse(null); //Optional.empty()?
    }

    @Override
    public Employee insert(Employee employee, String password) {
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
            createRole.setString(2, password);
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
