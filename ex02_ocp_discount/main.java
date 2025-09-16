public class main {
    public static void main(String[] args) {
        double amount = 200.0;

        DiscountStrategy blackFriday = new BlackFridayDiscount();
        DiscountStrategy coupon10 = new Coupon10Discount();
        

        DiscountCalculator calc = new DiscountCalculator(blackFriday);
        System.out.println("Desconto Black Friday: " + calc.calculate(amount));

        calc = new DiscountCalculator(coupon10);
        System.out.println("Desconto coupon10: "  + calc.calculate(amount));

        
    }
}
