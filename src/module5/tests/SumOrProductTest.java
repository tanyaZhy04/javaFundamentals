package module5.tests;

import module5.task1.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SumOrProductTest {

    @Test
    void culcSumOrProduct() {
        assertEquals(15, SumOrProduct.culcSumOrProduct(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}));
        assertEquals(120, SumOrProduct.culcSumOrProduct(new int[]{1, -2, 3, 4, 5, 1, 2, 3, 4, 5}));
        assertEquals(-360, SumOrProduct.culcSumOrProduct(new int[]{1, 2, 3, 4, 0, -2, -1, -3, 6, 10}));
    }
}