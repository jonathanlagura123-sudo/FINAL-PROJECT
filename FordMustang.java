public class FordMustang extends Car {
    private double performanceFee;

    public FordMustang(String carId, String model, double dailyRate, double performanceFee) {
        super(carId, model, "Muscle Car", dailyRate);
        this.performanceFee = performanceFee;
    }

    @Override
    public double getExtraCharge() {
        return performanceFee;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + performanceFee;
    }
}