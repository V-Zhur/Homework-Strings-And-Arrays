package ru.netology.stats.tests;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import ru.netology.stats.SalesAnalyzer;

import static org.junit.jupiter.api.Assertions.*;

class SalesAnalyzerTest {
    SalesAnalyzer analyzer = new SalesAnalyzer();

    @Test
    void totalSalesShouldReturnZeroForEmptyArray() {
        long[] sales = {};
        assertEquals(0, analyzer.totalSales(sales));
    }

    @Test
    void totalSalesShouldCalculateCorrectSum() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(180, analyzer.totalSales(sales));
    }

    // Тесты для averageSales()
    @Test
    void averageSalesShouldReturnZeroForEmptyArray() {
        long[] sales = {};
        assertEquals(0.0, analyzer.averageSales(sales));
    }

    @Test
    void averageSalesShouldCalculateCorrectAverage() {
        long[] sales = {10, 20, 30};
        assertEquals(20.0, analyzer.averageSales(sales));
    }

    // Тесты для maxSalesMonth()
    @Test
    void maxSalesMonthShouldReturnLastMaxMonth() {
        long[] sales = {8, 20, 13, 20, 17, 20};
        assertEquals(6, analyzer.maxSalesMonth(sales));
    }

    @Test
    void maxSalesMonthShouldReturnCorrectMonth() {
        long[] sales = {100, 200, 150};
        assertEquals(2, analyzer.maxSalesMonth(sales));
    }

    // Тесты для minSalesMonth()
    @Test
    void minSalesMonthShouldReturnLastMinMonth() {
        long[] sales = {15, 5, 10, 5};
        assertEquals(4, analyzer.minSalesMonth(sales));
    }

    @Test
    void minSalesMonthShouldHandleSingleElement() {
        long[] sales = {100};
        assertEquals(1, analyzer.minSalesMonth(sales));
    }

    // Тесты для belowAverageCount()
    @Test
    void belowAverageCountShouldCountCorrectly() {
        long[] sales = {10, 20, 30, 40};
        assertEquals(2, analyzer.belowAverageCount(sales));
    }

    @Test
    void belowAverageCountShouldReturnZeroForEqualValues() {
        long[] sales = {15, 15, 15};
        assertEquals(0, analyzer.belowAverageCount(sales));
    }

    // Тесты для aboveAverageCount()
    @Test
    void aboveAverageCountShouldCountCorrectly() {
        long[] sales = {5, 10, 15, 20};
        assertEquals(2, analyzer.aboveAverageCount(sales));
    }

    @Test
    void aboveAverageCountShouldReturnZeroForEqualValues() {
        long[] sales = {20, 20, 20};
        assertEquals(0, analyzer.aboveAverageCount(sales));
    }
}


