///6. Setup: Create an ArrayList of Product objects, where Product has fields like name string and price doubles.///

import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ArraylistProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        // Sample product list
        products.add(new Product("Sinigang", 85.50));
        products.add(new Product("Lechon", 1200.00));
        products.add(new Product("Halo-Halo", 100.75));
        products.add(new Product("Pakbit", 50.99));
        products.add(new Product("Adobo", 80.00));

        System.out.print("Enter the price limit: ");
        double limit = sc.nextDouble();

        long count = products.stream()
                .filter(p -> p.price > limit)
                .count();

        System.out.println("The number of products more expensive than " + limit + " = " + count);

        sc.close();
    }
}
