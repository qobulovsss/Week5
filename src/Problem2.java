class SmartDevice {
    private String brand;
    private boolean isPowerOn;
    public SmartDevice(String brand) {
        this.brand = brand;
        this.isPowerOn = false;
    }
    public String getBrand() {
        return brand;
    }
    public boolean isPowerOn() {
        return isPowerOn;
    }
    public void setPowerOn(boolean powerOn) {
        isPowerOn = powerOn;
    }
    public void togglePower() {
        isPowerOn = !isPowerOn;
    }
    public String toString() {
        return "SmartDevice [Brand: " + brand + ", Power: " + (isPowerOn ? "ON" : "OFF") + "]";
    }
}
class Hub<T> {
    private T device;
    public Hub() {
        this.device = null;
    }
    public void storeDevice(T item) {
        this.device = item;
        System.out.println("Device stored in hub successfully!");
    }
    public T getDevice() {
        return device;
    }
    public void statusReport() {
        if (device == null) {
            System.out.println("Hub Status: No device connected");
        } else {
            System.out.println("Hub Status Report");
            System.out.println("Connected Device: " + device.toString());
            System.out.println("Device Type: " + device.getClass().getSimpleName());
        }
    }
}
class SmartLight extends SmartDevice {
    private int brightness;
    public SmartLight(String brand) {
        super(brand);
        this.brightness = 50; // Default brightness
    }
    public void setBrightness(int brightness) {
        this.brightness = Math.max(0, Math.min(100, brightness));
    }
    public String toString() {
        return super.toString() + " [Brightness: " + brightness + "%]";
    }
}
class SmartThermostat extends SmartDevice {
    private double temperature;
    public SmartThermostat(String brand) {
        super(brand);
        this.temperature = 22.0; // Default temperature in Celsius
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    public String toString() {
        return super.toString() + " [Temperature: " + temperature + "°C]";
    }
}
public class Problem2 {
    public static void main(String[] args) {
        System.out.println("Creating devices (they exist independently)...");
        SmartDevice lamp = new SmartDevice("Philips");
        SmartLight bedroomLight = new SmartLight("LIFX");
        SmartThermostat thermostat = new SmartThermostat("Nest");
        lamp.togglePower();
        bedroomLight.setBrightness(75);
        thermostat.setTemperature(21.5);
        System.out.println("\nDevices status (before connecting to hub):");
        System.out.println("Lamp: " + lamp);
        System.out.println("Bedroom Light: " + bedroomLight);
        System.out.println("Thermostat: " + thermostat);
        Hub<SmartDevice> genericHub = new Hub<>();
        Hub<SmartLight> lightHub = new Hub<>();
        Hub<SmartThermostat> thermostatHub = new Hub<>();
        System.out.println("\nStoring lamp in generic hub:");
        genericHub.storeDevice(lamp);
        System.out.println("\nStoring bedroom light in light hub:");
        lightHub.storeDevice(bedroomLight);

        System.out.println("\nStoring thermostat in thermostat hub:");
        thermostatHub.storeDevice(thermostat);
        System.out.println("\nGeneric Hub:");
        genericHub.statusReport();

        System.out.println("\nLight Hub:");
        lightHub.statusReport();

        System.out.println("\nThermostat Hub:");
        thermostatHub.statusReport();
        lamp.togglePower();
        bedroomLight.setBrightness(100);
        thermostat.setTemperature(23.0);

        System.out.println("\nUpdated status reports (reflecting device changes):");
        System.out.println("\nGeneric Hub:");
        genericHub.statusReport();

        System.out.println("Removing device from generic hub...");
        SmartDevice retrievedDevice = genericHub.getDevice();
        genericHub.storeDevice(null);

        System.out.println("\nHub status after removal:");
        genericHub.statusReport();

        System.out.println("\nBut the device still exists independently:");
        System.out.println("Retrieved device: " + retrievedDevice);
        retrievedDevice.togglePower();
        System.out.println("Device after toggling: " + retrievedDevice);

        Hub<SmartDevice> anotherHub = new Hub<>();
        anotherHub.storeDevice(retrievedDevice);
        anotherHub.statusReport();
    }
}