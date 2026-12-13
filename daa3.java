import java.util.*;

public class daa3 {

    // static class Item {
    //     double value, weight;

    //     Item(double value, double weight) {
    //         this.value = value;
    //         this.weight = weight;
    //     }
    // }

    // static double fractionalKnapsack(double W, List<Item> items) {
    //     // Sort by value/weight ratio, highest first
    //     items.sort((a, b) -> Double.compare(b.value / b.weight, a.value / a.weight));

    //     double totalValue = 0.0;

    //     for (Item item : items) {
    //         if (item.weight <= W) {
    //             // Take the whole item
    //             W -= item.weight;
    //             totalValue += item.value;
    //         } else {
    //             // Take only the fraction that fits
    //             totalValue += item.value * (W / item.weight);
    //             break; // Knapsack is full
    //         }
    //     }
    //     return totalValue;
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);

    //     System.out.print("Enter number of items: ");
    //     int n = sc.nextInt();

    //     List<Item> items = new ArrayList<>();
    //     System.out.println("Enter value and weight of each item:");
    //     for (int i = 0; i < n; i++) {
    //         double value = sc.nextDouble();
    //         double weight = sc.nextDouble();
    //         items.add(new Item(value, weight));
    //     }

    //     System.out.print("Enter capacity of knapsack: ");
    //     double W = sc.nextDouble();

    //     double maxValue = fractionalKnapsack(W, items);
    //     System.out.println("Maximum value in the knapsack = " + maxValue);

    //     sc.close();
    // }

    static class Item{
        double value;
        double weight;

        Item(double value,double weight){
            this.value=value;
            this.weight=weight;
        }
    }

    static double fractionalKnapsack(double W, List<Item> items){
        items.sort((a,b) -> Double.compare(b.value/b.weight, a.value/a.weight));

        double tv = 0.0;

        for(Item item : items){
            if(item.weight <= W){
                W -= item.weight;
                tv+= item.value;
            }
            else{
                tv += item.value * (W/item.weight);
                break;
            }
        }
        return tv;
    }

    public static void main(String[] args) {
        int n;
        System.out.println("Enter num of items: ");
        Scanner sc =  new Scanner(System.in);
        n = sc.nextInt();

        List<Item> items =  new ArrayList<>();
        System.out.println("Enter values and weights");

        for(int i=0; i<n; i++){
            double value = sc.nextDouble();
            double weight = sc.nextDouble();
            items.add(new Item(value, weight));
        }

        System.out.println("Enter capacity: ");
        double W = sc.nextDouble();

        System.out.println("Max value: "+fractionalKnapsack(W, items));
    }
    
}



