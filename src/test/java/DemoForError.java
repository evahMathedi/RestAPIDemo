import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DemoForError {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String response = given().header("Content-Type", "application/json")
                .queryParam("key", "qaclick123")
                .queryParam("place_id", "c663662dc3d54dc5c57aaa0d04a08388").log().all()
                .when()
                .post("/maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .extract().response().asString();

        System.out.println(response);
        System.out.println("Git Demo 1");
        System.out.println("Git Demo 2");
        System.out.println("Git Demo 3");
        System.out.println("Git Demo 4");

    }
}
