package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
    public Employee insert(Employee employee) {
        if (employee.id != null) {
            throw new IllegalArgumentException("ID provided");
        }
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();
            String insertEmployee = "INSERT INTO ais.employee (firstname, lastname) VALUES(employee.getFirstname(), employee.getLastname())";
            String createRole = "CREATE ROLE employee_" + employee.getId() + "WITH PASSWORD employee_" + employee.getId() + ";";
            String grantRoles = "";
            for (EmployeeRole role : employee.getRoles()) {
                grantRoles += "GRANT ais_" + role.name().toLowerCase() + " TO employee_" + employee.getId() + ";";
            }
            if (statement.executeUpdate(createRole + grantRoles) == 0) {
                throw new IllegalArgumentException("Creating role and granting roles not successful");
            }
            if (statement.executeUpdate(insertEmployee) == 0) { //is there -1 oder smth possible?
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
            Statement statement = connection.createStatement();
            String updateById = "UPDATE employee.ais SET firstname = '" + employee.getFirstname() + "', lastname = '" + employee.getLastname() + "' WHERE id=" + employee.getId() + ";";
            if (statement.executeUpdate(updateById) == 0) {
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
            Statement statement = connection.createStatement();
            String deleteById = "DELETE employee.ais WHERE id= " + id + ";";
            if (!(statement.executeUpdate(deleteById) > 0)) { //alternatively ==0
                throw new IllegalArgumentException("Nothing deleted");
            }
        } catch (PersistenceDatabaseConnectionException e) {

        } catch (SQLException e) {

        }
    }
}
