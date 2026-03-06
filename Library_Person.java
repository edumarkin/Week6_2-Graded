class Library_Person {
    String name;
    int ID;
    int age;

    Library_Person(String name, int ID, int age) {
        this.name = name;
        this.ID = ID;
        this.age = age;
    }
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + ID);
        System.out.println("Age: " + age);
    }
}