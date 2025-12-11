package com.marcuslogan.toolrental.domain;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class RentalAgreement {

    private final Tool tool;
    private final int rentalDays;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;
    private final BigDecimal dailyRentalCharge;
    private final int chargeDays;
    private final BigDecimal preDiscountCharge;
    private final int discountPercent;
    private final BigDecimal discountAmount;
    private final BigDecimal finalCharge;

    public RentalAgreement(
            Tool tool,
            int rentalDays,
            LocalDate checkoutDate,
            LocalDate dueDate,
            BigDecimal dailyRentalCharge,
            int chargeDays,
            BigDecimal preDiscountCharge,
            int discountPercent,
            BigDecimal discountAmount,
            BigDecimal finalCharge
    ) {
        this.tool = tool;
        this.rentalDays = rentalDays;
        this.checkoutDate = checkoutDate;
        this.dueDate = dueDate;
        this.dailyRentalCharge = dailyRentalCharge;
        this.chargeDays = chargeDays;
        this.preDiscountCharge = preDiscountCharge;
        this.discountPercent = discountPercent;
        this.discountAmount = discountAmount;
        this.finalCharge = finalCharge;
    }

    public Tool getTool() {
        return tool;
    }
    public int getRentalDays() {
        return rentalDays;
    }
    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public BigDecimal getDailyRentalCharge() {
        return dailyRentalCharge;
    }
    public int getChargeDays() {
        return chargeDays;
    }
    public BigDecimal getPreDiscountCharge() {
        return preDiscountCharge;
    }
    public int getDiscountPercent() {
        return discountPercent;
    }
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }
    public BigDecimal getFinalCharge() {
        return finalCharge;
    }

    public void printAgreement() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);

        System.out.println("Tool code: " + tool.getToolCode());
        System.out.println("Tool type: " + formatToolType(tool.getType()));
        System.out.println("Tool brand: " + tool.getBrand());
        System.out.println("Rental days: " + rentalDays);
        System.out.println("Checkout date: " + checkoutDate.format(dateFormatter));
        System.out.println("Due date: " + dueDate.format(dateFormatter));
        System.out.println("Daily rental charge: " + currencyFormatter.format(dailyRentalCharge));
        System.out.println("Charge days: " + chargeDays);
        System.out.println("Pre-discount charge: " + currencyFormatter.format(preDiscountCharge));
        System.out.println("Discount percent: " + discountPercent + "%");
        System.out.println("Discount amount: " + currencyFormatter.format(discountAmount));
        System.out.println("Final charge: " + currencyFormatter.format(finalCharge));
    }

    private String formatToolType(ToolType type) {
        String name = type.name().toLowerCase(Locale.US);
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

}
