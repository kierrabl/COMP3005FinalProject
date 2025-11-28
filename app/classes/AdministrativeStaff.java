package app.classes;

public class AdministrativeStaff {
    private int adminId;
    private String phoneNumber;
    private String email;
    private String firstName;
    private String lastName;

    // Constructor
    public AdministrativeStaff(int adminId, String phoneNumber, String email, String firstName, String lastName) {
        this.adminId = adminId;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
