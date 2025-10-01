package onlineshopping;

public class Mobile extends Product {
    public Mobile(String productName, double price) {
        super(productName, price);
    }

    @Override
    public void showProductDetails() {
        System.out.println("Mobile: " + productName + " | Price: ₹" + price);
    } 

}
