/*
Real-world example
Think about a Department and its Employees.
- A department has employees.
- If the department closes, employees can still exist.
- Employees can move to another department.
- Therefore, the employee's lifecycle does not depend on the department's lifecycle.
This is a weak HAS-A relationship.

Weak HAS-A vs Strong HAS-A
Aggregation (Weak HAS-A)	Composition (Strong HAS-A)
Independent lifecycle	Ownership-based lifecycle
Child can exist independently	Part is conceptually tied to the whole
Example: Department – Employee	Example: House – Room
Object is usually passed from outside	Object is commonly created and managed inside the owner
*/

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

class Department {
    String departmentName;
    Employee employee;

    Department(String departmentName, Employee employee) {
        this.departmentName = departmentName;
        this.employee = employee;
    }

    void display() {
        System.out.println(departmentName);
        System.out.println(employee.name);
    }
}

public class Aggregation {
    public static void main(String[] args) {

        Employee emp = new Employee("Biswajit");

        Department dept = new Department("IT", emp);

        dept.display();
    }
}