public class Employee_Test {

    public static void main(String[] args) {

        System.out.println("EMPLOYEE MANAGEMENT SYSTEm:");
        Employee_Manager manager = new Employee_Manager("Boss Bossov", 1, 1000000);
        System.out.println("Manager Info:");
        manager.displayInfo();
        manager.assignTask("Build login page", "Suzuki");
        manager.approveLeave("Suzuki");
        System.out.println();
        Employee_Developer dev = new Employee_Developer("Suzuki", 2, 60000);
        System.out.println("Developer Info:");
        dev.displayInfo();
        dev.writeCode("Login Page");
        dev.fixBug("nothing is working");
        System.out.println();
        Employee_Intern intern = new Employee_Intern("Intern Baxa", 3, 15000);
        System.out.println("Intern Info:");
        intern.displayInfo();
        intern.attendTraining("Java OOP Basics");
        intern.submitReport("Week 6_2 Graded");
    }
}