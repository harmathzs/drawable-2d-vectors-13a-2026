package com.example.drawable2dvectors13a2026;

import org.junit.Assert;
import org.junit.Test;

public class SimpleVector2DTest {
    private final double DELTA = 0.00001;

    @Test
    public void testInstantiate() {
        SimpleVector2D zero = (SimpleVector2D) SimpleVector2D.ZERO();
        SimpleVector2D a = new SimpleVector2D(1, 2);
        SimpleVector2D b = new SimpleVector2D("3, 4");

        Assert.assertEquals(3.0, b.getX(), DELTA);
        Assert.assertEquals(4.0, b.getY(), DELTA);
    }

    @Test
    public void testAdd() {
        SimpleVector2D a = new SimpleVector2D(1, 2);
        SimpleVector2D b = new SimpleVector2D(3, 4);

        SimpleVector2D c = (SimpleVector2D) a.add(b);

        Assert.assertEquals(4, c.getX(), DELTA);
        Assert.assertEquals(6, c.getY(), DELTA);
    }
}
