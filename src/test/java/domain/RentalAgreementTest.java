package domain;

import com.marcuslogan.toolrental.catalog.ToolCatalog;
import com.marcuslogan.toolrental.domain.RentalAgreement;
import com.marcuslogan.toolrental.service.HolidayService;
import com.marcuslogan.toolrental.service.ToolRentalService;
import com.marcuslogan.toolrental.service.ToolRentalServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RentalAgreementTest {
    private ToolRentalService rentalService;

    @BeforeEach
    void setUp() {
        ToolCatalog catalog = new ToolCatalog();
        HolidayService holidayService = new HolidayService();
        rentalService = new ToolRentalServiceImpl(catalog, holidayService);
    }

    @Test
    void printAgreement_outputsExpectedLinesAndFormatting() {
        LocalDate checkoutDate = LocalDate.of(2020, 7, 2);
        RentalAgreement agreement = rentalService.checkout("LADW", 3, 10, checkoutDate);

        // capture stdout
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));
        try {
            agreement.printAgreement();
        } finally {
            System.setOut(originalOut);
        }

        String printed = out.toString();

        // verify key lines and formatting
        assertTrue(printed.contains("Tool code: LADW"), "should print tool code");
        assertTrue(printed.contains("Tool type: Ladder"), "should print tool type with capitalized name");
        assertTrue(printed.contains("Tool brand: Werner"), "should print brand");
        assertTrue(printed.contains("Rental days: 3"), "should print rental days");
        assertTrue(printed.contains("Checkout date: 07/02/2020"), "should print checkout date in MM/dd/yyyy");
        assertTrue(printed.contains("Due date: 07/05/2020"), "should print due date in MM/dd/yyyy");

        // currency checks - expect US locale formatting
        Locale.setDefault(Locale.US);
        assertTrue(printed.contains("Daily rental charge: $1.99"), "should format daily rental charge as $1.99");
        assertTrue(printed.contains("Pre-discount charge: $3.98"), "should format pre-discount charge as $3.98");
        assertTrue(printed.contains("Discount percent: 10%"), "should print discount percent with %");
        assertTrue(printed.contains("Discount amount: $0.40"), "should format discount amount as $0.40");
        assertTrue(printed.contains("Final charge: $3.58"), "should format final charge as $3.58");
    }
}

