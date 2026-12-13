import java.util.*;

public class Knapsack01 {

    // static int[][] buildTable(int W, int[] wt, int[] val, int n) {
    //     int[][] dp = new int[n + 1][W + 1];

    //     for (int i = 0; i <= n; i++) {
    //         for (int w = 0; w <= W; w++) {
    //             if (i == 0 || w == 0) {
    //                 dp[i][w] = 0;
    //             } else if (wt[i - 1] <= w) {
    //                 dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]],
    //                                     dp[i - 1][w]);
    //             } else {
    //                 dp[i][w] = dp[i - 1][w];
    //             }
    //         }
    //     }
    //     return dp;
    // }

    // // Backtrack from dp[n][W] to find which items were chosen
    // static void printSelectedItems(int[][] dp, int W, int[] wt, int[] val, int n) {
    //     List<Integer> selected = new ArrayList<>();
    //     //int w = W;

    //     for (int i = n; i > 0 && W > 0; i--) {
    //         // If the value changed from the row above, item i was taken
    //         if (dp[i][W] != dp[i - 1][W]) {
    //             selected.add(i);
    //             W -= wt[i - 1];
    //         }
    //     }

    //     Collections.reverse(selected); // show in original order

    //     System.out.println("Selected items:");
    //     for (int item : selected) {
    //         System.out.println("Item " + item + " (value = " + val[item - 1]
    //                 + ", weight = " + wt[item - 1] + ")");
    //     }
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);

    //     System.out.print("Enter number of items: ");
    //     int n = sc.nextInt();

    //     int[] val = new int[n];
    //     int[] wt = new int[n];

    //     System.out.println("Enter value and weight of each item:");
    //     for (int i = 0; i < n; i++) {
    //         val[i] = sc.nextInt();
    //         wt[i] = sc.nextInt();
    //     }

    //     System.out.print("Enter capacity of knapsack: ");
    //     int W = sc.nextInt();

    //     int[][] dp = buildTable(W, wt, val, n);

    //     System.out.println("Maximum value in 0-1 Knapsack = " + dp[n][W]);
    //     printSelectedItems(dp, W, wt, val, n);

    //     sc.close();
    // }

    static int[][] knapsack(int W, int n, int wt[], int[] val){
        int[][] dp = new int[n+1][W+1];

        for(int i=0; i<=n ; i++){
            for(int w=0; w <=W; w++){
                if(i==0 || w ==0){
                    dp[i][w] = 0;
                }
                else if(wt[i-1] <= w){
                    dp[i][w] = Math.max(val[i-1]+dp[i-1][w-wt[i-1]], dp[i-1][w]);
                }
                else{
                    dp[i][w] = dp[i-1][w];
                }
            }
        }

        return dp;
    }

    public static void main(String[] args) {
        
        System.out.println("Enter count: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] wt = new int[n];
        int[] val = new int[n];

        System.out.println("Enter value and weights: ");

        for(int i=0; i<n; i++){
            val[i] = sc.nextInt();
            wt[i] = sc.nextInt();
        }

        System.out.println("Enter capacity: ");
        int W =  sc.nextInt();

        int[][] dp = knapsack(W, n, wt, val);

        System.out.println("max value: "+ dp[n][W]);
        sc.close();
    }


}
