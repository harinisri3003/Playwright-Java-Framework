package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkBuildDataDrivenTest extends TestBase {

    @DataProvider(name = "eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return DataProviderUtil.getJsonDataToMap("/src/test/resources/eventBookingData.json");
    }

    @Test(
            groups = {"framework"},
            description = "Create Event - Book that Event",
            dataProvider = "eventBookingData"
    )
    public void DemoTest(HashMap<String,String> data) {
        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();
        AdminEventPage adminEventPage = new AdminEventPage(page);
        adminEventPage.goTo();
        adminEventPage.createEvent(
                data.get("titlePrefix"),
                data.get("description"),
                data.get("city"),
                data.get("Venue"),
                data.get("dateTime"),
                data.get("price"),
                data.get("totalSeats")
        );

        EventPage eventPage = new EventPage(page);
        eventPage.goTo();
        eventPage.findEventCard(data.get("titlePrefix"));
        int seatsNumBeforeBooking = eventPage.getSeatsCount(data.get("titlePrefix"));
        BookingFormPage bookingFormPage = eventPage.proceedToBookingEvent(data.get("titlePrefix"));
        bookingFormPage.fillAndConfirmBooking(
                data.get("fullName"),
                data.get("email"),
                data.get("phone"));
        bookingFormPage.validateBooking();
    }
}
