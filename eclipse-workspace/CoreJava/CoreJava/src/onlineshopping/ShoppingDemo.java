package onlineshopping;
/*
Shopping System with:

Abstract Class (Product) → base for all products.

Concrete Products (Laptop, Mobile) extending Product.

Interfaces (OnlinePayment, Discount) → for payment & discount behaviors.

ShoppingCart → manages multiple products, applies discounts, and makes payments.
*/
public class ShoppingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Customer's Shopping Cart
        ShoppingCart cart = new ShoppingCart("Rohit");

        // Adding Products
        cart.addProduct(new Laptop("Dell XPS 15", 85000));
        cart.addProduct(new Mobile("iPhone 15", 120000));

        // Show cart
        cart.showCartDetails();

        // Apply discount
        double finalAmount = cart.applyDiscount(cart.getTotalAmount());

        // Make payment
        cart.payOnline(finalAmount);
        
        System.out.println("*******************************");
        
        //ANother Customer's Shopping Cart
    ShoppingCart cart2 = new ShoppingCart("Anita");
    
    cart2.addProduct(new Mobile("Samsung Galaxy S23", 70000));
    cart2.showCartDetails();
    
    double finalAmount2 = cart2.applyDiscount(cart2.getTotalAmount());
    cart2.payOnline(finalAmount2);
	}

}
