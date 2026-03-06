class Shopping_Product {
    int productID;
    String name;
    double price;
    Shopping_Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }
    void displayProductDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
    }
}