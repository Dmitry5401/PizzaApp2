package guru.qa.model;

public class Pizza {

    private final String name;
    private final int price;

    public Pizza(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Pizza{" +
            "name='" + name + '\'' +
            ", price=" + price +
            '}';
    }
}
