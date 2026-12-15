package at.htlleonding.fleet.app;

import at.htlleonding.fleet.model.Car;
import at.htlleonding.fleet.model.EBike;
import at.htlleonding.fleet.model.Truck;
import at.htlleonding.fleet.model.Vehicle;

import java.util.Arrays;
import java.util.Comparator;

public class Fleet {

    private Vehicle[] mVehicles = new Vehicle[0];

    public void add(Vehicle vehicle) {
        mVehicles = Arrays.copyOf(mVehicles, mVehicles.length + 1);
        mVehicles[mVehicles.length - 1] = vehicle;
    }

    public void add(Vehicle first, Vehicle... more) {    // overloading plus varargs
        add(first);
        for (Vehicle v : more) {
            add(v);
        }
    }

    public int size() {
        return mVehicles.length;
    }

    public Vehicle[] sortedByName() {
        Vehicle[] copy = mVehicles.clone();
        Arrays.sort(copy, new Comparator<Vehicle>() {   // an anonymous class
            @Override
            public int compare(Vehicle a, Vehicle b) {
                return a.getName().compareTo(b.getName());
            }
        });
        return copy;
    }

    public Stats stats() {
        int km = 0;
        for (Vehicle v : mVehicles) {
            km += v.getKilometres();
        }
        return new Stats(mVehicles.length, km);
    }

    public record Stats(int vehicles, int totalKm) { }  // a static nested record

    public class Report {                                // an inner class: it sees mVehicles

        public String render() {
            StringBuilder text = new StringBuilder();
            for (Vehicle v : sortedByName()) {
                text.append(v.describe()).append('\n');
            }
            return text.toString();
        }
    }

    public static int toll(Vehicle vehicle) {            // exhaustive: Vehicle is sealed, no default
        return switch (vehicle) {
            case Car c -> 10;
            case Truck t -> 25 + t.loadKg() / 1000;
            case EBike e -> 0;
        };
    }
}
