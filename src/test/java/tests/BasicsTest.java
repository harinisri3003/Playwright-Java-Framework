package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicsTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
    }

    @Test(description = "Create Event -Book that Event")
    public void DemoTest(){
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByPlaceholder("you@email.com").fill("harieditz143@gmail.com");
        page.getByLabel("Password").fill("HariEditz@123");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.getByLabel("Title").fill("Demo Conference");
        page.getByPlaceholder("Describe the event…").fill("Just an Demo Event");
        //dropdown
        page.getByLabel("Category").selectOption("Sports");
        page.getByLabel("City").fill("Test City");
        page.getByLabel("Venue").fill("Test Venue");
        //date picker
        page.getByLabel("Event Date & Time").fill("2026-12-15T21:36");
        page.getByLabel("Price ($)").fill("1000");
        page.getByLabel("Total Seats").fill("30");
        page.locator("#add-event-btn").click();

        //Event created assertion
        assertThat(page.getByText("Event Created!")).isVisible();

        //select the even and filter it based on the name
        page.locator("#nav-events").click();
        Locator eventCards = page.getByTestId("event-card");
        Locator targetCard =  eventCards.filter(new Locator.FilterOptions().setHasText("Demo Conference"));
        assertThat(targetCard).isVisible();

        //get seats from the card
        String seatText = targetCard.getByText("seats").innerText();
        targetCard.getByTestId("book-now-btn").click();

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
