package visitor;

import employee.*;

public class SalaryCalculator implements EmployeeVisitor {

    @Override
    public void visit(FullTimeEmployee employee) {
        System.out.println(employee.name() + " [Full-Time] salary: " + employee.salary() + "$");
    }

    @Override
    public void visit(PartTimeEmployee employee) {
        System.out.println(employee.name() + " [Part-Time] salary: " + employee.salary() + "$");
    }

    @Override
    public void visit(Freelancer employee) {
        System.out.println(employee.name() + " [Freelancer] salary: " + employee.salary() + "$");
    }
}