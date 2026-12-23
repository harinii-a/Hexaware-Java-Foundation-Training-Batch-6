package AssignmentDay12.vehicalRental;

interface Insurable{
    double insuranceAmount();
}
abstract class Vehicle{
    private final String registrationNumber;
    private final VehicleType type;

    Vehicle(String reg,VehicleType type){
        if(reg==null || reg.isEmpty()) {
            throw new IllegalArgumentException("Invalid registration number");
        }
        this.registrationNumber=reg;
        this.type=type;
    }

    public String getRegistrationNumber(){
        return registrationNumber;
    }

    public VehicleType getType(){
        return type;
    }

    public double getDailyRate(){
        return type.getDailyRate();
    }

    abstract double lateFee(int days);
}

class Car extends Vehicle implements Insurable{
    Car(String reg){
        super(reg,VehicleType.CAR);
    }

    double lateFee(int days){
        return days*500;
    }

    public double insuranceAmount(){
        return 2000;
    }
}

class Bike extends Vehicle{
    Bike(String reg){
        super(reg,VehicleType.BIKE);
    }

    double lateFee(int days){
        return days*100;
    }
}

class Van extends Vehicle implements Insurable{
    Van(String reg){
        super(reg,VehicleType.VAN);
    }

    double lateFee(int days){
        return days*700;
    }

    public double insuranceAmount(){
        return 3000;
    }
}

class Customer{
    private int id;
    private String name;

    Customer(int id,String name){
        this.id=id;
        this.name=name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}

class Rental{
    private Vehicle vehicle;
    private Customer customer;
    private int days;

    Rental(Vehicle vehicle,Customer customer,int days){
        this.vehicle=vehicle;
        this.customer=customer;
        this.days=days;
    }

    public double calculateAmount(){
        return vehicle.getDailyRate()*days;
    }

    public Vehicle getVehicle(){
        return vehicle;
    }

    public Customer getCustomer(){
        return customer;
    }
}

class BillingService{
    public double calculateBill(Rental rental,int lateDays){
        return rental.calculateAmount()+rental.getVehicle().lateFee(lateDays);
    }
}

class RentalPrinter{
    public void print(Rental rental,double bill){
        System.out.println("Customer: "+rental.getCustomer().getName());
        System.out.println("Vehicle: "+rental.getVehicle().getType());

        System.out.println("Total Bill: "+bill);
    }
}

public class VehicleRental{
    public static void main(String[] args){
        Customer c=new Customer(1,"Arun");
        Vehicle v=new Car("12345");
        Rental r=new Rental(v,c,3);

        BillingService b=new BillingService();
        RentalPrinter p=new RentalPrinter();

        double bill=b.calculateBill(r,2);
        p.print(r,bill);
    }
}

