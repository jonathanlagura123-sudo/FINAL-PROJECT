public class SkylineGTRR34 extends Car {
    private double collectorDeposit;

    public SkylineGTRR34(String carId, String model, double dailyRate, double collectorDeposit) {
        super(carId, model, "Performance", dailyRate);
        this.collectorDeposit = collectorDeposit;
    }

    @Override
    public double getExtraCharge() {
        return collectorDeposit;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + collectorDeposit;
    }
}