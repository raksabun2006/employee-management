package repository;

import config.DbConnection;
import model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    public void save(Employee employee) {
        String sql = "insert into employees (first_name, last_name, salary, hire_date) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setDouble(3, employee.getSalary());
            preparedStatement.setDate(4, java.sql.Date.valueOf(employee.getHireDate()));

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                employee.setId(resultSet.getLong("id"));
            }

        } catch (SQLException e) {
            System.out.println("Error saving employee: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public boolean existsById(Long id) {
        String sql = "select 1 from employees where id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {
            System.out.println("Error checking if employee exists: " + e.getMessage());
        }
        return false;
    }

    public void update(Employee employee) {
        String sql = "update employees set first_name = ?, last_name = ?, salary = ?, hire_date = ? where id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setDouble(3, employee.getSalary());
            preparedStatement.setDate(4, java.sql.Date.valueOf(employee.getHireDate()));
            preparedStatement.setLong(5, employee.getId());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void deleteById(Long id) {
        String sql = "delete from employees where id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

public List<Employee> findAll() {

    List<Employee> emps = new ArrayList<>();

    String sql = "select * from employees";

    try (Connection conn = DbConnection.getConnection();
         PreparedStatement preparedStatement = conn.prepareStatement(sql);
         ResultSet resultSet = preparedStatement.executeQuery()) {

        while (resultSet.next()) {
            Employee singleRecord = new Employee();
            singleRecord.setId(resultSet.getLong("id"));
            singleRecord.setFirstName(resultSet.getString("first_name"));
            singleRecord.setLastName(resultSet.getString("last_name"));
            singleRecord.setSalary(resultSet.getDouble("salary"));
            singleRecord.setHireDate(
                    resultSet.getDate("hire_date").toLocalDate()
            );

            emps.add(singleRecord);
        }

        return emps;

    } catch (SQLException e) {
        System.out.println("Error find all.");
    }

    return null;

}
    public Employee findById(Long id) {
        String sql = "select * from employees where id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Employee employee = new Employee();
                employee.setId(resultSet.getLong("id"));
                employee.setFirstName(resultSet.getString("first_name"));
                employee.setLastName(resultSet.getString("last_name"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setHireDate(
                        resultSet.getDate("hire_date").toLocalDate()
                );
                return employee;
            }
        } catch (SQLException e) {
            System.out.println("Error finding employee by id: " + e.getMessage());
        }
        return null;
    }
}
