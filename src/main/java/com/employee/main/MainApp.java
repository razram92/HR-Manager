package com.employee.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.employee.config.AppConfig;
import com.employee.model.Employee;
import com.employee.service.EmployeeService;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService service = context.getBean(EmployeeService.class);

        // Add employees
        service.addEmployee(new Employee(1, "Rohit", "IT", 50000));
        service.addEmployee(new Employee(2, "Amit", "HR", 40000));

        // View all employees
        System.out.println("\nAll Employees:");
        service.getAllEmployees().forEach(System.out::println);

        // Update employee
        service.updateEmployee(new Employee(1, "Rohit", "IT", 60000));

        // Get employee by ID
        System.out.println("\nEmployee with ID 1:");
        System.out.println(service.getEmployeeById(1));

        // Delete employee
        service.deleteEmployee(2);

        // View after delete
        System.out.println("\nAfter Deletion:");
        service.getAllEmployees().forEach(System.out::println);
    }
}


