package org.example.question4;

import java.util.*;

public class RestaurantMenu {
    public static void main(String[] args) {
        List<MenuItem> menuList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            sc.nextLine(); // consume newline

            menuList.add(new MenuItem(name, category, price));
        }

        // Natural sorting (by category)
        Collections.sort(menuList);
        System.out.println("\nSorted by Category (Natural Order):");
        menuList.forEach(System.out::println);

        // Explicit sort by Price
        menuList.sort(Comparator.comparingDouble(MenuItem::getPrice));
        System.out.println("\nSorted by Price:");
        menuList.forEach(System.out::println);

        // Explicit sort by Name
        menuList.sort(Comparator.comparing(MenuItem::getName));
        System.out.println("\nSorted by Name:");
        menuList.forEach(System.out::println);
        sc.close();
    }
}

