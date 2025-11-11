package week09.adhityo.id.ac.umn;

public class Device {
    String brand;
    String model;

    public Device(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void displayInfo() {
        System.out.println("Device Info: Brand: " + this.brand + ", Model: " + this.model);
    }

    public interface Connectivity {
        void connectToWiFi(String networkName);
        void disconnectFromWiFi();
    }
}