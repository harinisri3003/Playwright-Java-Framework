package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventPage {
    Page page;
    public EventPage(Page page){
        this.page = page;
    }

    public void goTo(){
        page.locator("#nav-events").click();
    }

    public Locator waitForEventsToLoad(){
        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();
        return eventCards;
    }

    public Locator findEventCard(String titleCard){
        Locator eventCards = waitForEventsToLoad();
        Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(targetCard).isVisible();
        return targetCard;
    }

    public int getSeatsCount(String titleCard){
        Locator targetCard = findEventCard(titleCard);
        String seatText = targetCard.getByText("seats").innerText();
        return Integer.parseInt(seatText.split("")[0]);
    }

    public BookingFormPage proceedToBookingEvent(String titleCard){
        Locator targetCard = findEventCard(titleCard);
        targetCard.getByTestId("book-now-btn").click();
        return new BookingFormPage(page);
    }
}
