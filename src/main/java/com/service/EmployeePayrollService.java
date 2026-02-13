package com.service;

import com.model.EmployeePayrollData;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeePayrollService {
    private List<EmployeePayrollData> employeeList;

    public EmployeePayrollService() {
        employeeList = new ArrayList<>();
    }
    public void readEmployeeData() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int id = scan.nextInt();
        System.out.print("Enter Employee Name: ");
        String name = scan.next();
        System.out.print("Enter Employee Salary: ");
        double salary = scan.nextDouble();
        employeeList.add(new EmployeePayrollData(id, name, salary));
    }
    public void writeEmployeeData() {
        System.out.println("\nEmployee Payroll Details:");
        for (EmployeePayrollData employee : employeeList) {
            System.out.println(employee);
        }
    }
}
