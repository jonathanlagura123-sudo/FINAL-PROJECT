public abstract class Car implements Rentable {
    private String carId;
    private String model;
    private String type;
    private double dailyRate;
    private String status; 

    public Car(String carId, String model, String type, double dailyRate) {
        this.carId = carId;
        this.model = model;
        this.type = type;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public String getCarId() {
        return carId;
    }

    public String getModel() {
        return model;
    }

    public String getType() {
        return type;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public boolean isRented() {
        return "Rented".equalsIgnoreCase(status);
    }

    protected void markRented() {
        this.status = "Rented";
    }

    @Override
    public void returnCar() {
        this.status = "Available";
    }

    public abstract double calculateFee(int days);

    public abstract double getExtraCharge();

    @Override
    public double rent(int days) {
        if (isRented()) {
            throw new IllegalStateException(carId + " is already rented.");
        }
        if (days < 1) {
            throw new IllegalArgumentException("Number of days must be at least 1.");
        }
        double total = calculateFee(days);
        markRented();
        return total;
    }

    public void displayInfo() {
        System.out.printf("%-5s %-24s %-15s PHP %7.2f/day  %s%n",
                carId, model, type, dailyRate, status);
    }
}