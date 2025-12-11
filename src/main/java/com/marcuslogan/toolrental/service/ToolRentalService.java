package com.marcuslogan.toolrental.service;

import com.marcuslogan.toolrental.domain.RentalAgreement;

import java.time.LocalDate;

public interface ToolRentalService {
    RentalAgreement checkout(String toolCode, int rentalDays, int discountPercent, LocalDate checkoutDate);
}
