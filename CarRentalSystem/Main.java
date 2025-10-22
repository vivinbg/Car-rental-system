import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RentalService service = new RentalService();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n--- Car Rental Menu ---");
             System.out.println("1. Add Car");
             System.out.println("2. Add Customer");
             System.out.println("3. Rent a Car");
             System.out.println("4. Return a Car");
             System.out.println("5. List Cars");
             System.out.println("6. List Customers");
             System.out.println("7. Show Rentals");
             System.out.println("0. Exit");
             System.out.print("Enter choice: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                     System.out.print("Car ID: ");
                    String cid = scanner.nextLine();
                     System.out.print("Model: ");
                    String model = scanner.nextLine();
                    service.addCar(new Car(cid, model));
                    break;
                case "2":
                     System.out.print("Customer ID: ");
                    String custId = scanner.nextLine();
                     System.out.print("Name: ");
                    String name = scanner.nextLine();
                    service.addCustomer(new Customer(custId, name));
                    break;
                case "3":
                     System.out.print("Car ID to rent: ");
                    String rentCarId = scanner.nextLine();
                     System.out.print("Customer ID: ");
                    String rentCustId = scanner.nextLine();
                    service.rentCar(rentCarId, rentCustId);
                    break;
                case "4":
                     System.out.print("Car ID to return: ");
                    String returnCarId = scanner.nextLine();
                    service.returnCar(returnCarId);
                    break;
                case "5":
                    service.listCars();
                    break;
                case "6":
                    service.listCustomers();
                    break;
                case "7":
                    service.showRentals();
                    break;
            }

        } while (!choice.equals("0"));

        scanner.close();
    }
}
