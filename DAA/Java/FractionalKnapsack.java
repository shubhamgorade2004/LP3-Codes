import java.util.*;

class Item {
    double value;
    double weight;

    Item(double value, double weight) {
        this.value = value;
        this.weight = weight;
    }
}

public class FractionalKnapsack {

    // Comparator to sort items by value/weight ratio (descending)
    static class ItemComparator implements Comparator<Item> {
        public int compare(Item a, Item b) {
            double r1 = a.value / a.weight;
            double r2 = b.value / b.weight;
            return Double.compare(r2, r1); // descending order
        }
    }

    // Function to solve fractional knapsack
    static double fractionalKnapsack(int n, double W, List<Item> items) {
        // Sort items by value/weight ratio
        Collections.sort(items, new ItemComparator());

        double totalValue = 0.0;

        for (Item item : items) {
            if (item.weight <= W) {
                // Take the whole item
                W -= item.weight;
                totalValue += item.value;
            } else {
                // Take fractional part
                totalValue += item.value * (W / item.weight);
                break; // Knapsack is full
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        List<Item> items = new ArrayList<>();

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            double value = sc.nextDouble();
            double weight = sc.nextDouble();
            items.add(new Item(value, weight));
        }

        System.out.print("Enter capacity of knapsack: ");
        double W = sc.nextDouble();

        double maxValue = fractionalKnapsack(n, W, items);
        System.out.println("Maximum value in the knapsack = " + maxValue);

        sc.close();
    }
}

