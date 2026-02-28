public class Exercise1_MobilePhone {

    private String brand, model;
    private double price;
    private int batteryLevel;
    private boolean isOn;

    public Exercise1_MobilePhone() {
        brand = "Unknown";
        model = "Unknown";
        price = 0;
        batteryLevel = 100;
        isOn = false;
    }

    public Exercise1_MobilePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        setPrice(price);
        batteryLevel = 100;
        isOn = false;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public int getBatteryLevel() { return batteryLevel; }
    public boolean isOn() { return isOn; }

    public void setPrice(double price) {
        if (price > 0) this.price = price;
    }

    public void setBatteryLevel(int batteryLevel) {
        if (batteryLevel >= 0 && batteryLevel <= 100)
            this.batteryLevel = batteryLevel;
    }

    public void turnOn() {
        if (batteryLevel > 0) isOn = true;
    }

    public void turnOff() { isOn = false; }

    public void makeCall(String name) {
        if (isOn && batteryLevel >= 5) {
            batteryLevel -= 5;
            System.out.println("Calling " + name);
        }
    }

    public void chargeBattery(int minutes) {
        batteryLevel += minutes * 2;
        if (batteryLevel > 100) batteryLevel = 100;
    }

    public void displayInfo() {
        System.out.println(brand + " " + model);
        System.out.println("Price: " + price);
        System.out.println("Battery: " + batteryLevel + "%");
        System.out.println("On: " + isOn);
    }

    public static void main(String[] args) {
        Exercise1_MobilePhone p1 = new Exercise1_MobilePhone();
        Exercise1_MobilePhone p2 = new Exercise1_MobilePhone("Samsung","Galaxy S24",2500000);

        p2.turnOn();
        p2.makeCall("Ali");
        p2.makeCall("Fatma");
        p2.makeCall("John");
        p2.displayInfo();

        p2.chargeBattery(10);
        p2.displayInfo();
    }
}