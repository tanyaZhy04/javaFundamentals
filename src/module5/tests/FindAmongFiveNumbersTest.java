package module5.tests;

import module5.task1.FindAmongFiveNumbers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FindAmongFiveNumbersTest {

    FindAmongFiveNumbers f = new FindAmongFiveNumbers();
    int[] nums0 = new int[]{1, -2, -3, 4, 5};
    int[] nums1 = new int[]{1, 2, -3, -4, 5};
    int[] nums2 = new int[]{1, 0, 3, 4, 5};
    int[] nums3 = new int[]{-1, -2, 0, -4, -5};

    @Test
    void searchPositionOfSecondPositive() {
        assertEquals(3, f.searchPositionOfSecondPositive(nums0));
        assertEquals(1, f.searchPositionOfSecondPositive(nums1));
        assertEquals(2, f.searchPositionOfSecondPositive(nums2));
        assertEquals(-1, f.searchPositionOfSecondPositive(nums3));
    }

    @Test
    void positionAndValueOfMin() {
        assertArrayEquals(new int[]{-3, 2}, f.positionAndValueOfMin(nums0));
        assertArrayEquals(new int[]{-4, 3}, f.positionAndValueOfMin(nums1));
        assertArrayEquals(new int[]{0, 1}, f.positionAndValueOfMin(nums2));
        assertArrayEquals(new int[]{-5, 4}, f.positionAndValueOfMin(nums3));
    }

    @Test
    void productOfEvenNumbers() {
        assertEquals(-8, f.productOfEvenNumbers(nums0));
        assertEquals(-8, f.productOfEvenNumbers(nums1));
        assertEquals(4, f.productOfEvenNumbers(nums2));
        assertEquals(8, f.productOfEvenNumbers(nums3));
    }
}