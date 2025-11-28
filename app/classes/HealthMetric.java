package app.classes;

import java.sql.Timestamp;

public class HealthMetric {
    private int memberId;
    private int metricId;
    private double height;
    private double weight;
    private int heartRate;
    private Timestamp timestamp;

    // Constructor
    public HealthMetric(int memberId, int metricId, double height, double weight, int heartRate, Timestamp timestamp) {
        this.memberId = memberId;
        this.metricId = metricId;
        this.height = height;
        this.weight = weight;
        this.heartRate = heartRate;
        this.timestamp = timestamp;
    }
}
