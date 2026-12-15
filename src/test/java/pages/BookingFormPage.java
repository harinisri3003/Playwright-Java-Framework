package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {
    Page page;
    private static final String Full_Name = "Your full name";
    private static final String Email_ID = "you@email.com";
    private static final String Phone_No = "+91 98765 43210";

    public BookingFormPage(Page page){
        this.page = page;
    }

    public void fillAndConfirmBooking(String fullName, String yourEmail, String phoneNumber){
        page.getByPlaceholder(Full_Name).fill(fullName);
        page.getByPlaceholder(Email_ID).fill(yourEmail);
        page.getByPlaceholder(Phone_No).fill(phoneNumber);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
    }

    public void validateBooking(){
        String bookingRefId = page.locator(".booking-ref").innerText();
        page.getByText("View My Bookings").click();
        Locator bookedCard = page.getByTestId("booking-card");
        Locator bookedRefId = bookedCard.filter(new Locator.FilterOptions().setHasText(bookingRefId));
        assertThat(bookedRefId).isVisible();
    }
}
