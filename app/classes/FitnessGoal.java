package app.classes;

import java.sql.Date;

public class FitnessGoal {
    private int memberId;
    private int goalId;
    private String goalType;
    private String goalTarget;
    private Date creationDate;
    private String status;

    // Constructor
    public FitnessGoal(int memberId, int goalId, String goalType, String goalTarget, Date creationDate, String status) {
        this.memberId = memberId;
        this.goalId = goalId;
        this.goalType = goalType;
        this.goalTarget = goalTarget;
        this.creationDate = creationDate;
        this.status = status;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Member ID: %d | Type: %s | Target: %s | Created On: %s | Status: %s",
                goalId,
                memberId,
                goalType,
                goalTarget,
                creationDate.toString(),
                status);
    }
}
