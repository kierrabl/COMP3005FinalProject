package app.classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerOperations {

    // Function to add Trainer
    public int addTrainer(String phoneNumber, String email, String firstName, String lastName) {
        if (phoneNumber.isEmpty() || email.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("Error: One or more required fields are null.");
            return -1;
        }
        String query = "INSERT INTO trainers (phone_number, email, first_name, last_name) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addTrainerStatement = connection.prepareStatement(query, new String[] {"trainer_id"})) {
            addTrainerStatement.setString(1, phoneNumber);
            addTrainerStatement.setString(2, email);
            addTrainerStatement.setString(3, firstName);
            addTrainerStatement.setString(4, lastName);
            addTrainerStatement.executeUpdate();
            try (ResultSet resultSet = addTrainerStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    int newId = resultSet.getInt(1);
                    System.out.println("Trainer added with ID: " + newId);
                    return newId;
                } else {
                    throw new SQLException("Adding Trainer failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Function to delete Trainer Availability
    public void deleteTrainerAvailability(int availabilityId) {
        if (availabilityId <= 0) {
            System.out.println("Error: Availability Id must be greater than 0");
            return;
        }
        String query = "DELETE FROM trainer_availability WHERE availability_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement deleteAvailabilityStatement = connection.prepareStatement(query)) {
            deleteAvailabilityStatement.setInt(1, availabilityId);
            int rowDeleted = deleteAvailabilityStatement.executeUpdate();
            if (rowDeleted > 0) {
                System.out.println("Trainer Availability deleted.");
            } else {
                System.out.println("No availability found with the given ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for returning a list of Trainer Availability for current Trainer
    public List<TrainerAvailability> getAvailabilityForTrainer(int trainerId) {
        List<TrainerAvailability> availabilities = new ArrayList<>();
        if (trainerId <= 0) {
            System.out.println("Error: Trainer Id must be greater than 0");
            return availabilities;
        }
        String getSQL = "SELECT * FROM trainer_availability WHERE trainer_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement getTrainerAvailabilityStatement = connection.prepareStatement(getSQL)) {
            getTrainerAvailabilityStatement.setInt(1, trainerId);
            ResultSet resultSet = getTrainerAvailabilityStatement.executeQuery();
            while (resultSet.next()) {
                availabilities.add(new TrainerAvailability(
                        resultSet.getInt("availability_id"),
                        resultSet.getInt("trainer_id"),
                        resultSet.getTimestamp("start_time"),
                        resultSet.getTimestamp("end_time")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return availabilities;
    }

    // Function for finding returning Trainer ID if a Trainer is registered
    public int findTrainer(String email) {
        if (email.isEmpty()){
            System.out.println("Error: Required field is null.");
            return 0;
        }
        String query = "SELECT trainer_id FROM trainers WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement findTrainerStatement = connection.prepareStatement(query)) {
            findTrainerStatement.setString(1, email);
            ResultSet resultSet = findTrainerStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("trainer_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Function to set Trainer Availability
    public void setAvailability(int trainerId, Timestamp startTime, Timestamp endTime) {
        if (trainerId <= 0) {
            System.out.println("Error: Trainer Id must be greater than 0");
            return;
        }
        String query = "INSERT INTO trainer_availability (trainer_id, start_time, end_time) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement addTrainerAvailabilityStatement = connection.prepareStatement(query)) {
            addTrainerAvailabilityStatement.setInt(1, trainerId);
            addTrainerAvailabilityStatement.setTimestamp(2, startTime);
            addTrainerAvailabilityStatement.setTimestamp(3, endTime);
            addTrainerAvailabilityStatement.executeUpdate();
            System.out.println("Trainer Availability added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function to look up Member by name with viewing their current Fitness Goal and latest Health Metric
    public void lookupMember(String firstName, String lastName) {
        if (firstName.isEmpty() || lastName.isEmpty()){
            System.out.println("Error: One or more required fields are null.");
            return;
        }
        String findMemberQuery = "SELECT member_id, first_name, last_name FROM members WHERE LOWER(first_name) LIKE LOWER(?) AND LOWER(last_name) LIKE LOWER(?);";
        String getGoalQuery = "SELECT goal_type, goal_target FROM fitness_goals WHERE member_id = ? AND status = ?";
        String getMetricQuery = "SELECT height, weight, heart_rate, timestamp FROM latest_health_metric WHERE member_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement findMemberStatement = connection.prepareStatement(findMemberQuery)) {
            findMemberStatement.setString(1, "%" + firstName.toLowerCase() + "%");
            findMemberStatement.setString(2, "%" + lastName.toLowerCase() + "%");

            ResultSet resultSet = findMemberStatement.executeQuery();
            if (!resultSet.next()) {
                System.out.println("Lookup Member Failure: No member found with that name.");
                return;
            }

            int memberId = resultSet.getInt("member_id");
            String firstNamePrint = resultSet.getString("first_name");
            String lastNamePrint = resultSet.getString("last_name");
            System.out.println("Name: " + firstNamePrint + " " + lastNamePrint);

            try (PreparedStatement findActiveGoalStatement = connection.prepareStatement(getGoalQuery)) {
                findActiveGoalStatement.setInt(1, memberId);
                findActiveGoalStatement.setString(2, "Active");
                ResultSet goalResult = findActiveGoalStatement.executeQuery();

                if (goalResult.next()) {
                    System.out.println("Current Goal: "
                            + goalResult.getString("goal_type")
                            + " = "
                            + goalResult.getString("goal_target"));
                } else {
                    System.out.println("Current Goal: No Active Goals");
                }
            }

            try (PreparedStatement findLastMetricStatement = connection.prepareStatement(getMetricQuery)) {
                findLastMetricStatement.setInt(1, memberId);
                ResultSet metricResult = findLastMetricStatement.executeQuery();

                if (metricResult.next()) {
                    System.out.println("Last Recorded Metric:");
                    System.out.printf("Height: %.2f | Weight: %.2f | Heart Rate: %d | Date: %s\n",
                            metricResult.getDouble("height"),
                            metricResult.getDouble("weight"),
                            metricResult.getInt("heart_rate"),
                            metricResult.getTimestamp("timestamp").toString());
                } else {
                    System.out.println("Last Recorded Metric: No recorded metrics");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function for returning a list of all Members by name
    public List<String> getAllMembers() {
        List<String> members = new ArrayList<>();
        String getSQL = "SELECT first_name, last_name FROM members";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement getMembersStatement = connection.createStatement();
             ResultSet resultSet = getMembersStatement.executeQuery(getSQL)) {
            while (resultSet.next()) {
                String fullName = resultSet.getString("first_name") + " " + resultSet.getString("last_name");
                members.add(fullName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return members;
    }

    // Function for checking if a Trainer is available between given range
    public boolean trainerAvailable(int trainerId, Timestamp startTime, Timestamp endTime) {
        if (trainerId <= 0) {
            System.out.println("Error: Trainer Id must be greater than 0");
            return false;
        }
        String query = "SELECT COUNT(*) FROM trainer_availability WHERE trainer_id = ? AND (start_time < ? AND end_time > ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement verifyTrainerAvailableStatement = connection.prepareStatement(query)) {
            verifyTrainerAvailableStatement.setInt(1, trainerId);
            verifyTrainerAvailableStatement.setTimestamp(2, startTime);
            verifyTrainerAvailableStatement.setTimestamp(3, endTime);

            ResultSet resultSet = verifyTrainerAvailableStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Function to verify a Trainer isn't already teaching a class during a given range
    public boolean trainerNotTeaching(int trainerId, Timestamp startTime, Timestamp endTime) {
        if (trainerId <= 0) {
            System.out.println("Error: Trainer Id must be greater than 0");
            return false;
        }
        String query = "SELECT COUNT(*) FROM fitness_classes WHERE trainer_id = ? AND (start_time < ? AND end_time > ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement verifyTrainerNotTeachingStatement = connection.prepareStatement(query)) {
            verifyTrainerNotTeachingStatement.setInt(1, trainerId);
            verifyTrainerNotTeachingStatement.setTimestamp(2, endTime);
            verifyTrainerNotTeachingStatement.setTimestamp(3, startTime);

            ResultSet resultSet = verifyTrainerNotTeachingStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1) == 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Function to display Classes teaching
    public List<FitnessClass> getClassesTeaching(int trainerId) {
        List<FitnessClass> classes = new ArrayList<>();
        if (trainerId <= 0) {
            System.out.println("Error: Trainer Id must be greater than 0");
            return classes;
        }
        String query = "SELECT * FROM fitness_classes WHERE trainer_id = ? ORDER BY class_id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement getClassesStatement = connection.prepareStatement(query)) {
            getClassesStatement.setInt(1, trainerId);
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
}
