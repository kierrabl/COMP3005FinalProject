package app.classes;

import java.sql.Timestamp;

public class FitnessClass {
    private int adminId;
    private int classId;
    private int trainerId;
    private int roomId;
    private int capacity;
    private Timestamp startTime;
    private Timestamp endTime;
    private String name;

    // Constructor
    public FitnessClass(int classId, int adminId, int trainerId, int roomId, int capacity, Timestamp startTime, Timestamp endTime, String name) {
        this.classId = classId;
        this.adminId = adminId;
        this.trainerId = trainerId;
        this.roomId = roomId;
        this.capacity = capacity;
        this.startTime = startTime;
        this.endTime = endTime;
        this.name = name;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Name: %s | Trainer ID: %d | Admin ID: %d | Room ID: %d | Capacity: %d | Start: %s | End: %s",
                classId,
                name,
                trainerId,
                adminId,
                roomId,
                capacity,
                startTime.toString(),
                endTime.toString()
        );
    }
}
