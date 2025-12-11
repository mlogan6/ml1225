package com.marcuslogan.toolrental.service;

import com.marcuslogan.toolrental.catalog.ToolCatalog;
import com.marcuslogan.toolrental.domain.RentalAgreement;
import com.marcuslogan.toolrental.domain.Tool;
import com.marcuslogan.toolrental.domain.ToolType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class ToolRentalServiceImpl implements ToolRentalService {

    private final ToolCatalog toolCatalog;
    private final HolidayService holidayService;

    public ToolRentalServiceImpl(ToolCatalog toolCatalog, HolidayService holidayService) {
        this.toolCatalog = toolCatalog;
        this.holidayService = holidayService;
    }

    @Override
    public RentalAgreement checkout(String toolCode, int rentalDays, int discountPercent, LocalDate checkoutDate) {
        // Implementation goes here
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental days must be at least 1");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100");
        }
        if (toolCode == null || toolCode.isBlank()) {
            throw new IllegalArgumentException("Tool code must be provided");
        }
        if (checkoutDate == null) {
            throw new IllegalArgumentException("Checkout date must be provided");
        }

        Tool tool = toolCatalog.getToolByCode(toolCode);
        if (tool == null) {
            throw new IllegalArgumentException("Tool with code " + toolCode + " not found");
        }
        ToolType toolType = tool.getType();
        if (toolType == null) {
            throw new IllegalArgumentException("Tool type for tool code " + toolCode + " not found");
        }
        BigDecimal dailyCharge = toolType.getDailyCharge();

        LocalDate dueDate  = checkoutDate.plusDays(rentalDays);

        int chargeDays = calculateChargeDays(checkoutDate, rentalDays, toolType);

        BigDecimal preDiscountCharge = dailyCharge.multiply(BigDecimal.valueOf(chargeDays));
        BigDecimal discountAmount = preDiscountCharge.multiply(BigDecimal.valueOf(discountPercent)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal finalCharge = preDiscountCharge.subtract(discountAmount).setScale(2, RoundingMode.HALF_UP);

        return new RentalAgreement(
            tool,
            rentalDays,
            checkoutDate,
            dueDate,
            dailyCharge,
            chargeDays,
            preDiscountCharge.setScale(2, RoundingMode.HALF_UP),
            discountPercent,
            discountAmount,
            finalCharge
        );
    }

    private int calculateChargeDays(LocalDate checkoutDate, int rentalDays, ToolType toolType) {
        int chargeDays = 0;

        for (int i = 1; i <= rentalDays; i++) {
            LocalDate currentDate = checkoutDate.plusDays(i);

            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
            boolean isWeekend = dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
            boolean isHoliday = holidayService.isHoliday(currentDate);

            boolean shouldCharge;

            if (isHoliday) {
                shouldCharge = toolType.isHolidayCharge();
            } else if (isWeekend) {
                shouldCharge = toolType.isWeekendCharge();
            } else {
                shouldCharge = toolType.isWeekdayCharge();
            }

            if (shouldCharge) {
                chargeDays++;
            }
        }
        return chargeDays;
    }
}
