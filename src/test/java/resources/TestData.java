package resources;

import pojo.AddPlace;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestData {
    public AddPlace addPlacePayload(String name, String language, String address){

        AddPlace place = new AddPlace();
        place.setAccuracy(50);
        place.setAddress(address);
        place.setPhone_number("(+27) 609091537");
        place.setLanguage(language);
        place.setName(name);
        place.setWebsite("http://google.com");
        List<String> myTypes = new ArrayList<>();
        myTypes.add("Shoe Park");
        myTypes.add("Shop");
        place.setTypes(myTypes);
        Location myLocation = new Location();
        myLocation.setLat(-38.383494);
        myLocation.setLng(33.427362);
        place.setLocation(myLocation);
        return place;

    }

    public String deletePlacePayload(String placeId){
        return "{\r\n    \"place_id\":\"" + placeId + "\"\r\n}";
    }
}
