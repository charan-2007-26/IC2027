package rental;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {
    public void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS vehicles (" +
                "vehicleId INT PRIMARY KEY, " +
                "vehicleName VARCHAR(100) NOT NULL, " +
                "vehicleType VARCHAR(20) NOT NULL, " +
                "rentPerDay DECIMAL(12, 2) NOT NULL, " +
                "availability VARCHAR(20) NOT NULL)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    public void insertVehicle(Vehicle vehicle) throws SQLException {
        validateVehicle(vehicle);
        String sql = "INSERT INTO vehicles (vehicleId, vehicleName, vehicleType, rentPerDay, availability) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicle.getVehicleId());
            statement.setString(2, vehicle.getVehicleName());
            statement.setString(3, vehicle.getVehicleType());
            statement.setDouble(4, vehicle.getRentPerDay());
            statement.setString(5, vehicle.getAvailability());
            statement.executeUpdate();
        }
    }

    public List<Vehicle> getAvailableVehicles() throws SQLException {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT vehicleId, vehicleName, vehicleType, rentPerDay, availability " +
                "FROM vehicles WHERE availability = 'AVAILABLE' ORDER BY vehicleId";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                vehicles.add(mapRow(results));
            }
        }
        return vehicles;
    }

    public Vehicle findById(int vehicleId) throws SQLException {
        String sql = "SELECT vehicleId, vehicleName, vehicleType, rentPerDay, availability " +
                "FROM vehicles WHERE vehicleId = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return mapRow(results);
                }
            }
        }
        return null;
    }

    public boolean updateAvailability(int vehicleId, String availability) throws SQLException {
        String normalized = normalizeAvailability(availability);
        String sql = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, normalized);
            statement.setInt(2, vehicleId);
            return statement.executeUpdate() > 0;
        }
    }

    public void rentVehicle(int vehicleId) throws SQLException, VehicleRentalException {
        String sql = "UPDATE vehicles SET availability = 'RENTED' " +
                "WHERE vehicleId = ? AND availability = 'AVAILABLE'";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);
            if (statement.executeUpdate() > 0) {
                return;
            }
        }

        if (findById(vehicleId) == null) {
            throw new VehicleRentalException("Vehicle ID " + vehicleId + " was not found.");
        }
        throw new VehicleRentalException("Vehicle ID " + vehicleId + " is not available.");
    }

    private Vehicle mapRow(ResultSet results) throws SQLException {
        int id = results.getInt("vehicleId");
        String name = results.getString("vehicleName");
        String type = results.getString("vehicleType");
        double rent = results.getDouble("rentPerDay");
        String availability = results.getString("availability");

        return switch (type.toLowerCase()) {
            case "car" -> new Car(id, name, rent, availability);
            case "bike" -> new Bike(id, name, rent, availability);
            case "truck" -> new Truck(id, name, rent, availability);
            default -> throw new SQLException("Unsupported vehicle type in database: " + type);
        };
    }

    private void validateVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null.");
        }
        if (vehicle.getVehicleId() <= 0) {
            throw new IllegalArgumentException("Vehicle ID must be greater than zero.");
        }
        if (vehicle.getVehicleName() == null || vehicle.getVehicleName().trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle name cannot be empty.");
        }
        if (!Double.isFinite(vehicle.getRentPerDay()) || vehicle.getRentPerDay() < 0) {
            throw new IllegalArgumentException("Daily rent must be a finite non-negative amount.");
        }
        normalizeAvailability(vehicle.getAvailability());
    }

    private String normalizeAvailability(String availability) {
        if (availability != null && availability.equalsIgnoreCase("AVAILABLE")) {
            return "AVAILABLE";
        }
        if (availability != null && availability.equalsIgnoreCase("RENTED")) {
            return "RENTED";
        }
        throw new IllegalArgumentException("Availability must be AVAILABLE or RENTED.");
    }
}
