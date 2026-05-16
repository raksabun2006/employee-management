package db;

public record EmployeeResponse(
        Long id,
        String firstName,
        String lastName,
        Double salary,
        String hireDate
) {
}
