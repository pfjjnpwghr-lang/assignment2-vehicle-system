public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Arman", "DL-1001");
        Driver driver2 = new Driver("Georges", "DL-2002");

        Vehicle car = new Car(
                "Toyota", 2022, 4, "Petrol", driver1);

        Vehicle motorcycle = new Motorcycle(
                "Honda", 2021, false, driver1);

        Vehicle truck = new Truck(
                "Volvo", 2020, 12.5, 6, driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n--- Vehicle information ---");

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            System.out.println("--- Driver information ---");

            vehicle.displayDriverInfo();
        }
    }
}