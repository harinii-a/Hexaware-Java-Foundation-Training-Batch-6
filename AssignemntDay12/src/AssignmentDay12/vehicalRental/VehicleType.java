package AssignmentDay12.vehicalRental;


public enum VehicleType{
    CAR(2000),BIKE(500),VAN(3000);
    private double dailyRate;
    VehicleType(double rate){
        dailyRate=rate;
    }
    public double getDailyRate(){
        return dailyRate;
    }
}
