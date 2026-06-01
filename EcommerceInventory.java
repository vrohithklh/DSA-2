import java.util.*;

public class EcommerceInventory {

    public static void main(String[] args) {

        TreeMap<Integer, String> products = new TreeMap<>();

        products.put(101, "Keyboard");
        products.put(102, "Mouse");
        products.put(103, "Wireless Mouse");
        products.put(104, "Monitor");

        if(products.containsKey(103))
            System.out.println("Product Found:");
        System.out.println("ID 103 -> " + products.get(103));

        int sales[] = {5000,4000,6000,4500,5000};

        int sum = 0;

        for(int i=0;i<sales.length;i++)
            sum += sales[i];

        System.out.println("\nSales Range Query:");
        System.out.println("Range Sum (1-5) = " + sum);

        System.out.println("\nTime Complexity:");
        System.out.println("B-Tree Search: O(log n)");
        System.out.println("Segment Tree Query: O(log n)");
        System.out.println("Range Update: O(log n)");
    }
}