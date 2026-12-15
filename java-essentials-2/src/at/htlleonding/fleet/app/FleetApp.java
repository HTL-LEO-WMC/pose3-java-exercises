package at.htlleonding.fleet.app;

import at.htlleonding.fleet.model.Car;
import at.htlleonding.fleet.model.EBike;
import at.htlleonding.fleet.model.Electric;
import at.htlleonding.fleet.model.FuelType;
import at.htlleonding.fleet.model.Loadable;
import at.htlleonding.fleet.model.Trip;
import at.htlleonding.fleet.model.Truck;
import at.htlleonding.fleet.model.Vehicle;

public class FleetApp {

    public static void main(String[] args) {
        System.out.println("Fleet manager");
        classesAndObjects();
        inheritance();
        objectMethods();
        fleet();
        recordsSealedEnums();
    }

    static void classesAndObjects() {
        System.out.println("\n-- classes and objects");
        System.out.println("created before: " + Vehicle.created());
        Car golf = new Car("L-123", "Golf");
        Car bus = new Car("L-456", "Bus", 9);
        System.out.println(golf.describe());
        System.out.println(bus.describe());
        golf.drive(120);
        golf.rename("Golf VIII");
        System.out.println(golf.describe() + ", max name length " + Vehicle.MAX_NAME_LENGTH);
        System.out.println("created after: " + Vehicle.created());
    }

    static void inheritance() {
        System.out.println("\n-- inheritance and interfaces");
        Vehicle[] garage = {
            new Car("L-123", "Golf"),
            new Truck("L-789", "Actros", 18_000),
            new EBike("L-001", "Cube", 90)
        };
        for (Vehicle v : garage) {                       // one loop, three describe() implementations
            System.out.println(v.describe());
        }
        Truck actros = (Truck) garage[1];
        actros.load(12_500);
        Loadable loadable = actros;                      // the same object, seen as its contract
        System.out.println("loaded " + loadable.loadKg() + " kg, " + actros.describe());
        Electric cube = (Electric) garage[2];
        System.out.println(cube.chargeHint());
    }

    static void objectMethods() {
        System.out.println("\n-- java.lang.Object");
        Car a = new Car("L-123", "Golf");
        Car b = new Car("L-123", "Golf GTI");
        Car c = a;
        System.out.println(a);                           // toString
        System.out.println("a == c: " + (a == c) + ", a == b: " + (a == b) + ", a.equals(b): " + a.equals(b));
        System.out.println("same hash: " + (a.hashCode() == b.hashCode()));
        Object something = new EBike("L-002", "Brompton", 60);
        if (something instanceof Electric e) {           // pattern: test and cast in one
            System.out.println("electric, " + e.chargeHint());
        }
        System.out.println("runtime class: " + something.getClass().getSimpleName()
                + ", is a Vehicle: " + (something instanceof Vehicle));
    }

    static void fleet() {
        System.out.println("\n-- the fleet");
        Fleet fleet = new Fleet();
        Car golf = new Car("L-123", "Golf");
        fleet.add(golf);
        fleet.add(new Truck("L-789", "Actros", 18_000), new EBike("L-001", "Cube", 90), new Car("L-333", "Zoe", 4));
        System.out.println(fleet.size() + " vehicles");

        rename(golf);                                    // the object changes
        String label = "golf";
        shout(label);                                    // the variable does not
        System.out.println(golf.getName() + " / " + label);

        golf.drive(80);
        Fleet.Stats stats = fleet.stats();               // static nested: Fleet.Stats
        System.out.println(stats);
        Fleet.Report report = fleet.new Report();        // inner: needs a Fleet
        System.out.print(report.render());
    }

    static void rename(Vehicle v) {
        v.rename("Renamed");                             // works on the caller's object
    }

    static void shout(String s) {
        s = s.toUpperCase();                             // reassigns the copy, the caller sees nothing
    }

    static void recordsSealedEnums() {
        System.out.println("\n-- records, sealed classes, enums");
        Trip trip = new Trip("Linz", "Wien", 185);
        System.out.println(trip + " long: " + trip.isLong() + ", equal to a copy: "
                + trip.equals(new Trip("Linz", "Wien", 185)));
        try {
            new Trip("Linz", "Linz", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("rejected: " + e.getMessage());
        }

        Truck actros = new Truck("L-789", "Actros", 18_000);
        actros.load(12_500);
        for (Vehicle v : new Vehicle[] {new Car("L-123", "Golf"), actros, new EBike("L-001", "Cube", 90)}) {
            System.out.println("toll for " + v.getName() + ": " + Fleet.toll(v));
        }

        for (FuelType fuel : FuelType.values()) {
            System.out.printf("%s: 10 %s cost %.2f EUR, ordinal %d%n", fuel, fuel.unit(), fuel.cost(10), fuel.ordinal());
        }
        FuelType parsed = FuelType.valueOf("DIESEL");
        System.out.println("parsed " + parsed + ", same constant: " + (parsed == FuelType.DIESEL));
    }
}
