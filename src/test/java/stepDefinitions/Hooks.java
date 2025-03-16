package stepDefinitions;

import io.cucumber.java.Before;
import java.io.IOException;

public class Hooks {

    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        StepDefinition stepDefinition = new StepDefinition();
        if(StepDefinition.placeId == null){
            stepDefinition.add_place_payload_with("Evah", "Setswama", "Yeoville");
            stepDefinition.user_calls_with_http_request("AddPlaceAPI", "POST");
            stepDefinition.verify_place_id_created_maps_to_using("Evah", "GetPlaceAPI");

        }


    }

    @Before("@AddPlace")
    public void beforeAddingPLace(){
        System.out.println("I am adding a new place");
    }
}
