package br.com.faculdade.refatoracao.atividade3;

public class PriceCalculator {
    private static final double HOLIDAY_DISCOUNT = 0.05;

    public double calculatePrice(double basePrice, int customerType, boolean holiday) {
        CustomerType resolvedType = CustomerType.fromCode(customerType);
        double totalDiscount = calculateTotalDiscount(resolvedType, holiday);
        return applyDiscount(basePrice, totalDiscount);
    }

    private double calculateTotalDiscount(CustomerType customerType, boolean holiday) {
        double customerDiscount = customerType.baseDiscount();
        double holidayDiscount = holiday ? HOLIDAY_DISCOUNT : 0.0;
        return customerDiscount + holidayDiscount;
    }

    private double applyDiscount(double basePrice, double discount) {
        return basePrice * (1 - discount);
    }
}
