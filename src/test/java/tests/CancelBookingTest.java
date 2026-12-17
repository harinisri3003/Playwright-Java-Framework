package tests;

import org.testng.annotations.Test;
import pages.BookingDetailsPage;
import pages.DashboardPage;
import pages.LoginPage;
import pages.MyBookingsPage;

public class CancelBookingTest extends TestBase {

    @Test(groups = {"framework"}, description = "View and cancel the first available booking")
    public void cancelFirstAvailableBooking() {
        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        MyBookingsPage myBookingsPage = dashboardPage.goToMyBookings();
        myBookingsPage.waitForBookingsPage();

        BookingDetailsPage bookingDetailsPage = myBookingsPage.viewFirstAvailableBooking();
        bookingDetailsPage.waitForBookingDetails();
        bookingDetailsPage.cancelBooking();
    }
}
