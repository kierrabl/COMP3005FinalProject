package app.classes;

public class Trainer {
    private int trainerId;
    private String phoneNumber;
    private String email;
    private String firstName;
    private String lastName;

    // Constructor
    public Trainer(int trainerId, String phoneNumber, String email, String firstName, String lastName) {
        this.trainerId = trainerId;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Name: %s %s | Email: %s | Phone: %s",
                trainerId,
                firstName,
                lastName,
                email,
                phoneNumber
        );
    }
}
