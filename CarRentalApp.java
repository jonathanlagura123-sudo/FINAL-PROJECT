import java.util.Scanner;

public class CarRentalApp {
    public static void main(String[] args) {
        Car[] fleet = {
            new ToyotaGT86("C01", "Toyota GT86", 2800.00, 750.00),
            new FordMustang("C02", "Ford Mustang", 4200.00, 1200.00),
            new SkylineGTRR34("C03", "Nissan Skyline GT-R R34", 6500.00, 3000.00)
        };

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n[1] View cars  [2] Rent  [0] Exit");
            System.out.print("Choose: ");
            String input = scanner.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    listCars(fleet);
                    break;
                case 2:
                    processRental(fleet, scanner);
                    break;
                case 0:
                    System.out.println("Exiting Car Rental System.");
                    break;
                default:
                    System.out.println("Invalid menu option. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void listCars(Car[] fleet) {
        System.out.println("\nID    Model                    Type            Rate           Status");
        System.out.println("-------------------------------------------------------------------");
        for (Car car : fleet) {
            car.displayInfo(); 
        }
    }

    private static Car findCarById(Car[] fleet, String id) {
        for (Car car : fleet) {
            if (car.getCarId().equalsIgnoreCase(id)) {
                return car;
            }
        }
        return null;
    }

    private static void processRental(Car[] fleet, Scanner scanner) {
        listCars(fleet);

        System.out.print("\nEnter car ID: ");
        String id = scanner.nextLine().trim();
        Car selected = findCarById(fleet, id);

        if (selected == null) {
            System.out.println("Car ID '" + id + "' does not exist.");
            return;
        }

        if (selected.isRented()) {
            System.out.println(selected.getCarId() + " is already rented.");
            return;
        }

        System.out.print("Number of days: ");
        String daysInput = scanner.nextLine().trim();
        int days;
        try {
            days = Integer.parseInt(daysInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a whole number of days.");
            return;
        }

        if (days < 1) {
            System.out.println("Number of days must be at least 1.");
            return;
        }

        double baseAmount = selected.getDailyRate() * days;
        double extraCharge = selected.getExtraCharge();

        
        Rentable rentableCar = selected;
        double total = rentableCar.rent(days);

        System.out.println("\n--- RENTAL SUMMARY ---");
        System.out.printf("%-24s PHP %10.2f%n", selected.getModel() + " x " + days + " days", baseAmount);
        System.out.printf("%-24s PHP %10.2f%n", selected.getType() + " charge", extraCharge);
        System.out.printf("%-24s PHP %10.2f%n", "TOTAL", total);
        System.out.println(selected.getCarId() + " is now " + selected.getStatus() + ".");
    }
}