public class Car extends Vehicle {
    private int numberOfDoors;

    public Car (String model, int year, double basePrice, int numberOfDoors){
        super(model, year, basePrice);
        setNumberOfDoors(numberOfDoors);
    }

    public int getNumberOfDoors(){
        return numberOfDoors;
    }
    public void setNumberOfDoors(int numberOfDoors){
        if (numberOfDoors > 0) {
            this.numberOfDoors = numberOfDoors;
        }
        else{
            throw new IllegalArgumentException("number of doors must be more than zero!");
        }
    }

    @Override
    public void performService() {
        System.out.println(getModel() + "'s oil changed");
    }

    @Override
    public int getServiceIntervalKm() {
        return 3000;
    }

    @Override
    public double calculateInsuranceFee(){
        return getBasePrice() / getAge(2025);
    }
}
