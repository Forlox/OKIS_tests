package org.example;
import static org.example.Calculator.rowLn;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCalculator {
    @Test
    public static void testRow() {
        // Arrange - объявление/настройка того, что нужно для проведения теста
        final double NUMBER = 2;
        final int INDEX = 3;
        final double DELTA = 1e-4;
        double expectedResult = 14;
        double actualResult;

        // Act - действие, запуск тестируемой функции
        actualResult = rowLn(NUMBER, INDEX);

        // Assert - сравнение результатов
        Assert.assertEquals(actualResult, expectedResult, DELTA);
    }
}
