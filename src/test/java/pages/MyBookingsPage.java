package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MyBookingsPage {
    private final Page page;

    public MyBookingsPage(Page page) {
        this.page = page;
    }

    public void waitForBookingsPage() {
        assertThat(page).hasURL(Pattern.compile(".*/bookings/?$"));
        assertThat(page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("My Bookings"))).isVisible();
    }

    public BookingDetailsPage viewFirstAvailableBooking() {
        Locator firstBooking = page.getByTestId("booking-card").first();
        assertThat(firstBooking).isVisible();
        firstBooking.getByRole(AriaRole.LINK,
                new Locator.GetByRoleOptions().setName("View Details")).click();
        return new BookingDetailsPage(page);
    }

    public void cancelFirstAvailableBooking() {
        Locator firstBooking = page.getByTestId("booking-card").first();
        assertThat(firstBooking).isVisible();
        firstBooking.getByTestId("cancel-booking-btn").click();
    }
}
