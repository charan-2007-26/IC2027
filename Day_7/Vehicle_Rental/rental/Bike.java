package rental;

public class Bike extends Vehicle {
    public Bike(int vehicleId, String vehicleName, double rentPerDay, String availability) {
        super(vehicleId, vehicleName, "Bike", rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        validateDays(days);
        return getRentPerDay() * days * 0.9;
    }
}
