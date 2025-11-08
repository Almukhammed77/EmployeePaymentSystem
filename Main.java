import employee.*;
import visitor.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("Ali", 5000));
        employees.add(new PartTimeEmployee("Arman", 20, 100));
        employees.add(new Freelancer("Adilbek", 40, 50));


        EmployeeVisitor salaryVisitor = new SalaryCalculator();

        System.out.println("Salary report:");
        for (Employee emp : employees) {
            emp.accept(salaryVisitor);
        }
    }
}