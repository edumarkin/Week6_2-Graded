 class Library_Librarian extends Library_Person {
        Library_Librarian(String name, int ID, int age) {
            super(name, ID, age);
        }
        void addBook(String bookName) {
            System.out.println(name + " added the book: " + bookName);
        }
        void removeBook(String bookName) {
            System.out.println(name + " removed the book: " + bookName);
        }
        void issueBook(String bookName, String memberName) {
            System.out.println(name + " issued " + bookName + " to " + memberName);
        }
    }

