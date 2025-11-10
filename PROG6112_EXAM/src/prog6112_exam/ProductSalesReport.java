/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_exam;

/**
 * st10489414
 * Bokang Lenkoane
 */


public class ProductSalesReport {
    
    public static void main(String[] args) {
        // 2D array: Rows = Years, Columns = Quarters
        int[][] salesData = {
            {300, 150, 700}, // Year 1: Q1, Q2, Q3
            {250, 200, 600}  // Year 2: Q1, Q2, Q3
        };
        ProductSales ps = new ProductSales();

        System.out.println("===================================");
        System.out.println("=       PRODUCT SALES REPORT      =");
        System.out.println("===================================");

        // Report per year
        for (int year = 0; year < salesData.length; year++) {
            int total = 0;
            for (int quarter : salesData[year]) {
                total += quarter;
            }

            double avg = (double) total / salesData[year].length;
            int max = salesData[year][0];
            int min = salesData[year][0];

            for (int sale : salesData[year]) {
                if (sale > max) max = sale;
                if (sale < min) min = sale;
            }
            System.out.println("YEAR " + (year + 1) + ":");
            System.out.println("Total Sales: " + total);
            System.out.println("Average Sales: " + avg);
            System.out.println("Maximum Sales: " + max);
            System.out.println("Minimum Sales: " + min);
            System.out.println("=========================================");
        }

        
        
        
        // Overall totals using 2D array
        System.out.println("OVERALL TOTALS:");
        System.out.println("Total Sales (2 Years): " + ps.TotalSales(salesData));
        System.out.println("Average Sales (2 Years): " + ps.AverageSales(salesData));
        System.out.println("Maximum Sale (2 Years): " + ps.MaxSale(salesData));
        System.out.println("Minimum Sale (2 Years): " + ps.MinSale(salesData));
        System.out.println("=========================================");
    }
}


