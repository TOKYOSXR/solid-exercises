package domain;

public interface PaymentGateway {
    PaymenteResult charge(double amount);
}

