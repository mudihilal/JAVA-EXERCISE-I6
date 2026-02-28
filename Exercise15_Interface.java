interface Switchable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

interface Dimmable {
    void setBrightness(int level);
    int getBrightness();
    void dim();
    void brighten();
}

interface TemperatureControllable {
    void setTemperature(double temp);
    double getTemperature();
    void increaseTemp(double amount);
    void decreaseTemp(double amount);
}

interface Schedulable {
    void scheduleOn(String time);
    void scheduleOff(String time);
    String getSchedule();
    void cancelSchedule();
}

interface EnergyMonitor {
    double getEnergyUsage();
    double getEstimatedCost(double ratePerKwh);
    void resetUsage();
}

class SmartLight implements Switchable, Dimmable, Schedulable, EnergyMonitor {
    private String name;
    private boolean isOn;
    private int brightness;
    private String schOn, schOff;
    private double energyUsed;

    public SmartLight(String name) {
        this.name = name;
        this.brightness = 100;
        this.energyUsed = 0.5;
    }

    public void turnOn() { isOn = true; System.out.println(name + " ON"); }
    public void turnOff() { isOn = false; System.out.println(name + " OFF"); }
    public boolean isOn() { return isOn; }

    public void setBrightness(int level) { this.brightness = level; }
    public int getBrightness() { return brightness; }
    public void dim() { brightness -= 10; }
    public void brighten() { brightness += 10; }

    public void scheduleOn(String time) { schOn = time; }
    public void scheduleOff(String time) { schOff = time; }
    public String getSchedule() { return "ON: " + schOn + " | OFF: " + schOff; }
    public void cancelSchedule() { schOn = null; schOff = null; }

    public double getEnergyUsage() { return energyUsed; }
    public double getEstimatedCost(double rate) { return energyUsed * rate; }
    public void resetUsage() { energyUsed = 0; }

    public void displayStatus() {
        System.out.println("=== " + name + " Status ===");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("Brightness: " + brightness + "%");
    }
}

class SmartHomeController {
    private Switchable[] devices;
    private int count;

    public SmartHomeController(int size) {
        devices = new Switchable[size];
        count = 0;
    }

    public void addDevice(Switchable device) {
        if (count < devices.length) {
            devices[count++] = device;
        }
    }

    public void turnAllOff() {
        for (int i = 0; i < count; i++) {
            devices[i].turnOff();
        }
    }

    public void displayAllDevices() {
        for (int i = 0; i < count; i++) {
            System.out.println("Device " + (i+1) + " status: " + devices[i].isOn());
        }
    }
}

public class Exercise15_Interface {
    public static void main(String[] args) {
        System.out.println("=== SMART HOME SYSTEM TEST ===\n");

        SmartLight light = new SmartLight("Sitting Room Light");
        light.turnOn();
        light.setBrightness(80);
        light.displayStatus();

        SmartHomeController home = new SmartHomeController(5);
        home.addDevice(light);
        
        System.out.println("\nGlobal Command:");
        home.turnAllOff();

        System.out.println("\n=== END OF TEST ===");
    }
}