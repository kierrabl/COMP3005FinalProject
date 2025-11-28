package app.classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberOperations {

    // Function to register Member
    public int registerUser(String gender, String email, String phoneNumber, String firstName, String lastName) {
        if (gender.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("Error: One or more required fields are null.");
            return -1;
        }
        String query = "INSERT INTO members (gender, email, phone_number, first_name, last_name) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addMemberStatement = connection.prepareStatement(query, new String[] {"member_id"})) {
            addMemberStatement.setString(1, gender);
            addMemberStatement.setString(2, email);
            addMemberStatement.setString(3, phoneNumber);
            addMemberStatement.setString(4, firstName);
            addMemberStatement.setString(5, lastName);
            addMemberStatement.executeUpdate();

            try (ResultSet resultSet = addMemberStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    int newId = resultSet.getInt(1);
                    System.out.println("Member added with ID: " + newId);
                    return newId;
                } else {
                    throw new SQLException("Adding Member failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Function for finding returning Member ID if a Member is registered
    public int findMember(String email) {
        if (email.isEmpty()) {
            System.out.println("Error: Required field is null.");
            return 0;
        }
        String query = "SELECT member_id FROM members WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement findMemberStatement = connection.prepareStatement(query)) {
            findMemberStatement.setString(1, email);
            ResultSet resultSet = findMemberStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("member_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Function to add Fitness Goal
    public void addFitnessGoal(int memberId, String goalType, String goalTarget) {
        if (memberId <= 0) {
            System.out.println("Error: Member Id must be greater than 0");
            return;
        }
        if (goalType.isEmpty() || goalType.isEmpty()){
            System.out.println("Error: One or more required fields are null.");
            return;
        }
        String query = "INSERT INTO fitness_goals (member_id, goal_type, goal_target) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addGoalStatement = connection.prepareStatement(query)) {
            addGoalStatement.setInt(1, memberId);
            addGoalStatement.setString(2, goalType);
            addGoalStatement.setString(3, goalTarget);
            addGoalStatement.executeUpdate();
            System.out.println("Fitness goal added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to update Fitness Goal
    public void updateFitnessGoal(int selection, int goalId, String newValue) {
        if (selection <= 0 || goalId <= 0 || newValue.isEmpty()) {
            System.out.println("Error: One of the fields is incorrect");
            return;
        }
        String query = "";
        switch(selection) {
            case 1: { // Update Target
                query = "UPDATE fitness_goals SET goal_target = ? WHERE goal_id = ?";
                break;
            } case 2: { // Update Status
                query = "UPDATE fitness_goals SET status = ? WHERE goal_id = ?";
                break;
            } default: {
                System.out.println("Invalid selection.");
                return;
            }
        }
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement updateGoalStatement = connection.prepareStatement(query)) {
            updateGoalStatement.setString(1, newValue);
            updateGoalStatement.setInt(2, goalId);
            updateGoalStatement.executeUpdate();
            System.out.println("Fitness goal updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to delete a Fitness Goal
    public void deleteFitnessGoal(int goalId) {
        if (goalId <= 0) {
            System.out.println("Error: Goal Id must be greater than 0");
            return;
        }
        String query = "DELETE FROM fitness_goals WHERE goal_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement deleteGoalStatement = connection.prepareStatement(query)) {
            deleteGoalStatement.setInt(1, goalId);
            int rowDeleted = deleteGoalStatement.executeUpdate();
            if (rowDeleted > 0) {
                System.out.println("Fitness goal deleted.");
            } else {
                System.out.println("No fitness goal found with the given ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to add a Health Metric
    public void addHealthMetric(int memberId, double height, double weight, int heartRate) {
        if (memberId <= 0 || height <= 0 || height <= 0 || heartRate <= 0) {
            System.out.println("Error: All inputs must be greater than 0");
            return;
        }
        String query = "INSERT INTO health_metrics (member_id, height, weight, heart_rate) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addMetricStatement = connection.prepareStatement(query)) {
            addMetricStatement.setInt(1, memberId);
            addMetricStatement.setDouble(2, height);
            addMetricStatement.setDouble(3, weight);
            addMetricStatement.setInt(4, heartRate);
            addMetricStatement.executeUpdate();
            System.out.println("Health metric added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to update current Member profile
    public void updateProfile(int selection, int memberId, String newValue) {
        if (selection <= 0 || memberId <= 0 || newValue.isEmpty()) {
            System.out.println("Error: One of the fields is incorrect");
            return;
        }
        String query = "";
        switch(selection) {
            case 1: { // Update Gender
                query = "UPDATE members SET gender = ? WHERE member_id = ?";
                break;
            } case 2: { // Update Email
                query = "UPDATE members SET email = ? WHERE member_id = ?";
                break;
            } case 3: { // Update First Name
                query = "UPDATE members SET first_name = ? WHERE member_id = ?";
                break;
            } case 4: { // Update Last Name
                query = "UPDATE members SET last_name = ? WHERE member_id = ?";
                break;
            } case 5: { // Update Phone Number
                query = "UPDATE members SET phone_number = ? WHERE member_id = ?";
                break;
            } default: {
                System.out.println("Invalid option.");
                return;
            }
        }
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement updateProfileStatement = connection.prepareStatement(query)) {
            updateProfileStatement.setString(1, newValue);
            updateProfileStatement.setInt(2, memberId);
            updateProfileStatement.executeUpdate();
            System.out.println("Member updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to display all Health Metrics for current Member
    public void healthHistory(int memberId) {
        if (memberId <= 0) {
            System.out.println("Error: Member Id must be greater than 0");
            return;
        }
        String query = "SELECT height, weight, heart_rate, timestamp FROM health_metrics WHERE member_id = ? ORDER BY timestamp DESC";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement displayHealthHistoryStatement = connection.prepareStatement(query)) {
            displayHealthHistoryStatement.setInt(1, memberId);
            ResultSet resultSet = displayHealthHistoryStatement.executeQuery();

            System.out.println("\nHealth History:");
            boolean resultsExist = false;

            while (resultSet.next()) {
                resultsExist = true;
                double height = resultSet.getDouble("height");
                double weight = resultSet.getDouble("weight");
                int heartRate = resultSet.getInt("heart_rate");
                Timestamp time = resultSet.getTimestamp("timestamp");
                System.out.printf("Date: %s | Height: %.2f | Weight: %.2f | Heart Rate: %d\n",
                        time.toString(), height, weight, heartRate);
            }
            if (!resultsExist) {
                System.out.println("No health metrics found for this Member.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to register a Member for a class if capacity allows
    public void registerForClass(int memberId, int classId) {
        if (memberId <= 0 || classId <= 0) {
            System.out.println("Error: Ids must be greater than 0");
            return;
        }
        String checkIfEnrolledQuery = "SELECT COUNT(*) AS enrolled FROM registers_in WHERE member_id = ? AND class_id = ?";
        String checkCapacityQuery = "SELECT capacity, (SELECT COUNT(*) FROM registers_in WHERE class_id = ?) AS amount_enrolled FROM fitness_classes WHERE class_id = ?";
        String insertQuery = "INSERT INTO registers_in (class_id, member_id) VALUES (?, ?)";
        try (Connection connection = DatabaseConnection.getConnection()) {
            try (PreparedStatement checkEnrollmentStatement = connection.prepareStatement(checkIfEnrolledQuery)) {
                checkEnrollmentStatement.setInt(1, memberId);
                checkEnrollmentStatement.setInt(2, classId);
                ResultSet resultSet = checkEnrollmentStatement.executeQuery();
                if (resultSet.next() && resultSet.getInt("enrolled") > 0) {
                    System.out.println("Registration Failure: Already enrolled.");
                    return;
                }
            }
            try (PreparedStatement checkCapacityStatement = connection.prepareStatement(checkCapacityQuery)) {
                checkCapacityStatement.setInt(1, classId);
                checkCapacityStatement.setInt(2, classId);
                ResultSet resultSet = checkCapacityStatement.executeQuery();
                if (resultSet.next()) {
                    int capacity = resultSet.getInt("capacity");
                    int amountEnrolled = resultSet.getInt("amount_enrolled");

                    if (amountEnrolled >= capacity) {
                        System.out.println("Registration Failure: Class full.");
                        return;
                    }
                } else {
                    System.out.println("Registration Failure: Class not found.");
                    return;
                }
            }
            try (PreparedStatement registrationStatement = connection.prepareStatement(insertQuery)) {
                registrationStatement.setInt(1, classId);
                registrationStatement.setInt(2, memberId);
                registrationStatement.executeUpdate();
                System.out.println("Registration successful.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to un-register a Member from a Fitness Class
    public void unRegisterClass(int memberId, int classId) {
        if (memberId <= 0 || classId <= 0) {
            System.out.println("Error: Ids must be greater than 0");
            return;
        }
        String query = "DELETE FROM registers_in WHERE member_id = ? AND class_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement unRegisterStatement = connection.prepareStatement(query)) {
            unRegisterStatement.setInt(1, memberId);
            unRegisterStatement.setInt(2, classId);
            int rowsDeleted = unRegisterStatement.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Successfully unregistered from class.");
            } else {
                System.out.println("No registration found for the given member and class.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to display Fitness Classes registered in
    public List<FitnessClass> getRegisteredClasses(int memberId) {
        List<FitnessClass> classes = new ArrayList<>();
        if (memberId <= 0) {
            System.out.println("Error: Member Id must be greater than 0");
            return classes;
        }
        String query = "SELECT fitness_class.* FROM fitness_classes fitness_class JOIN registers_in registers ON fitness_class.class_id = registers.class_id WHERE registers.member_id = ? ORDER BY fitness_class.class_id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement getClassesStatement = connection.prepareStatement(query)) {
            getClassesStatement.setInt(1, memberId);
            ResultSet resultSet = getClassesStatement.executeQuery();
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
        }
        return classes;
    }

    // Function to display Fitness Goals
    public List<FitnessGoal> getFitnessGoals(int memberId) {
        List<FitnessGoal> goals = new ArrayList<>();
        if (memberId <= 0) {
            System.out.println("Error: Member Id must be greater than 0");
            return goals;
        }
        String query = "SELECT * FROM fitness_goals WHERE member_id = ? ORDER BY goal_id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement getGoalsStatement = connection.prepareStatement(query)) {
            getGoalsStatement.setInt(1, memberId);
            ResultSet resultSet = getGoalsStatement.executeQuery();
            while (resultSet.next()) {
                goals.add(new FitnessGoal(
                        resultSet.getInt("member_id"),
                        resultSet.getInt("goal_id"),
                        resultSet.getString("goal_type"),
                        resultSet.getString("goal_target"),
                        resultSet.getDate("creation_date"),
                        resultSet.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return goals;
    }
}
