class Library_Guest extends Library_Person {
    Library_Guest(String name, int ID, int age) {
        super(name, ID, age);
    }
    void viewCatalog() {
        System.out.println(name + " is browsing the library catalog.");
    }
}