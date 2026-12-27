/*
 * The MIT License
 *
 * Copyright (c) 2026 JOML contributors
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.joml.test;

import org.joml.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntersectionTest {

    @Test
    void testSegmentThroughTriangleFace() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        // Both endpoints project outside the triangle.
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                -2, 1, -2, 4, 1, 2, 0, 0, 0, 4, 0, 0, 0, 4, 0, segment, triangle);
        assertEquals(0.0f, distanceSquared);
        assertEquals(new Vector3f(1, 1, 0), segment);
        assertEquals(segment, triangle);
    }

    @Test
    void testSegmentThroughTriangleFaceDouble() {
        Vector3d segment = new Vector3d(), triangle = new Vector3d();
        double distanceSquared = Intersectiond.findClosestPointsLineSegmentTriangle(
                1, 1, 3, 1, 1, -1, 0, 0, 0, 4, 0, 0, 0, 4, 0, segment, triangle);
        assertEquals(0.0, distanceSquared);
        assertEquals(new Vector3d(1, 1, 0), segment);
        assertEquals(segment, triangle);
    }

    @Test
    void testSegmentStopsBeforeTriangleFace() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                1, 1, 3, 1, 1, 1, 0, 0, 0, 4, 0, 0, 0, 4, 0, segment, triangle);
        assertEquals(1.0f, distanceSquared);
        assertEquals(new Vector3f(1, 1, 1), segment);
        assertEquals(new Vector3f(1, 1, 0), triangle);
    }
}
