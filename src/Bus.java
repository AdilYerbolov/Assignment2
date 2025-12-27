public class Bus extends Vehicle{
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity){
        super(model, year, basePrice);

    }

    public int getPassengerCapacity(){
        return passengerCapacity;
    }
    public void setPassengerCapacity(int passengerCapacity){
        if(passengerCapacity > 0){
            this.passengerCapacity = passengerCapacity;
        }
        else{
            throw new IllegalArgumentException("passenger capacity must be more than zero!");
        }
    }

    @Override
    public void performService() {
        System.out.println(getModel() + " got cleaned");
    }

    @Override
    public int getServiceIntervalKm() {
        return 1500;
    }

    @Override
    public double calculateInsuranceFee(){
        return getBasePrice() / 2 * getAge(2025);
    }
}
