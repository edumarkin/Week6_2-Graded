public class Shopping_Test {

    public static void main(String[] args) {

        System.out.println("ONLINE SHOPPING SYSTEM:");
        Shopping_Electronics laptop = new Shopping_Electronics(1, "Galaxy", 999.99, "2 Years", "Samsung");
        System.out.println("Electronics:");
        laptop.displayProductDetails();
        laptop.getWarrantyDetails();
        System.out.println();
        Shopping_Clothing shirt = new Shopping_Clothing(2, "Abibas", 29.99, "XXL", "Black");
        System.out.println("Clothing:");
        shirt.displayProductDetails();
        shirt.checkSizeAvailability();
        System.out.println();
        Shopping_Book book = new Shopping_Book(3, "OOP Essentials", 45.00, "Ms.Nargiza", "123456567890");
        System.out.println(":Book:");
        book.displayProductDetails();
        book.getAuthorInfo();
    }
}