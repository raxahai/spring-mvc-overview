package com.overview;

import static org.junit.Assert.*;

import org.junit.Test;

public class SumTest {
    @Test
    public void testAdd() {
        Sum sum = new Sum();
        int result = sum.add(5, 5);
        assertEquals(10, result);
    }
}
