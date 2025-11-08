package employee;

import visitor.EmployeeVisitor;

public record FullTimeEmployee(String name, double salary) implements Employee {

    @Override
    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }
}