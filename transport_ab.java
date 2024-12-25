abstract class Transport {
    protected String transportType;
    protected int capacity;

    public Transport(String transportType, int capacity) {
        this.transportType = transportType;
        this.capacity = capacity;
    }

    public abstract void deliver();

    public void displayDetails() {
        System.out.println("Transport Type: " + transportType);
        System.out.println("Capacity: " + capacity + " units");
    }
}


class Truck extends Transport {
    public Truck(int capacity) {
        super("Truck", capacity);
    }

    @Override
    public void deliver() {
        System.out.println("Delivering goods via road using a truck.");
    }
}


class Ship extends Transport {
    public Ship(int capacity) {
        super("Ship", capacity);
    }

    @Override
    public void deliver() {
        System.out.println("Delivering goods via sea using a ship.");
    }
}


interface Maintenance {
    void performMaintenance(Transport transport);
}


class MaintenanceTeam implements Maintenance {
    @Override
    public void performMaintenance(Transport transport) {
        System.out.println("Performing maintenance for: " + transport.transportType);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        
        Truck truck = new Truck(5000);
        Ship ship = new Ship(10000);

        truck.displayDetails();
        truck.deliver();

        ship.displayDetails();
        ship.deliver();

        MaintenanceTeam maintenanceTeam = new MaintenanceTeam();
        maintenanceTeam.performMaintenance(truck);
        maintenanceTeam.performMaintenance(ship);
    }
}
