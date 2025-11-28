package app.classes;

public class Room {
    private int adminId;
    private int roomId;
    private int capacity;
    private String name;

    // Constructor
    public Room(int roomId, int adminId, int capacity, String name) {
        this.roomId = roomId;
        this.adminId = adminId;
        this.capacity = capacity;
        this.name = name;
    }

    // To string for printing purposes
    public String toString() {
        return String.format("ID: %d | Admin ID: %d | Name: %s | Capacity: %d",
                roomId,
                adminId,
                name,
                capacity);
    }
}
