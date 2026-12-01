public class Product1 implements Discountable, Comparable<Product> {

    private String name;
    private double price;
    private int rating;
    private int quantity;

    public Product1(String name, double price, int rating, int quantity) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getRating() {
        return rating;
    }

    public int getQuantity() {
        return quantity;
    }

    // Естественная сортировка по цене
    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    // Расчёт скидки
    @Override
    public double getPriceWithDiscount(int percent) {

        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Некорректная скидка");
        }

        return price - (price * percent / 100.0);
    }

    @Override
    public String toString() {
        return String.format(
                "%s %.2f (рейтинг %d, склад %d)",
                name, price, rating, quantity
        );
    }
}