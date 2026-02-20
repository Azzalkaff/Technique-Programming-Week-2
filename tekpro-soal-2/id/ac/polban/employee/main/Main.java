package id.ac.polban.employee.main;
import id.ac.polban.employee.model.*;
import id.ac.polban.employee.service.*;

public class Main {
    public static void main(String[] args) {
        Department itDept = new Department("IT Department");
        Department hrDept = new Department("HR Department");
        
        EmploymentType fullTime = new EmploymentType("Full-Time");
        EmploymentType contract = new EmploymentType("Contract");

        Employee emp1 = new Employee("Budi Santoso", itDept, fullTime, 8000000);
        Employee emp2 = new Employee("Siti Aminah", hrDept, contract, 5000000);

        EmployeeService service = new EmployeeService();
        service.addEmployee(emp1);
        service.addEmployee(emp2);

        System.out.println("--- Data Pegawai Awal ---");
        service.displayAllEmployees();

        System.out.println("\n--- Data Pegawai Setelah Kenaikan Gaji Budi (10%) ---");
        service.raiseSalary(1, 10);
        service.displayAllEmployees();
    }
}