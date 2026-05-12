package com.example.cheat.util;

public class CatmullRomSpline {
    private static final float TENSION = 0.5f;

    public float interpolate(float p0, float p1, float t) {
        // Simplified Catmull-Rom for two points with assumed control points
        float t2 = t * t;
        float t3 = t2 * t;

        float h1 = 2 * t3 - 3 * t2 + 1;
        float h2 = -2 * t3 + 3 * t2;
        float h3 = t3 - 2 * t2 + t;
        float h4 = t3 - t2;

        // Assume control points p-1 and p2 are mirrored for simplicity
        float result = h1 * p1 + h2 * p0 + h3 * TENSION * (p1 - p0) + h4 * TENSION * (p0 - p1);
        return result;
    }

    public float interpolate(float p0, float p1, float p2, float p3, float t) {
        float t2 = t * t;
        float t3 = t2 * t;

        float h1 = 2 * t3 - 3 * t2 + 1;
        float h2 = -2 * t3 + 3 * t2;
        float h3 = t3 - 2 * t2 + t;
        float h4 = t3 - t2;

        float result = h1 * p1 + h2 * p2 + h3 * TENSION * (p2 - p0) + h4 * TENSION * (p3 - p1);
        return result;
    }
}
