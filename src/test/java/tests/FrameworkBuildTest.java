package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBase {

    @Test(description = "Create Event -Book that Event")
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

        //Booking Page
        page.getByPlaceholder("Your full name").fill("Demo Name");
        page.getByPlaceholder("you@email.com").fill("DemoName123@gmail.com");
        page.getByPlaceholder("+91 98765 43210").fill("9876543210");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingRefId = page.locator(".booking-ref").innerText();
        page.getByText("View My Bookings").click();

        //booking page validation
        Locator bookedCard = page.getByTestId("booking-card");
        Locator bookedRefId = bookedCard.filter(new Locator.FilterOptions().setHasText(bookingRefId));
        assertThat(bookedRefId).isVisible();
    }
}
