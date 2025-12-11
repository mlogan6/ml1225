package com.marcuslogan.toolrental;

import com.marcuslogan.toolrental.catalog.ToolCatalog;
import com.marcuslogan.toolrental.domain.RentalAgreement;
import com.marcuslogan.toolrental.service.HolidayService;
import com.marcuslogan.toolrental.service.ToolRentalService;
import com.marcuslogan.toolrental.service.ToolRentalServiceImpl;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ToolCatalog toolCatalog = new ToolCatalog();
        HolidayService holidayService = new HolidayService();
        ToolRentalService rentalService = new ToolRentalServiceImpl(toolCatalog, holidayService);

        RentalAgreement agreement = rentalService.checkout("JAKR", 5, 10, LocalDate.of(2025, 5, 2));
        agreement.printAgreement();
    }
}
