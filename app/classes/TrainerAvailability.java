package app.classes;

import java.sql.Timestamp;

public class TrainerAvailability {
    private int availabilityId;
    private int trainerId;
    private Timestamp startTime;
    private Timestamp endTime;

    // Constructor
    public TrainerAvailability(int availabilityId, int trainerId, Timestamp startTime, Timestamp endTime) {
        this.availabilityId = availabilityId;
        this.trainerId = trainerId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Trainer ID: %d | Start: %s | End: %s",
                availabilityId,
                trainerId,
                startTime.toString(),
                endTime.toString());
    }
}
