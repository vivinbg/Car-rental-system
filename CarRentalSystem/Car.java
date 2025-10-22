public class Car {
    private String id;
    private String model;
    private boolean available;

    public Car(String id, String model) {
        this.id = id;
        this.model = model;
        this.available = true;
    }

    public String getId() { return id; }
    public String getModel() { return model; }
    public boolean isAvailable() { return available; }

    public void rent() { available = false; }
    public void returnCar() { available = true; }

    public String toString() {
        return "Car ID: " + id + ", Model: " + model + ", Available: " + available;
    }
}