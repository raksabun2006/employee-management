package controller;

import db.EmployeeResponse;
import dto.EmployeeCreateRequest;
import exception.EmployeeException;
import service.EmployeeService;
import view.EmployeeView;

import java.util.List;
import java.util.Scanner;

public class EmployeeController {

    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service) {
        this.view = view;
        this.service = service;
    }
    public void create() {

        EmployeeCreateRequest request = view.createEmployee();

        EmployeeResponse response = service.createEmployee(request);

        view.displayEmployeeResponse(response, "Created Employee");

    }
    public void update() {
        Scanner sc = new Scanner(System.in);
        Long id;
        System.out.print("Enter employee id to update: ");
        id = sc.nextLong();
        EmployeeResponse employeeResponse;
        try {
            employeeResponse = service.getEmployeeById(id);
        } catch (EmployeeException e) {
            System.out.println("Employee with id " + id + " not found. Cannot update.");
            return;
        }

        System.out.println("Enter new details for employee with id " + id);

        sc.nextLine(); // clear buffer
        System.out.print("Enter new first name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter new last name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter new salary: ");
        double salary = sc.nextDouble();

        // create request object
        EmployeeCreateRequest request = new EmployeeCreateRequest(firstName, lastName, salary, employeeResponse.hireDate());

        try {
            EmployeeResponse updated = service.updateEmployee(id, request);
            System.out.println("Employee updated successfully!");
            view.displayEmployeeResponse(updated, "Updated Employee");
        } catch (EmployeeException e) {
            System.out.println("Failed to update employee: " + e.getMessage());
        }
    }
    public void getAll(){

            List<EmployeeResponse> responses = service.getAllEmployees();
            view.displayTableEmployee(responses);
    }
    public void getById() {
        service.getAllEmployees().forEach(employeeResponse -> System.out.println(employeeResponse.id() + " - " + employeeResponse.firstName() + " " + employeeResponse.lastName()));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id to view details: ");
        long id = sc.nextLong();
        try {
            EmployeeResponse emp = service.getEmployeeById(id);
            view.displayEmployeeResponse(emp, "Employee Details");
        } catch (EmployeeException e) {
            System.out.println(e.getMessage());
        }
    }

    public void delete(){
        service.getAllEmployees().forEach(employeeResponse -> System.out.println(employeeResponse.id() + " - " + employeeResponse.firstName() + " " + employeeResponse.lastName()));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id to delete: ");
        long id = sc.nextLong();
        try {
            service.deleteEmployee(id);
            System.out.println("Employee deleted successfully!");
        } catch (EmployeeException e) {
            System.out.println(e.getMessage());
        }
    }

   public void start(){

        while(true){
            int option=
            view.showMenuAndGetOption();

            switch (option){
                case 1 -> create();
                case 2 -> update();
                case 3 -> getAll();
                case 4 -> getById();
                case 5 -> delete();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }

   }


}
