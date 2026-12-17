package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingDetailsPage {
    private final Page page;

    public BookingDetailsPage(Page page) {
        this.page = page;
    }

    public void waitForBookingDetails() {
        page.waitForURL("**/bookings/*");
        assertThat(page.getByText("Event Details",
                new Page.GetByTextOptions().setExact(true))).isVisible();
    }

    public void cancelBooking() {
        page.onDialog(dialog -> dialog.accept());
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Cancel Booking")).click();
    }
}
