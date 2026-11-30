package rental;

public class Truck extends Vehicle {
    public Truck(int vehicleId, String vehicleName, double rentPerDay, String availability) {
        super(vehicleId, vehicleName, "Truck", rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        validateDays(days);
        return getRentPerDay() * days + 500.0;
    }
}
