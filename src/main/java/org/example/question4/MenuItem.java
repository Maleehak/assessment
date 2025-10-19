package org.example.question4;

class MenuItem implements Comparable<MenuItem> {
    private String name;
    private String category;
    private double price;

    public MenuItem(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    // Natural ordering: by category
    @Override
    public int compareTo(MenuItem other) {
        return this.category.compareToIgnoreCase(other.category);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f", name, category, price);
    }
}
