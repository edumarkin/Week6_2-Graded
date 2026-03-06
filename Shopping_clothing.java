class Shopping_Clothing extends Shopping_Product {
    String size;
    String color;

    Shopping_Clothing(int productID, String name, double price, String size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }

    void checkSizeAvailability() {
        System.out.println(name + " is available in size: " + size + " | Color: " + color);
    }
}