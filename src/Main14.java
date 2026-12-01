import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Product1[] products = {

                new Product1("Мышь", 450, 4, 20),

                new Product1("Клавиатура", 1200, 5, 15),

                new Product1("Монитор", 8500, 5, 8),

                new Product1("Наушники", 2500, 4, 30),

                new Product1("Колонки", 1800, 3, 12),

                new Product1("Веб-камера", 950, 4, 10),

                new Product1("Микрофон", 3200, 5, 7),

                new Product1("Коврик", 300, 3, 50)
        };


        Arrays.sort(products);

        System.out.println("--- По цене ---");

        for (Product1 product : products) {
            System.out.println(product);
        }



        Arrays.sort(products, new ProductNameComparator());

        System.out.println("\n--- По названию ---");

        for (Product1 product : products) {
            System.out.println(product);
        }



        Arrays.sort(products, new ProductRatingComparator());

        System.out.println("\n--- По рейтингу ---");

        for (Product1 product : products) {
            System.out.println(product);
        }



        System.out.println("\n--- Цена со скидкой 15% ---");

        for (Product1 product : products) {

            double discountedPrice =
                    product.getPriceWithDiscount(15);

            System.out.printf(
                    "%s — %.2f%n",
                    product.getName(),
                    discountedPrice
            );
        }
    }
}