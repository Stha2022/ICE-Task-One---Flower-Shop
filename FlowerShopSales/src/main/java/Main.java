package za.co.quickchat.flowershopsales;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Bouquet types and days of the week
        String[] bouquets = {"Roses", "Tulips", "Lilies"};
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // 2D array to store sales [day][bouquet]
        int[][] sales = new int[days.length][bouquets.length];

        // Input sales data from the user
        System.out.println("Enter sales data for each bouquet type for the week:");
        for (int i = 0; i < days.length; i++) {
            System.out.println("\n" + days[i] + ":");
            for (int j = 0; j < bouquets.length; j++) {
                System.out.print("  " + bouquets[j] + ": ");
                sales[i][j] = input.nextInt();
            }
        }

        // Print the sales report
        System.out.println("\nFLOWER SHOP WEEKLY SALES REPORT");
        System.out.println("================================");
        System.out.printf("%-10s", "DAY");
        for (String bouquet : bouquets) {
            System.out.printf("%10s", bouquet);
        }
        System.out.printf("%10s\n", "TOTAL");
        System.out.println("-------------------------------------------");

        int[] totalPerBouquet = new int[bouquets.length];
        int overallTotal = 0;

        // Loop through days and bouquets to display sales
        for (int i = 0; i < days.length; i++) {
            System.out.printf("%-10s", days[i].toUpperCase());
            int dayTotal = 0;
            for (int j = 0; j < bouquets.length; j++) {
                System.out.printf("%10d", sales[i][j]);
                totalPerBouquet[j] += sales[i][j];
                dayTotal += sales[i][j];
            }
            overallTotal += dayTotal;
            System.out.printf("%10d\n", dayTotal);
        }

        System.out.println("-------------------------------------------");

        // Print total per bouquet type
        System.out.printf("%-10s", "TOTAL");
        for (int total : totalPerBouquet) {
            System.out.printf("%10d", total);
        }
        System.out.printf("%10d\n", overallTotal);

        // Print detailed totals
        for (int j = 0; j < bouquets.length; j++) {
            System.out.println("Total sales for " + bouquets[j] + ": " + totalPerBouquet[j]);
        }
        System.out.println("Overall total sales for the week: R " + overallTotal);

        input.close();
    }
}
