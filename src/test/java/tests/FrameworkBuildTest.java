package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBase {

    @Test(groups = {"framework"}, description = "Create Event -Book that Event")
    public void DemoTest() {

        String  eventTitle = "Playwright test event";

        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();
        AdminEventPage adminEventPage = new AdminEventPage(page);
        adminEventPage.goTo();
        adminEventPage.createEvent(eventTitle,
                "Playwright test event",
                "Test City",
                "Test Venue",
                "2027-12-15T21:36",
                "1000",
                "50");

        EventPage eventPage = new EventPage(page);
        eventPage.goTo();
        eventPage.findEventCard(eventTitle);
        int seatsNumBeforeBooking = eventPage.getSeatsCount(eventTitle);
        BookingFormPage bookingFormPage = eventPage.proceedToBookingEvent(eventTitle);
        bookingFormPage.fillAndConfirmBooking("Test Name",
                "test.id@gmail.com",
                "9876543210");
        bookingFormPage.validateBooking();
    }
}
