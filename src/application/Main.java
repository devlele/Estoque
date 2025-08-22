package application;
import entities.Product;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();

        Product product = new Product(name, price);
        product.setName("Computer");
        System.out.println("name: " + product.getName());
        System.out.println("\nProduct data: " + product.toString());

        System.out.println("\nEnter the number of products to be added in stock: ");
        int quant = sc.nextInt();
        product.addProducts(quant);

        System.out.println("\nUpdated data: " + product.toString());

        System.out.println("\nEnter the number of products to be removed from stock: ");
        quant = sc.nextInt();
        product.removeProduct(quant);

        System.out.println("\nUpdated data: " + product.toString());

        sc.close();
    }
}