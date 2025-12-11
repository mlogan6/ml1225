package service;

import com.marcuslogan.toolrental.catalog.ToolCatalog;
import com.marcuslogan.toolrental.service.HolidayService;
import com.marcuslogan.toolrental.service.ToolRentalService;
import com.marcuslogan.toolrental.service.ToolRentalServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ToolRentalServiceImplTest {
    private ToolRentalService rentalService;

    @BeforeEach
    void setUp() {
        ToolCatalog catalog = new ToolCatalog();
        HolidayService holidayService = new HolidayService();
        rentalService = new ToolRentalServiceImpl(catalog, holidayService);
    }

    @Test
    void checkout_withDiscountGreaterThan100_throwsException() {
        LocalDate checkoutDate = LocalDate.of(2015, 9, 3);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> rentalService.checkout("JAKR", 5, 101, checkoutDate)
        );
        assertEquals("Discount percent must be between 0 and 100", exception.getMessage());
    }

    @Test
    void checkout_withRentalDaysLessThan1_throwsException() {
        LocalDate checkoutDate = LocalDate.of(2015, 9, 3);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> rentalService.checkout("JAKR", 0, 10, checkoutDate)
        );
        assertEquals("Rental days must be at least 1", exception.getMessage());
    }

    @Test
    void checkout_withNullToolCode_throwsException() {
        LocalDate checkoutDate = LocalDate.of(2015, 9, 3);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> rentalService.checkout(null, 5, 10, checkoutDate)
        );
        assertEquals("Tool code must be provided", exception.getMessage());
    }

    @Test
    void checkout_withNullCheckoutDate_throwsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> rentalService.checkout("JAKR", 5, 10, null)
        );
        assertEquals("Checkout date must be provided", exception.getMessage());
    }

    @Test
    void checkout_withInvalidToolCode_throwsException() {
        LocalDate checkoutDate = LocalDate.of(2015, 9, 3);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> rentalService.checkout("INVALID", 5, 10, checkoutDate)
        );
        assertEquals("Tool with code INVALID not found", exception.getMessage());
    }

    @Test
    void checkout_withValidInputs_returnsRentalAgreement() {
        // Valid Input #1
        LocalDate checkoutDate1 = LocalDate.of(2020, 7, 2);
        var agreement1 = rentalService.checkout("LADW", 3, 10, checkoutDate1);

        assertEquals("LADW", agreement1.getTool().getToolCode());
        assertEquals(3, agreement1.getRentalDays());
        assertEquals(checkoutDate1, agreement1.getCheckoutDate());
        assertEquals(LocalDate.of(2020, 7, 5), agreement1.getDueDate());
        assertEquals(1.99, agreement1.getDailyRentalCharge().doubleValue());
        assertEquals(2, agreement1.getChargeDays());
        assertEquals(3.98, agreement1.getPreDiscountCharge().doubleValue());
        assertEquals(10, agreement1.getDiscountPercent());
        assertEquals(0.40, agreement1.getDiscountAmount().doubleValue());
        assertEquals(3.58, agreement1.getFinalCharge().doubleValue());
        
        // Valid Input #2
        LocalDate checkoutDate2 = LocalDate.of(2015, 7, 2);
        var agreement2 = rentalService.checkout("CHNS", 5, 25, checkoutDate2);
            
        assertEquals("CHNS", agreement2.getTool().getToolCode());
        assertEquals(5, agreement2.getRentalDays());
        assertEquals(checkoutDate2, agreement2.getCheckoutDate());
        assertEquals(LocalDate.of(2015, 7, 7), agreement2.getDueDate());
        assertEquals(1.49, agreement2.getDailyRentalCharge().doubleValue());
        assertEquals(3, agreement2.getChargeDays());
        assertEquals(4.47, agreement2.getPreDiscountCharge().doubleValue());
        assertEquals(25, agreement2.getDiscountPercent());
        assertEquals(1.12, agreement2.getDiscountAmount().doubleValue());
        assertEquals(3.35, agreement2.getFinalCharge().doubleValue());

        // Valid Input #3
        LocalDate checkoutDate3 = LocalDate.of(2015, 9, 3);
        var agreement3 = rentalService.checkout("JAKD", 6, 0, checkoutDate3);
        assertEquals("JAKD", agreement3.getTool().getToolCode());
        assertEquals(6, agreement3.getRentalDays());
        assertEquals(checkoutDate3, agreement3.getCheckoutDate());
        assertEquals(LocalDate.of(2015, 9, 9), agreement3.getDueDate());
        assertEquals(2.99, agreement3.getDailyRentalCharge().doubleValue());
        assertEquals(3, agreement3.getChargeDays());
        assertEquals(8.97, agreement3.getPreDiscountCharge().doubleValue());
        assertEquals(0, agreement3.getDiscountPercent());
        assertEquals(0.00, agreement3.getDiscountAmount().doubleValue());
        assertEquals(8.97, agreement3.getFinalCharge().doubleValue());

        // Valid Input #4
        LocalDate checkoutDate4 = LocalDate.of(2015, 7, 2);
        var agreement4 = rentalService.checkout("JAKR", 9, 0, checkoutDate4);
        assertEquals("JAKR", agreement4.getTool().getToolCode());
        assertEquals(9, agreement4.getRentalDays());
        assertEquals(checkoutDate4, agreement4.getCheckoutDate());
        assertEquals(LocalDate.of(2015, 7, 11), agreement4.getDueDate());
        assertEquals(2.99, agreement4.getDailyRentalCharge().doubleValue());
        assertEquals(5, agreement4.getChargeDays());
        assertEquals(14.95, agreement4.getPreDiscountCharge().doubleValue());
        assertEquals(0, agreement4.getDiscountPercent());
        assertEquals(0.00, agreement4.getDiscountAmount().doubleValue());
        assertEquals(14.95, agreement4.getFinalCharge().doubleValue());
        
        // Valid Input #5
        LocalDate checkoutDate5 = LocalDate.of(2020, 7, 2);
        var agreement5 = rentalService.checkout("JAKR", 4, 50, checkoutDate5);
        assertEquals("JAKR", agreement5.getTool().getToolCode());
        assertEquals(4, agreement5.getRentalDays());
        assertEquals(checkoutDate5, agreement5.getCheckoutDate());
        assertEquals(LocalDate.of(2020, 7, 6), agreement5.getDueDate());
        assertEquals(2.99, agreement5.getDailyRentalCharge().doubleValue());
        assertEquals(1, agreement5.getChargeDays());
        assertEquals(2.99, agreement5.getPreDiscountCharge().doubleValue());
        assertEquals(50, agreement5.getDiscountPercent());
        assertEquals(1.50, agreement5.getDiscountAmount().doubleValue());
        assertEquals(1.49, agreement5.getFinalCharge().doubleValue());
        
    }

    @Test
    void checkout_whenIndependenceDayFallsOnWeekend_observesHolidayCorrectly() {
        // Independence Day on Saturday, observed on Friday
        LocalDate checkoutDate1 = LocalDate.of(2020, 7, 2); // July 4, 2020 is Saturday
        var agreement1 = rentalService.checkout("LADW", 3, 0, checkoutDate1);
        assertEquals(2, agreement1.getChargeDays()); // Charges should exclude July 3 (Friday)

        // Independence Day on Sunday, observed on Monday
        LocalDate checkoutDate2 = LocalDate.of(2021, 7, 2); // July 4, 2021 is Sunday
        var agreement2 = rentalService.checkout("LADW", 3, 0, checkoutDate2);
        assertEquals(2, agreement2.getChargeDays()); // Charges should exclude July 5 (Monday)
    }

    @Test
    void checkout_whenIndependenceDayFallsOnWeekday_observesHolidayCorrectly() {
        // Independence Day on Wednesday
        LocalDate checkoutDate = LocalDate.of(2018, 7, 2); // July 4, 2018 is Wednesday
        var agreement = rentalService.checkout("LADW", 3, 0, checkoutDate);
        assertEquals(2, agreement.getChargeDays()); // Charges should exclude July 4 (Wednesday)
    }
}
