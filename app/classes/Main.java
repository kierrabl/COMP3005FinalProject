package app.classes;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AdministrativeStaffOperations adminOps = new AdministrativeStaffOperations();
        TrainerOperations trainerOps = new TrainerOperations();
        MemberOperations memberOps = new MemberOperations();
        Scanner scanner = new Scanner(System.in);

        boolean exitProgram = false;

        while (!exitProgram) {
            System.out.println("Select Your Role to Login:");
            System.out.println("1. Administrative Staff");
            System.out.println("2. Trainer");
            System.out.println("3. Member");
            System.out.println("4. Exit Program");
            System.out.print("Choice: ");

            int roleChoice = scanner.nextInt();
            scanner.nextLine();

            if (roleChoice == 4) {
                exitProgram = true;
                continue;
            }

            int userId = 0;

            switch (roleChoice) {
                case 1: { // Administrative Staff
                    System.out.print("Enter your email to login: ");
                    String adminEmail = scanner.nextLine();

                    userId = adminOps.findAdministrativeStaff(adminEmail);
                    while (userId == 0 || userId == -1) {
                        System.out.println("\nPlease Register:");
                        System.out.print("Enter Phone Number: ");
                        String phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter First Name: ");
                        String firstName = scanner.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lastName = scanner.nextLine();
                        userId = adminOps.addAdministrativeStaff(phoneNumber, email, firstName, lastName);
                    }
                    break;
                } case 2: { // Trainer
                    System.out.print("Enter your email to login: ");
                    String trainerEmail = scanner.nextLine();

                    userId = trainerOps.findTrainer(trainerEmail);
                    while (userId == 0 || userId == -1) {
                        System.out.println("\nPlease Register:");
                        System.out.print("Enter Phone Number: ");
                        String phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter First Name: ");
                        String firstName = scanner.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lastName = scanner.nextLine();
                        userId = trainerOps.addTrainer(phoneNumber, email, firstName, lastName);
                    }
                    break;
                } case 3: { // Member
                    System.out.print("Enter your email to login: ");
                    String memberEmail = scanner.nextLine();

                    userId = memberOps.findMember(memberEmail);
                    while (userId == 0 || userId == -1) {
                        System.out.println("\nPlease Register:");
                        System.out.print("Enter Gender: ");
                        String gender = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        String phoneNumber = scanner.nextLine();
                        System.out.print("Enter First Name: ");
                        String firstName = scanner.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lastName = scanner.nextLine();
                        userId = memberOps.registerUser(gender, email, phoneNumber, firstName, lastName);
                    }
                    break;
                } default: {
                    System.out.println("Invalid role. Exiting.");
                    return;
                }
            }

            System.out.println("Logged in as ID: " + userId);

            boolean exit = false;

            while (!exit) {
                switch (roleChoice) {
                    case 1: { // Administrative Staff
                        System.out.println("\nAdministrative Staff Menu:");
                        System.out.println("1. Add Room");
                        System.out.println("2. Delete Room");
                        System.out.println("3. View Rooms");
                        System.out.println("4. Update Room");
                        System.out.println("5. Add Fitness Class");
                        System.out.println("6. Delete Fitness Class");
                        System.out.println("7. View Fitness Classes");
                        System.out.println("8. Update Fitness Class");
                        System.out.println("9. View Trainers");
                        System.out.println("10. Exit");
                        System.out.print("Choice: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice) {
                            case 1: {
                                System.out.print("Enter Capacity: ");
                                int capacity = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Name: ");
                                String name = scanner.nextLine();
                                adminOps.addRoom(userId, capacity, name);
                                break;
                            } case 2: {
                                List<Room> rooms = adminOps.getAllRooms();
                                if (rooms.isEmpty()) {
                                    System.out.println("No rooms found.");
                                } else {
                                    System.out.println("\nRooms:");
                                    rooms.forEach(System.out::println);
                                }
                                System.out.print("Enter Room Id to Delete: ");
                                int roomId = scanner.nextInt();
                                scanner.nextLine();
                                adminOps.deleteRoom(roomId);
                                break;
                            } case 3: {
                                List<Room> rooms = adminOps.getAllRooms();
                                if (rooms.isEmpty()) {
                                    System.out.println("No rooms found.");
                                } else {
                                    System.out.println("\nRooms:");
                                    rooms.forEach(System.out::println);
                                }
                                break;
                            } case 4: {
                                List<Room> rooms = adminOps.getAllRooms();
                                if (rooms.isEmpty()) {
                                    System.out.println("No rooms found.");
                                } else {
                                    System.out.println("\nRooms:");
                                    rooms.forEach(System.out::println);
                                }
                                System.out.print("Enter Room Id to Update: ");
                                int roomId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.println("Select Field to Update -> 1. Capacity  2. Name: ");
                                int fieldChoice = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Value: ");
                                String newValue = scanner.nextLine();
                                adminOps.updateRoom(userId, roomId, fieldChoice, newValue);
                                break;
                            } case 5: {
                                System.out.print("Enter Trainer Id: ");
                                int trainerId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Room Id: ");
                                int roomId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Capacity: ");
                                int capacity = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Start Time (yyyy-MM-dd HH:mm:ss): ");
                                Timestamp startTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter End Time (yyyy-MM-dd HH:mm:ss): ");
                                Timestamp endTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter Class Name: ");
                                String className = scanner.nextLine();
                                adminOps.addFitnessClass(userId, trainerId, roomId, capacity, startTime, endTime, className);
                                break;
                            } case 6: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                System.out.print("Enter Class Id to Delete: ");
                                int classId = scanner.nextInt();
                                scanner.nextLine();
                                adminOps.deleteFitnessClass(classId);
                                break;
                            } case 7: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                break;
                            } case 8: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                System.out.print("Enter Class Id to Update: ");
                                int classId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Select Field to Update -> 1. Trainer  2. Room  3. Capacity  4. Start Time  5. End Time  6. Name: ");
                                int fieldChoice = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Value: ");
                                String newValue = scanner.nextLine();
                                adminOps.updateFitnessClass(userId, fieldChoice, classId, newValue);
                                break;
                            } case 9: {
                                List<Trainer> trainers = adminOps.getAllTrainers();
                                if (trainers.isEmpty()) {
                                    System.out.println("No trainers found.");
                                } else {
                                    System.out.println("\nTrainers:");
                                    trainers.forEach(System.out::println);
                                }
                                break;
                            } case 10: {
                                exit = true;
                                break;
                            } default: {
                                System.out.println("Invalid choice.");
                                break;
                            }
                        }
                        break;
                    } case 2: { // Trainer
                        System.out.println("\nTrainer Menu:");
                        System.out.println("1. Add Availability");
                        System.out.println("2. Delete Availability");
                        System.out.println("3. View Availability");
                        System.out.println("4. Lookup Member");
                        System.out.println("5. View Fitness Classes");
                        System.out.println("6. View Classes Assigned");
                        System.out.println("7. Exit");
                        System.out.print("Choice: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice) {
                            case 1: {
                                System.out.print("Enter Start Time (yyyy-MM-dd HH:mm:ss): ");
                                Timestamp startTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter End Time (yyyy-MM-dd HH:mm:ss): ");
                                Timestamp endTime = Timestamp.valueOf(scanner.nextLine());
                                trainerOps.setAvailability(userId, startTime, endTime);
                                break;
                            } case 2: {
                                System.out.print("Enter Availability Id to Delete: ");
                                int availabilityId = scanner.nextInt();
                                scanner.nextLine();
                                trainerOps.deleteTrainerAvailability(availabilityId);
                                break;
                            } case 3: {
                                List<TrainerAvailability> availabilities = trainerOps.getAvailabilityForTrainer(userId);
                                if (availabilities.isEmpty()) {
                                    System.out.println("No availability found.");
                                } else {
                                    System.out.println("\nYour Availability:");
                                    availabilities.forEach(System.out::println);
                                }
                                break;
                            } case 4: {
                                List<String> members = trainerOps.getAllMembers();
                                if (members.isEmpty()) {
                                    System.out.println("No members found.");
                                } else {
                                    System.out.println("\nMembers:");
                                    members.forEach(System.out::println);
                                }
                                System.out.print("Enter Member First Name: ");
                                String firstName = scanner.nextLine();
                                System.out.print("Enter Member Last Name: ");
                                String lastName = scanner.nextLine();
                                System.out.println("\nMember Lookup:");
                                trainerOps.lookupMember(firstName, lastName);
                                break;
                            } case 5: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                break;
                            } case 6: {
                                List<FitnessClass> classes = trainerOps.getClassesTeaching(userId);
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes Assigned:");
                                    classes.forEach(System.out::println);
                                }
                                break;
                            } case 7: {
                                exit = true;
                                break;
                            } default: {
                                System.out.println("Invalid choice.");
                                break;
                            }
                        }
                        break;
                    } case 3: { // Member
                        System.out.println("\nMember Menu:");
                        System.out.println("1. Update Profile");
                        System.out.println("2. Add Health Metric");
                        System.out.println("3. View Health History");
                        System.out.println("4. Add Fitness Goal");
                        System.out.println("5. Update Fitness Goal");
                        System.out.println("6. Delete Fitness Goal");
                        System.out.println("7. Register For Fitness Class");
                        System.out.println("8. Un-Register From Fitness Class");
                        System.out.println("9. View Fitness Classes");
                        System.out.println("10. View Registered Fitness Classes");
                        System.out.println("11. View Fitness Goals");
                        System.out.println("12. Exit");
                        System.out.print("Choice: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice) {
                            case 1: {
                                System.out.print("Select Field to Update -> 1. Gender  2. Email  3. First Name  4. Last Name  5. Phone Number: ");
                                int fieldChoice = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Value: ");
                                String newValue = scanner.nextLine();
                                memberOps.updateProfile(fieldChoice, userId, newValue);
                                break;
                            } case 2: {
                                System.out.print("Enter Height (cm): ");
                                double height = scanner.nextDouble();
                                scanner.nextLine();
                                System.out.print("Enter Weight (lb): ");
                                double weight = scanner.nextDouble();
                                scanner.nextLine();
                                System.out.print("Enter Heart Rate (bpm): ");
                                int heartRate = scanner.nextInt();
                                scanner.nextLine();
                                memberOps.addHealthMetric(userId, height, weight, heartRate);
                                break;
                            } case 3: {
                                memberOps.healthHistory(userId);
                                break;
                            } case 4: {
                                System.out.print("Enter Goal Type (E.g. Weight Loss): ");
                                String goalType = scanner.nextLine();
                                System.out.print("Enter Goal Target (E.g. Lose 5lb): ");
                                String goalTarget = scanner.nextLine();
                                memberOps.addFitnessGoal(userId, goalType, goalTarget);
                                break;
                            } case 5: {
                                List<FitnessGoal> goals = memberOps.getFitnessGoals(userId);
                                if (goals.isEmpty()) {
                                    System.out.println("No fitness goals found.");
                                } else {
                                    System.out.println("\nFitness Goals:");
                                    goals.forEach(System.out::println);
                                }
                                System.out.println("Enter Fitness Goal ID to Update: ");
                                int goalId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.println("Select Field to Update -> 1. Goal Target  2. Status (Active/Inactive): ");
                                int fieldChoice = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Value: ");
                                String newValue = scanner.nextLine();
                                memberOps.updateFitnessGoal(fieldChoice, goalId, newValue);
                                break;
                            } case 6: {
                                List<FitnessGoal> goals = memberOps.getFitnessGoals(userId);
                                if (goals.isEmpty()) {
                                    System.out.println("No fitness goals found.");
                                } else {
                                    System.out.println("\nFitness Goals:");
                                    goals.forEach(System.out::println);
                                }
                                System.out.print("Enter Fitness Goal ID to Delete: ");
                                int goalId = scanner.nextInt();
                                scanner.nextLine();
                                memberOps.deleteFitnessGoal(goalId);
                                break;
                            } case 7: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                System.out.print("Enter Class ID to Register For: ");
                                int classId = scanner.nextInt();
                                scanner.nextLine();
                                memberOps.registerForClass(userId, classId);
                                break;
                            } case 8: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                System.out.print("Enter Class ID to Un-Register From: ");
                                int classId = scanner.nextInt();
                                scanner.nextLine();
                                memberOps.unRegisterClass(userId, classId);
                                break;
                            } case 9: {
                                List<FitnessClass> classes = adminOps.getAllClasses();
                                if (classes.isEmpty()) {
                                    System.out.println("No classes found.");
                                } else {
                                    System.out.println("\nFitness Classes:");
                                    classes.forEach(System.out::println);
                                }
                                break;
                            } case 10: {
                                List<FitnessClass> registeredClasses = memberOps.getRegisteredClasses(userId);
                                if (registeredClasses.isEmpty()) {
                                    System.out.println("No classes registered.");
                                } else {
                                    System.out.println("\nFitness Classes Registered:");
                                    registeredClasses.forEach(System.out::println);
                                }
                                break;
                            } case 11: {
                                List<FitnessGoal> goals = memberOps.getFitnessGoals(userId);
                                if (goals.isEmpty()) {
                                    System.out.println("No fitness goals found.");
                                } else {
                                    System.out.println("\nFitness Goals:");
                                    goals.forEach(System.out::println);
                                }
                                break;
                            } case 12: {
                                exit = true;
                                break;
                            } default: {
                                System.out.println("Invalid choice.");
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        }
        scanner.close();
    }
}