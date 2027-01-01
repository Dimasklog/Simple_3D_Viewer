package com.cgvsu.math;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Vector3fTest {

    @Test
    public void testCross(){
        Vector3f a = new Vector3f(1, 2, 3);
        Vector3f b = new Vector3f(4, 5, 6);

        Vector3f c = a.cross(b);

        Assertions.assertEquals(-3f, c.x);
        Assertions.assertEquals(6f, c.y);
        Assertions.assertEquals(-3f, c.z);
    }

    @Test
    public void testLength(){
        Vector3f a = new Vector3f(2, -3, 6);

        Assertions.assertEquals(7f, a.length());
    }

    @Test
    public void testAdd(){
        Vector3f a = new Vector3f(1, 2, 3);
        Vector3f b = new Vector3f(4, 5, 6);

        Vector3f c = a.add(b);

        Assertions.assertEquals(5f, c.x);
        Assertions.assertEquals(7f, c.y);
        Assertions.assertEquals(9f, c.z);
    }

    @Test
    public void testSubtract(){
        Vector3f a = new Vector3f(1, 2, 3);
        Vector3f b = new Vector3f(4, 5, 6);

        Vector3f c = a.subtract(b);

        Assertions.assertEquals(-3f, c.x);
        Assertions.assertEquals(-3f, c.y);
        Assertions.assertEquals(-3f, c.z);
    }

    @Test
    public void testMultiply(){
        Vector3f a = new Vector3f(1, 2, 3);
        float sc = 3f;

        Vector3f c = a.multiply(sc);

        Assertions.assertEquals(3f, c.x);
        Assertions.assertEquals(6f, c.y);
        Assertions.assertEquals(9f, c.z);
    }

    @Test
    public void testDivide(){
        Vector3f a = new Vector3f(4, 2, 6);
        float sc = 2f;
        float zero = 0f;

        Vector3f c = a.divide(sc);

        Assertions.assertThrows(ArithmeticException.class, () -> a.divide(zero));

        Assertions.assertEquals(2f, c.x);
        Assertions.assertEquals(1f, c.y);
        Assertions.assertEquals(3f, c.z);
    }

    @Test
    public void testDot(){
        Vector3f a = new Vector3f(1, 2, 3);
        Vector3f b = new Vector3f(4, 5, 6);

        Assertions.assertEquals(32, a.dot(b));
    }

    @Test
    public void testNormalize(){
        Vector3f a = new Vector3f(4, 3, 0);

        Vector3f b = new Vector3f(0.8f, 0.6f, 0f);

        Vector3f c = new Vector3f(1e-8f, 1e-10f, 1e-11f);

        Vector3f n = a.normalize();

        Assertions.assertThrows(ArithmeticException.class, () -> c.normalize());

        Assertions.assertNotSame(a, n);
        Assertions.assertTrue(n.equals(b));

        Assertions.assertEquals(4f, a.x);
        Assertions.assertEquals(3f, a.y);
        Assertions.assertEquals(0f, a.z);
    }
}
