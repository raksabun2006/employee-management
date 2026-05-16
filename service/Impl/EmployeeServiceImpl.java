package service.Impl;

import db.EmployeeResponse;
import dto.EmployeeCreateRequest;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;

import java.util.List;


public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException {
        Employee employee = mapper.fromEmployeeCreateRequest(request);
        repository.save(employee);
        return mapper.ToEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeResponse employeeRequest) throws EmployeeException {
        // Convert EmployeeResponse to EmployeeCreateRequest
        EmployeeCreateRequest request = new EmployeeCreateRequest(
                employeeRequest.firstName(),
                employeeRequest.lastName(),
                employeeRequest.salary(),
                employeeRequest.hireDate()
        );
        return createEmployee(request);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() throws EmployeeException {
        return repository.findAll().stream()
                .map(mapper::ToEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) throws EmployeeException {
        Employee employee = repository.findById(id);
        if (employee == null) {
            throw new EmployeeException("Employee with id " + id + " not found");
        }
        return mapper.ToEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException {
        if (!repository.existsById(id)) {
            throw new EmployeeException("Employee with id " + id + " not found");
        }
        Employee employee = new Employee();
        employee.setId(id);
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setSalary(request.salary());
        employee.setHireDate(java.time.LocalDate.parse(request.hireDate()));
        repository.update(employee);
        return mapper.ToEmployeeResponse(employee);
    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {
        if (!repository.existsById(id)) {
            throw new EmployeeException("Employee with id " + id + " not found");
        }
        repository.deleteById(id);
    }

}
