package br.com.faculdade.refatoracao.atividade3;

public enum CustomerType {
    REGULAR(0.0),
    PREMIUM(0.10),
    VIP(0.15);

    private final double baseDiscount;

    CustomerType(double baseDiscount) {
        this.baseDiscount = baseDiscount;
    }

    public double baseDiscount() {
        return baseDiscount;
    }

    public static CustomerType fromCode(int customerType) {
        return switch (customerType) {
            case 1 -> PREMIUM;
            case 2 -> VIP;
            default -> REGULAR;
        };
    }
}
