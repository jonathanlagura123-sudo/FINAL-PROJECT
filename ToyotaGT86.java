public class ToyotaGT86 extends Car {
    private double handlingFee;

    public ToyotaGT86(String carId, String model, double dailyRate, double handlingFee) {
        super(carId, model, "Sports Coupe", dailyRate);
        this.handlingFee = handlingFee;
    }

    @Override
    public double getExtraCharge() {
        return handlingFee;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + handlingFee;
    }
}