class Shopping_Book extends Shopping_Product {
    String author;
    String ISBN;

    Shopping_Book(int productID, String name, double price, String author, String ISBN) {
        super(productID, name, price);
        this.author = author;
        this.ISBN = ISBN;
    }
    void getAuthorInfo() {
        System.out.println(" " + name + " was written by " + author + " CODE ISBN: " + ISBN);
    }
}