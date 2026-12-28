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

    @Test
    void testSegmentInTrianglePlaneOutsideTriangle() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                0.0f, 0.3f, 0.0f, 0.1f, 0.4f, 0.3f,
                0.1f, 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f, 0.0f, segment, triangle);
        assertEquals(0.04f, distanceSquared, 1E-6f);
        assertTrue(segment.equals(new Vector3f(0.0f, 0.3f, 0.0f), 1E-6f));
        assertTrue(triangle.equals(new Vector3f(0.0f, 0.1f, 0.0f), 1E-6f));
    }

    @Test
    void testSegmentInTrianglePlaneOutsideTriangleDouble() {
        Vector3d segment = new Vector3d(), triangle = new Vector3d();
        double distanceSquared = Intersectiond.findClosestPointsLineSegmentTriangle(
                0.0, 0.3, 0.0, 0.1, 0.4, 0.3,
                0.1, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0, 0.1, 0.0, segment, triangle);
        assertEquals(0.04, distanceSquared, 1E-15);
        assertTrue(segment.equals(new Vector3d(0.0, 0.3, 0.0), 1E-15));
        assertTrue(triangle.equals(new Vector3d(0.0, 0.1, 0.0), 1E-15));
    }

    @Test
    void testNearlyParallelSegmentThroughTriangleFace() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        // The endpoints are just to either side of the plane z = x.
        float offset = 0x1p-22f;
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                1, -1, 1 - offset, 1, 2, 1 + offset, 4, 0, 4, 4, 4, 4, 0, 0, 0, segment, triangle);
        assertEquals(0.0f, distanceSquared);
        assertEquals(new Vector3f(1, 0.5f, 1), segment);
        assertEquals(segment, triangle);
    }

    @Test
    void testSegmentThroughThinTriangleFace() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        float h = 1E-4f;
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                1, -1, h, 1, 1, h, 4, 0, 0, 0, 0, 4 * h, 0, 0, 0, segment, triangle);
        assertEquals(0.0f, distanceSquared);
        assertEquals(new Vector3f(1, 0, h), segment);
        assertEquals(segment, triangle);
    }

    @Test
    void testSegmentThroughSmallTriangleEdgeDouble() {
        Vector3d segment = new Vector3d(), triangle = new Vector3d();
        // Clockwise in the yz-plane, with the intersection on the hypotenuse.
        double s = 1E-90;
        double distanceSquared = Intersectiond.findClosestPointsLineSegmentTriangle(
                -s, s, s, s, s, s, 0, 0, 0, 0, 0, 2 * s, 0, 2 * s, 0, segment, triangle);
        assertEquals(0.0, distanceSquared);
        assertEquals(new Vector3d(0, s, s), segment);
        assertEquals(segment, triangle);
    }

    @Test
    void testSegmentCrossesPlaneOutsideTriangle() {
        Vector3f segment = new Vector3f(), triangle = new Vector3f();
        float distanceSquared = Intersectionf.findClosestPointsLineSegmentTriangle(
                -1, 1, -2, -1, 1, 2, 0, 0, 0, 4, 0, 0, 0, 4, 0, segment, triangle);
        assertEquals(1.0f, distanceSquared);
        assertEquals(new Vector3f(-1, 1, 0), segment);
        assertEquals(new Vector3f(0, 1, 0), triangle);
    }
}
