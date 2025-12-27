public abstract class Vehicle implements Servicable{
    private int id;
    private static int idGen;
    private String model;
    private int year;
    private double basePrice;

    public Vehicle(String model, int year, double basePrice){
        id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId(){
        return id;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
    public double getBasePrice(){
        return basePrice;
    }
    public void setModel(String model){
        if (model != null) {
            if (!model.isEmpty()) {
                this.model = model;
            }
            else{
                throw new IllegalArgumentException("model must not be empty!");
            }
        }
        else{
            throw new IllegalArgumentException("model must not be empty!");
        }
    }
    public void setYear(int year){
        if (year >= 1886 && year <= 2025){
            this.year = year;
        }
        else {
            throw new IllegalArgumentException("Year must be in reasonable range!");
        }
    }
    public void setBasePrice(double basePrice){
        if  (basePrice > 0){
            this.basePrice = basePrice;
        }
        else {
            throw new IllegalArgumentException("Price must be more than zero!");
        }
    }
    public int getAge(int currentYear){
        if (currentYear >= year) {
            return currentYear - year;
        }
        else{
            throw new IllegalArgumentException("current year must be more than production year");
        }
    }
    public double calculateInsuranceFee(){
        return basePrice / 1000;
    }

    @Override
    public String toString(){
        return "ID: " + id + ", model: " + model + ", year: " + year + ", base price: " + basePrice;
    }
}
