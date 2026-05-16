package db;

import model.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {

    private final List<Employee> employees = new ArrayList<>();
    public List<Employee> data() {
        return employees;
    }
}
