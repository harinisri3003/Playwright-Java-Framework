package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {

    Playwright playwright;
    Browser browser;
    Page page;
    String base_url;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws IOException {

        Properties prop = new Properties();

        FileInputStream fis = new FileInputStream(
                "src/test/resources/config.properties"
        );

        prop.load(fis);
        fis.close();

        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser"): prop.getProperty("browser");
        String envName = System.getProperty("env")!=null ? System.getProperty("env"): prop.getProperty("env");

        // Step 1: Initialize Playwright FIRST
        playwright = Playwright.create();

        // Step 2: Launch the required browser
        if ("firefox".equalsIgnoreCase(browserName)) {
            browser = playwright.firefox().launch();
        }
        else if ("safari".equalsIgnoreCase(browserName)) {
            browser = playwright.webkit().launch();
        }
        else {
            //browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.chromium().launch();
        }

        // Step 3: Create page
        page = browser.newPage();

        // Step 4: Read URL
        base_url = prop.getProperty(envName+".base_url");
    }

    @AfterMethod
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }
    }
}