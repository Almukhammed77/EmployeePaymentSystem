package employee;

import visitor.EmployeeVisitor;

public interface Employee {
    void accept(EmployeeVisitor visitor);
    double salary();
    String name();
}
