public class Library_Test {

    public static void main(String[] args) {

        System.out.println("LIBRARY MANAGEMENT SYSTEM:");
        Library_Librarian lib = new Library_Librarian("Mr.Umarkin", 101, 18);
        System.out.println("Librarian Info:");
        lib.displayInfo();
        lib.addBook("OOP Essentials");
        lib.removeBook("Old Dictionary");
        lib.issueBook("OOP Essentials", "Ms.Nargiza");
        System.out.println();
        Library_Member mem = new Library_Member("Joe Biden", 202, 100);
        System.out.println("Member Info:");
        mem.displayInfo();
        mem.borrowBook("OOP Essentials");
        mem.viewBorrowedBooks();
        mem.returnBook("OOP Esssentials");
        System.out.println();
        Library_Guest guest = new Library_Guest("Ali", 303, 6767);
        System.out.println("Guest Inf:");
        guest.displayInfo();
        guest.viewCatalog();
    }
}