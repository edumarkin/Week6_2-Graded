class Employee_Developer extends Employee_Employee {

    Employee_Developer(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    void writeCode(String feature) {
        System.out.println(name + " is writing code for: " + feature);
    }

    void fixBug(String bugDescription) {
        System.out.println(name + " fixed the bug: " + bugDescription);
    }
}
