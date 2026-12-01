import java.util.Comparator;

public class ProductRatingComparator implements Comparator<Product1> {

    @Override
    public int compare(Product1 p1, Product1 p2) {

        int ratingComparison = Integer.compare(
                p2.getRating(),
                p1.getRating()
        );

        if (ratingComparison != 0) {
            return ratingComparison;
        }

        return Double.compare(
                p1.getPrice(),
                p2.getPrice()
        );
    }
}