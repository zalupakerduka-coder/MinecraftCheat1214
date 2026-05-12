package com.example.cheat.util;

public class KalmanFilter {
    private double Q; // Process noise covariance
    private double R; // Measurement noise covariance
    private double x; // Estimated value
    private double P; // Estimation error covariance
    private double K; // Kalman gain

    public KalmanFilter(double processNoise, double measurementNoise) {
        this.Q = processNoise;
        this.R = measurementNoise;
        this.x = 0.0;
        this.P = 1.0;
        this.K = 0.0;
    }

    public double update(double measurement) {
        // Prediction step
        P = P + Q;

        // Update step
        K = P / (P + R);
        x = x + K * (measurement - x);
        P = (1 - K) * P;

        return x;
    }

    public void reset() {
        x = 0.0;
        P = 1.0;
    }

    public double getEstimate() {
        return x;
    }
}
