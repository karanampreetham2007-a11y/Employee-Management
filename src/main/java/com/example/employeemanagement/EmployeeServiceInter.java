package com.example.employeemanagement;

import java.util.List;

public interface EmployeeServiceInter {

    Employee addEmployee(Employee employee);

    List<Employee> getAllEmployee();

    Employee getEmployeeById(int id);

    Employee updateEmployee(int id, Employee employee);

    String deleteEmployee(int id);
}