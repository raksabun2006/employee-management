package view;
import db.EmployeeResponse;
import dto.EmployeeCreateRequest;
import exception.EmployeeException;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;
import org.w3c.dom.ls.LSOutput;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {
    private final Scanner scanner = new Scanner(System.in);

    public EmployeeView() {
    }

    public EmployeeCreateRequest createEmployee() {
        System.out.println("=== [[ Employee Creation ]] ===");
        String firstName;
        do{

            System.out.print("[+] Input First Name: ");
            firstName = scanner.nextLine();
        }while (firstName.isBlank()|| !firstName.matches("^[a-zA-Z]+$"));

        System.out.print("[+] Input Last Name: ");
        String lastName = scanner.nextLine();

        Double salary = null;

        while (salary == null) {
            try {
                System.out.print("[+] Input Salary: ");
                salary = Double.parseDouble(scanner.nextLine());
                // optional: check negative salary
                if (salary < 0) {
                    System.out.println("[-] Salary cannot be negative!");
                    salary = null;
                }

            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid input! Please enter a valid number.");
            }
        }

        System.out.print("[+] Input Hire Date(yyyy-MM-dd): ");
        String hireDate = scanner.nextLine();

        return new EmployeeCreateRequest(
                firstName, lastName, salary, hireDate
        );
    }

    public void displayTableEmployee(List<EmployeeResponse> responses) {
        Table table = new Table(
                5,
                BorderStyle.CLASSIC
        );
        String[] columns = {
                "ID", "First Name", "Last Name", "Salary", "Hire Date"};

        for (String column : columns) {
            table.addCell(column);
        }
        responses.forEach(
                user -> {
                    table.addCell(user.id().toString());
                    table.addCell(user.firstName());
                    table.addCell(user.lastName());
                    table.addCell(user.salary().toString());
                    table.addCell(user.hireDate().toString());
                }
        );
        System.out.println(table.render());
    }

    public void displayEmployeeResponse(EmployeeResponse response, String context) {
        Table table = new Table(3, BorderStyle.CLASSIC);
        table.addCell(context, 3);
        table.addCell("ID");
        table.addCell(response.id().toString(), 2);
        table.addCell("First Name");
        table.addCell(response.firstName(), 2);
        table.addCell("Last Name");
        table.addCell(response.lastName(), 2);
        table.addCell("Salary");
        table.addCell(response.salary().toString(), 2);
        table.addCell("Hire Date");
        table.addCell(response.hireDate().toString(), 2);
        System.out.println(table.render());
    }

    private LocalDate getDateTimeInput(Scanner sc, String context) {
        while (true) {
            System.out.print(context);
            String input = sc.nextLine();

            if (!input.matches("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$")) {
                System.out.println("Invalid Format for Date (yyyy-MM-dd). Try Again.");
            } else {
                LocalDate result = LocalDate.parse(input);
                if (result.isAfter(LocalDate.now())) {
                    System.out.println("Cannot hire employee from the future");
                } else {
                    return result;
                }
            }
        }
    }
    public int showMenuAndGetOption(){
        System.out.println("=== [[ Employee Management System ]] ===");
        System.out.println("1. Create Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Get All Employees");
        System.out.println("4. Get Employee By ID");
        System.out.println("5. Delete Employee");
        System.out.println("0. Exit");
        System.out.print("[+] Choose an option: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void displayEmployeeResponse(List<EmployeeResponse> responses) {
    }
}
