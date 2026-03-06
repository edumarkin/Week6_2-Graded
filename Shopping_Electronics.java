class Shopping_Electronics extends Shopping_Product {
    String warranty;
    String brand;

    Shopping_Electronics(int productID, String name, double price, String warranty, String brand) {
        super(productID, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }
    void getWarrantyDetails() {
        System.out.println(name + " Brand: " + brand + " and Warranty: " + warranty);
    }
}