public class Coupon10Discount implements DiscountStrategy {
    public double apply(double amount){
        return amount * 0.1;
    }
}
