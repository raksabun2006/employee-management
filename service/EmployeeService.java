package service;

import db.EmployeeResponse;
import dto.EmployeeCreateRequest;
import exception.EmployeeException;

import java.util.List;

public interface EmployeeService{

    EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException;
    EmployeeResponse createEmployee(EmployeeResponse employeeRequest) throws EmployeeException;
    List<EmployeeResponse> getAllEmployees() throws EmployeeException;
    EmployeeResponse getEmployeeById(Long id) throws EmployeeException;
    EmployeeResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException;
    void deleteEmployee(Long id) throws EmployeeException;
}
