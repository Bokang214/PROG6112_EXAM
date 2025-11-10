/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_exam.QUESTION_2;

/**
 * st10489414
 * Bokang Lenkoane
 */
public class ProductSales implements IProductSales {
    private int[][] salesData;
    private final int SALES_LIMIT = 500;
    
    public ProductSales(int[][] salesData) {
        this.salesData = salesData;
    }
    
    @Override
    public int[][] GetProductSales() {
        return salesData;
    }
    
    @Override
    public int GetTotalSales() {
    int total = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                total += sale;
            }
        }
        return total;
    }
    
    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale > SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }
    
    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale <= SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }
    
    @Override
    public int GetProductsProcessed() {
        return salesData.length; // Number of years
    }
    
    @Override
    public double GetAverageSales() {
        int totalSales = GetTotalSales();
        int totalProducts = 0;
        for (int[] yearSales : salesData) {
            totalProducts += yearSales.length;
        }
        return totalProducts > 0 ? (double) totalSales / totalProducts : 0;
    }
}