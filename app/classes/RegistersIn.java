package app.classes;

public class RegistersIn {
    private int memberId;
    private int classId;
    public RegistersIn(int memberId, int classId) {
        this.memberId = memberId;
        this.classId = classId;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("Member ID: %d | Class ID: %d",
                memberId,
                classId);
    }
}
