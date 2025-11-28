package app.classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdministrativeStaffOperations {

    // Function for adding an Administrative Staff
    public int addAdministrativeStaff(String phoneNumber, String email, String firstName, String lastName) {
        if (phoneNumber.isEmpty() || email.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("Error: One or more required fields are null.");
            return -1;
        }
        String query = "INSERT INTO administrative_staff (phone_number, email, first_name, last_name) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addStaffStatement = connection.prepareStatement(query, new String[] {"admin_id"})) {
            addStaffStatement.setString(1, phoneNumber);
            addStaffStatement.setString(2, email);
            addStaffStatement.setString(3, firstName);
            addStaffStatement.setString(4, lastName);
            addStaffStatement.executeUpdate();
            try (ResultSet resultSet = addStaffStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    int newId = resultSet.getInt(1);
                    System.out.println("Administrative Staff added with ID: " + newId);
                    return newId;
                } else {
                    throw new SQLException("Adding staff failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Function for returning Admin ID if an Admin is registered
    public int findAdministrativeStaff(String email) {
        if (email.isEmpty()) {
            System.out.println("Error: Required field is null.");
            return 0;
        }
        String query = "SELECT admin_id FROM administrative_staff WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement findAdminStaffStatement = connection.prepareStatement(query)) {
            findAdminStaffStatement.setString(1, email);
            ResultSet resultSet = findAdminStaffStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("admin_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Function to add a Room
    public void addRoom(int adminId, int capacity, String name) {
        if (adminId <= 0) {
            System.out.println("Error: Admin Id must be greater than 0.");
            return;
        }
        if (capacity <= 0) {
            System.out.println("Error: Capacity must be greater than 0.");
            return;
        }
        if (name == null) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }
        String query = "INSERT INTO rooms (admin_id, capacity, name) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addRoomStatement = connection.prepareStatement(query)) {
            addRoomStatement.setInt(1, adminId);
            addRoomStatement.setInt(2, capacity);
            addRoomStatement.setString(3, name);
            addRoomStatement.executeUpdate();
            System.out.println("Room added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to delete a Room
    public void deleteRoom(int roomId) {
        if (roomId <= 0) {
            System.out.println("Error: Room Id must be greater than 0.");
            return;
        }
        String query = "DELETE FROM rooms WHERE room_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement deleteRoomStatement = connection.prepareStatement(query)) {
            deleteRoomStatement.setInt(1, roomId);
            int rowDeleted = deleteRoomStatement.executeUpdate();
            if (rowDeleted > 0) {
                System.out.println("Room deleted.");
            } else {
                System.out.println("No room found with the given ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for returning a list of all Rooms
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT * FROM rooms ORDER BY room_id";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement getAllRoomsStatement = connection.createStatement();
             ResultSet resultSet = getAllRoomsStatement.executeQuery(query)) {
            while (resultSet.next()) {
                rooms.add(new Room(
                        resultSet.getInt("room_id"),
                        resultSet.getInt("admin_id"),
                        resultSet.getInt("capacity"),
                        resultSet.getString("name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } return rooms;
    }

    // Function for updating a Room based on given new value
    public void updateRoom(int adminId, int roomId, int selection, String newValue) {
        if (adminId <= 0 || roomId <= 0 || selection <= 0 || newValue.isEmpty()) {
            System.out.println("Error: One of the fields is incorrect");
            return;
        }
        String query = "";
        try (Connection connection = DatabaseConnection.getConnection()) {
            PreparedStatement updateRoomStatement = null;
            switch (selection) {
                case 1: { // Update Capacity
                    query = "UPDATE rooms SET capacity = ?, admin_id = ? WHERE room_id = ?";
                    updateRoomStatement = connection.prepareStatement(query);
                    updateRoomStatement.setInt(1, Integer.parseInt(newValue));
                    break;
                } case 2: { // Update Name
                    query = "UPDATE rooms SET name = ?, admin_id = ? WHERE room_id = ?";
                    updateRoomStatement = connection.prepareStatement(query);
                    updateRoomStatement.setString(1, newValue);
                    break;
                } default: {
                    System.out.println("Invalid option.");
                    return;
                }
            }
            updateRoomStatement.setInt(2, adminId);
            updateRoomStatement.setInt(3, roomId);
            updateRoomStatement.executeUpdate();
            System.out.println("Room updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for checking if a Room is available between given range
    private boolean checkRoomAvailability(int roomId, Timestamp startTime, Timestamp endTime, Integer excludeClassId) {
        if (roomId <= 0) {
            System.out.println("Error: Room Id must be greater than 0");
            return false;
        }
        String query = "SELECT COUNT(*) FROM fitness_classes " + "WHERE room_id = ? " + "AND (start_time < ? AND end_time > ?)";
        if (excludeClassId != null) {
            query += " AND class_id <> ?";
        }
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement roomAvailabilityStatement = connection.prepareStatement(query)) {
            roomAvailabilityStatement.setInt(1, roomId);
            roomAvailabilityStatement.setTimestamp(2, endTime);
            roomAvailabilityStatement.setTimestamp(3, startTime);
            if (excludeClassId != null) {
                roomAvailabilityStatement.setInt(4, excludeClassId);
            }
            ResultSet resultSet = roomAvailabilityStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1) == 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Function to add a Fitness Class
    public void addFitnessClass(int adminId, int trainerId, int roomId, int capacity, Timestamp startTime, Timestamp endTime, String name) {
        if (adminId <= 0 || trainerId <= 0 || roomId <= 0 ||capacity <= 0 || startTime == null || endTime == null || name.isEmpty()) {
            System.out.println("Error: One of the fields is incorrect");
            return;
        }

        if (startTime.after(endTime)) {
            System.out.println("Error: Start time cannot be after end time.");
            return;
        }
        TrainerOperations trainerOperations = new TrainerOperations();
        // Check Room availability
        if (!checkRoomAvailability(roomId, startTime, endTime, null)) {
            System.out.println("Adding Fitness Class Failure: Room is already booked during this time.");
            return;
        }

        // Check Trainer availability
        if (!trainerOperations.trainerAvailable(trainerId, startTime, endTime)) {
            System.out.println("Adding Fitness Class Failure: Trainer is not available during this time.");
            return;
        }

        // Verify Trainer is not double booked
        if (!trainerOperations.trainerNotTeaching(trainerId, startTime, endTime)) {
            System.out.println("Adding Fitness Class Failure: Trainer is already teaching another class during this time.");
            return;
        }

        String query = "INSERT INTO fitness_classes (admin_id, trainer_id, room_id, capacity, start_time, end_time, name) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addClassStatement = connection.prepareStatement(query)) {
            addClassStatement.setInt(1, adminId);
            addClassStatement.setInt(2, trainerId);
            addClassStatement.setInt(3, roomId);
            addClassStatement.setInt(4, capacity);
            addClassStatement.setTimestamp(5, startTime);
            addClassStatement.setTimestamp(6, endTime);
            addClassStatement.setString(7, name);
            addClassStatement.executeUpdate();
            System.out.println("Fitness Class added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to delete a Fitness Class
    public void deleteFitnessClass(int classId) {
        if (classId <= 0) {
            System.out.println("Error: Class Id must be greater than 0");
            return;
        }
        String query = "DELETE FROM fitness_classes WHERE class_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement deleteClassStatement = connection.prepareStatement(query)) {
            deleteClassStatement.setInt(1, classId);
            int rowDeleted = deleteClassStatement.executeUpdate();
            if (rowDeleted > 0) {
                System.out.println("Class deleted.");
            } else {
                System.out.println("No class found with the given ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for returning a list of all Fitness Classes
    public List<FitnessClass> getAllClasses() {
        List<FitnessClass> classes = new ArrayList<>();
        String getSQL = "SELECT * FROM fitness_classes ORDER BY class_id";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement getAllClassesStatement = connection.createStatement();
             ResultSet resultSet = getAllClassesStatement.executeQuery(getSQL)) {
            while (resultSet.next()) {
                classes.add(new FitnessClass(
                        resultSet.getInt("class_id"),
                        resultSet.getInt("admin_id"),
                        resultSet.getInt("trainer_id"),
                        resultSet.getInt("room_id"),
                        resultSet.getInt("capacity"),
                        resultSet.getTimestamp("start_time"),
                        resultSet.getTimestamp("end_time"),
                        resultSet.getString("name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } return classes;
    }

    // Function for updating a Fitness Class based on given new value
    public void updateFitnessClass(int adminId, int selection, int classId, String newValue) {
        if (adminId <= 0 || selection <= 0 || classId <= 0 || newValue.isEmpty()) {
            System.out.println("Error: One of the fields is incorrect");
            return;
        }
        TrainerOperations trainerOperations = new TrainerOperations();
        String query = "";

        try (Connection connection = DatabaseConnection.getConnection()) {
            PreparedStatement updateClassStatement = null;

            if (selection == 4 || selection == 5) { // Update Start Time or End Time
                // Get Current Class Information
                String getClassQuery = "SELECT trainer_id, room_id, start_time, end_time FROM fitness_classes WHERE class_id = ?";
                int trainerId = 0;
                int roomId = 0;
                Timestamp newStartTime = null;
                Timestamp newEndTime = null;
                try (PreparedStatement getClassStatement = connection.prepareStatement(getClassQuery)) {
                    getClassStatement.setInt(1, classId);
                    ResultSet resultSet = getClassStatement.executeQuery();
                    if (resultSet.next()) {
                        trainerId = resultSet.getInt("trainer_id");
                        roomId = resultSet.getInt("room_id");
                        Timestamp oldStartTime = resultSet.getTimestamp("start_time");
                        Timestamp oldEndTime = resultSet.getTimestamp("end_time");

                        if (selection == 4) { // Update Start Time
                            newStartTime = Timestamp.valueOf(newValue);
                            newEndTime = oldEndTime;
                        } else { // Update End Time
                            newStartTime = oldStartTime;
                            newEndTime = Timestamp.valueOf(newValue);
                        }
                    } else {
                        System.out.println("Update Fitness Class Failure: Class not found.");
                        return;
                    }
                }

                // Check Room availability excluding the current class
                if (!checkRoomAvailability(roomId, newStartTime, newEndTime, classId)) {
                    System.out.println("Update Fitness Class Failure: Room is already booked during this time.");
                    return;
                }

                // Check Trainer availability during new time frame
                if (!trainerOperations.trainerAvailable(trainerId, newStartTime, newEndTime)) {
                    System.out.println("Update Fitness Class Failure: Trainer is not available during this time.");
                    return;
                }

                // Check Trainer availability excluding the current class
                String checkTrainerQuery = "SELECT COUNT(*) FROM fitness_classes WHERE trainer_id = ? AND class_id <> ? AND (start_time < ? AND end_time > ?)";
                try (PreparedStatement checkTrainerAvailabilityStatement = connection.prepareStatement(checkTrainerQuery)) {
                    checkTrainerAvailabilityStatement.setInt(1, trainerId);
                    checkTrainerAvailabilityStatement.setInt(2, classId);
                    checkTrainerAvailabilityStatement.setTimestamp(3, newEndTime);
                    checkTrainerAvailabilityStatement.setTimestamp(4, newStartTime);
                    ResultSet resultSet = checkTrainerAvailabilityStatement.executeQuery();
                    if (resultSet.next() && resultSet.getInt(1) > 0) {
                        System.out.println("Update Fitness Class Failure: Trainer is already teaching another class during this time.");
                        return;
                    }
                }

                if (selection == 4) {
                    query = "UPDATE fitness_classes SET start_time = ?, admin_id = ? WHERE class_id = ?";
                    updateClassStatement = connection.prepareStatement(query);
                    updateClassStatement.setTimestamp(1, newStartTime);
                } else {
                    query = "UPDATE fitness_classes SET end_time = ?, admin_id = ? WHERE class_id = ?";
                    updateClassStatement = connection.prepareStatement(query);
                    updateClassStatement.setTimestamp(1, newEndTime);
                }
                updateClassStatement.setInt(2, adminId);
                updateClassStatement.setInt(3, classId);

            } else { // Other Updates
                switch (selection) {
                    case 1:
                        query = "UPDATE fitness_classes SET trainer_id = ?, admin_id = ? WHERE class_id = ?";
                        updateClassStatement = connection.prepareStatement(query);
                        updateClassStatement.setInt(1, Integer.parseInt(newValue));
                        break;
                    case 2:
                        query = "UPDATE fitness_classes SET room_id = ?, admin_id = ? WHERE class_id = ?";
                        updateClassStatement = connection.prepareStatement(query);
                        updateClassStatement.setInt(1, Integer.parseInt(newValue));
                        break;
                    case 3:
                        query = "UPDATE fitness_classes SET capacity = ?, admin_id = ? WHERE class_id = ?";
                        updateClassStatement = connection.prepareStatement(query);
                        updateClassStatement.setInt(1, Integer.parseInt(newValue));
                        break;
                    case 6:
                        query = "UPDATE fitness_classes SET name = ?, admin_id = ? WHERE class_id = ?";
                        updateClassStatement = connection.prepareStatement(query);
                        updateClassStatement.setString(1, newValue);
                        break;
                    default:
                        System.out.println("Invalid option.");
                        return;
                }
                updateClassStatement.setInt(2, adminId);
                updateClassStatement.setInt(3, classId);
            }
            updateClassStatement.executeUpdate();
            System.out.println("Fitness class updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for returning a list of all Trainers
    public List<Trainer> getAllTrainers() {
        List<Trainer> trainers = new ArrayList<>();
        String getSQL = "SELECT * FROM trainers ORDER BY trainer_id";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement getAllTrainersStatement = connection.createStatement();
             ResultSet resultSet = getAllTrainersStatement.executeQuery(getSQL)) {
            while (resultSet.next()) {
                trainers.add(new Trainer(
                        resultSet.getInt("trainer_id"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("email"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } return trainers;
    }
}
