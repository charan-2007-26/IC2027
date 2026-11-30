package rental;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VehicleDAO dao = new VehicleDAO();
        try {
            dao.initializeSchema();
        } catch (SQLException e) {
            System.err.println("Could not initialize the vehicles table: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Enter your choice: ");
                try {
                    switch (choice) {
                        case 1 -> insertVehicle(scanner, dao);
                        case 2 -> displayAvailableVehicles(dao);
                        case 3 -> searchVehicle(scanner, dao);
                        case 4 -> rentVehicle(scanner, dao);
                        case 5 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 5.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                } catch (VehicleRentalException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Vehicle Rental.");
    }

    private static void printMenu() {
        System.out.println("===== VEHICLE RENTAL =====");
        System.out.println("1. Insert vehicle");
        System.out.println("2. Display available vehicles");
        System.out.println("3. Search vehicle by ID");
        System.out.println("4. Rent vehicle and calculate charges");
        System.out.println("5. Exit");
    }

    private static void insertVehicle(Scanner scanner, VehicleDAO dao) throws SQLException {
        int id = readPositiveInt(scanner, "Vehicle ID: ");
        String name = readNonEmptyString(scanner, "Vehicle name: ");
        String type = readVehicleType(scanner);
        double rentPerDay = readDailyRent(scanner);
        String availability = readAvailability(scanner);

        Vehicle vehicle = switch (type) {
            case "Car" -> new Car(id, name, rentPerDay, availability);
            case "Bike" -> new Bike(id, name, rentPerDay, availability);
            case "Truck" -> new Truck(id, name, rentPerDay, availability);
            default -> throw new IllegalArgumentException("Unsupported vehicle type.");
        };
        dao.insertVehicle(vehicle);
        System.out.println("Vehicle added successfully.");
    }

    private static void displayAvailableVehicles(VehicleDAO dao) throws SQLException {
        List<Vehicle> vehicles = dao.getAvailableVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No available vehicles found.");
        } else {
            vehicles.forEach(System.out::println);
        }
    }

    private static void searchVehicle(Scanner scanner, VehicleDAO dao) throws SQLException {
        int id = readPositiveInt(scanner, "Vehicle ID: ");
        Vehicle vehicle = dao.findById(id);
        System.out.println(vehicle == null ? "Vehicle not found." : vehicle);
    }

    private static void rentVehicle(Scanner scanner, VehicleDAO dao)
            throws SQLException, VehicleRentalException {
        int id = readPositiveInt(scanner, "Vehicle ID to rent: ");
        int days = readPositiveInt(scanner, "Number of rental days: ");
        Vehicle vehicle = dao.findById(id);
        if (vehicle == null) {
            throw new VehicleRentalException("Vehicle ID " + id + " was not found.");
        }
        if (!"AVAILABLE".equalsIgnoreCase(vehicle.getAvailability())) {
            throw new VehicleRentalException("Vehicle ID " + id + " is not available.");
        }

        double total = vehicle.calculateRent(days);
        dao.rentVehicle(id);
        System.out.printf("Vehicle rented for %d day(s). Total rent: %.2f%n", days, total);
    }

    private static String readVehicleType(Scanner scanner) {
        while (true) {
            String type = readNonEmptyString(scanner, "Vehicle type (Car, Bike, Truck): ");
            if (type.equalsIgnoreCase("car")) {
                return "Car";
            }
            if (type.equalsIgnoreCase("bike")) {
                return "Bike";
            }
            if (type.equalsIgnoreCase("truck")) {
                return "Truck";
            }
            System.out.println("Choose Car, Bike, or Truck.");
        }
    }

    private static String readAvailability(Scanner scanner) {
        while (true) {
            String availability = readNonEmptyString(scanner, "Availability (AVAILABLE or RENTED): ");
            if (availability.equalsIgnoreCase("available")) {
                return "AVAILABLE";
            }
            if (availability.equalsIgnoreCase("rented")) {
                return "RENTED";
            }
            System.out.println("Enter AVAILABLE or RENTED.");
        }
    }

    private static double readDailyRent(Scanner scanner) {
        while (true) {
            System.out.print("Rent per day: ");
            try {
                double rent = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(rent) && rent >= 0) {
                    return rent;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid non-negative amount.");
                continue;
            }
            System.out.println("Rent must be a finite non-negative amount.");
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }
}
