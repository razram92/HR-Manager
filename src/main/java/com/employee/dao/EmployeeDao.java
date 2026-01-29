package com.employee.dao;

import java.util.List;
import com.employee.model.Employee;

public interface EmployeeDao {

    void addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    void updateEmployee(Employee employee);

    void deleteEmployee(int id);
}

