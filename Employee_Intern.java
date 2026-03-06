class Employee_Intern extends Employee_Employee {
    Employee_Intern(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }
    void attendTraining(String trainingName) {
        System.out.println(name + " attended training: " + trainingName);
    }
    void submitReport(String reportName) {
        System.out.println(name + " submitted report: " + reportName);
    }
}