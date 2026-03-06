class Employee_Manager extends Employee_Employee {
    Employee_Manager(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }
    void assignTask(String task, String employeeName) {
        System.out.println(name + " assigned task " + task + " to " + employeeName);
    }
    void approveLeave(String employeeName) {
        System.out.println(name + " approved leave for " + employeeName);
    }
}
