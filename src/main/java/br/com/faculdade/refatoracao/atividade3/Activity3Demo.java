package br.com.faculdade.refatoracao.atividade3;

public class Activity3Demo {
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();

        double regularPrice = calculator.calculatePrice(100.0, 0, false);
        double premiumHolidayPrice = calculator.calculatePrice(100.0, 1, true);
        double vipHolidayPrice = calculator.calculatePrice(100.0, 2, true);

        System.out.println("Regular: " + regularPrice);
        System.out.println("Premium + feriado: " + premiumHolidayPrice);
        System.out.println("VIP + feriado: " + vipHolidayPrice);
    }
}
