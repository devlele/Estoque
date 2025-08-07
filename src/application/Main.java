package application;
import entities.Product;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        product.name = sc.nextLine();
        System.out.print("Price: ");
        product.price = sc.nextDouble();
        System.out.print("Quantity in stock: ");
        product.quant = sc.nextInt();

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