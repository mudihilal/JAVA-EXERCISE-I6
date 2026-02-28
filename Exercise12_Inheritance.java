class Vehicle{
    protected String brand,model;
    protected int year;
    protected double price;

    public Vehicle(String b,String m,int y,double p){
        brand=b; model=m; year=y; price=p;
    }

    public void displayInfo(){
        System.out.println(brand+" "+model+" "+year+" "+price);
    }

    public void startEngine(){
        System.out.println(brand+" "+model+" engine started");
    }

    public void stopEngine(){
        System.out.println(brand+" "+model+" engine stopped");
    }
}

class Car extends Vehicle{
    private int numDoors;
    private String fuelType;

    public Car(String b,String m,int y,double p,int d,String f){
        super(b,m,y,p);
        numDoors=d; fuelType=f;
    }

    public void displayInfo(){
        super.displayInfo();
        System.out.println("Doors: "+numDoors+" Fuel: "+fuelType);
    }

    public void honk(){
        System.out.println(brand+" "+model+" says: Beep! Beep!");
    }

    public void openTrunk(){
        System.out.println("Opening trunk of "+brand+" "+model);
    }
}

class Motorcycle extends Vehicle{
    private int engineCC;
    private boolean hasHelmetStorage;

    public Motorcycle(String b,String m,int y,double p,int cc,boolean h){
        super(b,m,y,p);
        engineCC=cc; hasHelmetStorage=h;
    }

    public void displayInfo(){
        super.displayInfo();
        System.out.println("Engine: "+engineCC+"cc Storage: "+hasHelmetStorage);
    }

    public void wheelie(){
        System.out.println(brand+" "+model+" is doing a wheelie!");
    }

    public void kickStart(){
        System.out.println("Kick starting "+brand+" "+model);
    }
}

class ElectricCar extends Car{
    private double batteryCapacity;
    private int range;

    public ElectricCar(String b,String m,int y,double p,int d,String f,double bc,int r){
        super(b,m,y,p,d,f);
        batteryCapacity=bc; range=r;
    }

    public void startEngine(){
        System.out.println(brand+" "+model+" electric motor activated silently");
    }

    public void charge(){
        System.out.println("Charging "+brand+" "+model+"... "+batteryCapacity+" kWh");
    }

    public void displayBatteryStatus(){
        System.out.println("Range: "+range+" km");
    }
}

public class Exercise12_Inheritance{
    public static void main(String[] args){

        Car car=new Car("Toyota","Corolla",2023,45000000,4,"Petrol");
        Motorcycle m=new Motorcycle("Honda","CBR500R",2022,15000000,500,false);
        ElectricCar e=new ElectricCar("Tesla","Model 3",2024,85000000,4,"Electric",75,450);

        car.displayInfo();
        car.startEngine();
        car.honk();

        m.displayInfo();
        m.wheelie();

        e.displayInfo();
        e.startEngine();
        e.charge();

        Vehicle[] vehicles={car,m,e};
        for(Vehicle v:vehicles){
            v.startEngine();
        }
    }
}