public class DiscountCalculator {
    private final DiscountStrategy strategy;

    public DiscountCalculator(DiscountStrategy strategy){
        this.strategy = strategy;
    }

    public double calculate(double amount){
        return strategy.apply(amount);
    }
}
