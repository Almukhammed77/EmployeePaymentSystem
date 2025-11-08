package employee;

import visitor.EmployeeVisitor;

public class Freelancer implements Employee {
    private final String name;
    private final double hourlyRate;
    private final double hoursWorked;

    public Freelancer(String name, double hourlyRate, double hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double salary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String name() {
        return name;
    }
}
