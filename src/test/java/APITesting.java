import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

public class APITesting {

    @Test
    public void e2eAPITesting(){

        //Login
        HashMap<Object, Object> loginPayLoad = new HashMap<>();
        loginPayLoad.put("email", "harieditz143@gmail.com");
        loginPayLoad.put("password","HariEditz@123");

        Playwright playwright = Playwright.create();
        APIRequestContext apiRequest = playwright.request().newContext();
        APIResponse loginResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayLoad));

        //for status assertion
        Assert.assertTrue(loginResponse.ok());

        //To get the text from the json which give as a resonse when you post
        //Json path is loading the entire text and we extract only the token here
        String token = JsonPath.read(loginResponse.text(),"$.token");

        //Create Event
        HashMap<Object, Object> createEventPayload = new HashMap<>();
        createEventPayload.put("title", "API Testing Demo");
        createEventPayload.put("description", "API");
        createEventPayload.put("category", "Conference");
        createEventPayload.put("venue", "Gandhipuram");
        createEventPayload.put("city", "Coimbatore");
        createEventPayload.put("eventDate", "2026-12-12T08:05:00.000Z");
        createEventPayload.put("price", 100);
        createEventPayload.put("totalSeats", 50);

        APIResponse evenResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization","Bearer "+token).setData(createEventPayload));

        Assert.assertTrue(evenResponse.ok(), "Create event should be succeed");

        //Extracting the id from the response
        String eventId = JsonPath.read(evenResponse.text(), "$.data.id").toString();
    }
}
