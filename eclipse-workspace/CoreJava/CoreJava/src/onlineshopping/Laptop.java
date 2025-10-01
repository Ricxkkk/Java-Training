package onlineshopping;

public class Laptop extends Product {
    public Laptop(String productName, double price) {
        super(productName, price);
    }

    @Override
    public void showProductDetails() {
        System.out.println("Laptop: " + productName + " | Price: ₹" + price);
    }

}
