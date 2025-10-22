import java.util.*;

public class RentalService {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private Map<String, String> rentals = new HashMap<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(String carId, String customerId) {
        for (Car car : cars) {
            if (car.getId().equals(carId) && car.isAvailable()) {
                car.rent();
                rentals.put(carId, customerId);
                 System.out.println("Car rented successfully.");
                return;
            }
        }
         System.out.println("Car not available or doesn't exist.");
    }

    public void returnCar(String carId) {
        for (Car car : cars) {
            if (car.getId().equals(carId) && !car.isAvailable()) {
                car.returnCar();
                rentals.remove(carId);
                 System.out.println("Car returned successfully.");
                return;
            }
        }
         System.out.println("Car is not rented or doesn't exist.");
    }

    public void listCars() {
        for (Car car : cars) {
             System.out.println(car);
        }
    }

    public void listCustomers() {
        for (Customer customer : customers) {
             System.out.println(customer);
        }
    }

    public void showRentals() {
        for (String carId : rentals.keySet()) {
             System.out.println("Car " + carId + " is rented by Customer " + rentals.get(carId));
        }
    }
}
