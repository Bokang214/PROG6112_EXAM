/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package prog6112_exam.QUESTION_2;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * st10489414
 * Bokang Lenkoane
 */


public class ProductSalesTest {
    
    private final int[][] TEST_DATA = {
        {300, 150, 700}, // Year 1
        {250, 200, 600}  // 2
    };
    
    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        ProductSales productSales = new ProductSales(TEST_DATA);
        int result = productSales.GetSalesOverLimit();
        assertEquals(2, result);
    }
    
    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        ProductSales productSales = new ProductSales(TEST_DATA);
        int result = productSales.GetSalesUnderLimit();
        assertEquals(4, result);
    }
    
    @Test
    public void GetTotalSales_ReturnsCorrectTotal() {
        ProductSales productSales = new ProductSales(TEST_DATA);
        int result = productSales.GetTotalSales();
        assertEquals(2200, result);
    }
    @Test
    public void GetAverageSales_ReturnsCorrectAverage() {
        ProductSales productSales = new ProductSales(TEST_DATA);
        double result = productSales.GetAverageSales();
        assertEquals(366.66, result, 0.01);
    }
    
    @Test
    public void GetProductsProcessed_ReturnsNumberOfYears() {
        ProductSales productSales = new ProductSales(TEST_DATA);
        int result = productSales.GetProductsProcessed();
        assertEquals(2, result);
    }
}
