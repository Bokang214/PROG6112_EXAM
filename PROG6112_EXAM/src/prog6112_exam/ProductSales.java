/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog6112_exam;

/**
 * st10489414
 * Bokang Lenkoane
 */


   
    public class ProductSales implements IProductSales{

    @Override
    public int TotalSales(int[][] productSales) {
       int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
       return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {
         int count = 0;
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
                count++;
            }
        }
        return (double) total / count;
            }

    @Override
    public int MaxSales(int[][] productSales) {
        int max = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > max)
                    max = sale;
            }
        }
       return max;
    }

    @Override
    public int MinSales(int[][] productSales) {
          int min = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < min)
                    min = sale;
            }
        }
        return min;
    }

    int MinSale(int[][] salesData) {
         int min = salesData[0][0];
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale < min)
                    min = sale;
            }
        }
        return min;
        
    }
     
    int MaxSale(int[][] salesData) {
         int max = salesData[0][0];
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale > max)
                    max = sale;
            }
        }
       return max;
    }
       
    }
    

