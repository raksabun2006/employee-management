package dto;

public record EmployeeCreateRequest(
        String firstName,
        String lastName,
        Double salary,
        String hireDate
) {
}