/*
3. Constructor Overloading
		Create a class Product having instance variables productId, productName, and price.
		Implement:
		A default constructor that prints "Product Created".
		A parameterized constructor that initializes the product details.
		Write a method displayProduct() to print product details.
		Create both types of objects in the main method.
 */

package assignments;

class Product {
    int productId;
    String productName;
    double price;

    Product() {
        System.out.println("Product Created");
    }

    Product(int code, String title, double cost) {
    	productId = code;
    	productName = title;
    	price = cost;
    }

    void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
    	Product defaultObject = new Product();

    	Product productObject = new Product(101, "Washing Machine", 65000);

        productObject.displayProduct();
    }
}