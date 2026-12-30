import java.util.TreeSet;
import java.util.Scanner;
public class ProductPricesTreeSet {
    public static void main(String[] args){
        TreeSet<Integer> prices = new TreeSet<>();
        prices.add(500);
        prices.add(200);
        prices.add(1000);
        prices.add(300);
        prices.add(700);
        prices.add(100);
        System.out.println("Ascending Order: " + prices);
        System.out.println("Descending Order: " + prices.descendingSet());
        System.out.println("Smallest Price: " + prices.first());
        System.out.println("Largest Price: " + prices.last());
    }
}

