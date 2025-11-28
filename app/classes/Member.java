package app.classes;

import java.sql.Date;

public class Member {
    private int memberId;
    private String gender;
    private String email;
    private Date enrollmentDate;
    private String phoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public Member(int memberId, String gender, String email, Date enrollmentDate, String phoneNumber, String firstName, String lastName) {
        this.memberId = memberId;
        this.gender = gender;
        this.email = email;
        this.enrollmentDate = enrollmentDate;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Name: %s %s | Gender: %s | Email: %s | Phone: %s | Enrolled: %s",
                memberId,
                firstName,
                lastName,
                gender,
                email,
                phoneNumber,
                enrollmentDate.toString()
        );
    }
}
