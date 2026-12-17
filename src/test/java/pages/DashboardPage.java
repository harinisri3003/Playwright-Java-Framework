package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class DashboardPage {
    Page page;

    public DashboardPage(Page page){
        this.page = page;
    }

    public void waitForEventsToLoad(){
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
    }

    public MyBookingsPage goToMyBookings(){
        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("My Bookings").setExact(true)).first().click();
        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        myBookingsPage.waitForBookingsPage();
        return myBookingsPage;
    }
}
