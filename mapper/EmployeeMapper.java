package mapper;

import db.EmployeeResponse;
import dto.EmployeeCreateRequest;
import model.Employee;
import java.time.LocalDate;

public class EmployeeMapper {

    public Employee fromEmployeeCreateRequest(EmployeeCreateRequest request){
        return new Employee(
                request.firstName(),
                request.lastName(),
                request.salary(),
                java.time.LocalDate.parse(request.hireDate())
        );
    }
    public EmployeeResponse ToEmployeeResponse(Employee employee){
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getSalary(),
                employee.getHireDate().toString()
        );
    }
    public EmployeeResponse updatedEmployee(Long id, EmployeeCreateRequest request){
        return new EmployeeResponse(
                id,
                request.firstName(),
                request.lastName(),
                request.salary(),
                request.hireDate()
        );
    }

}
