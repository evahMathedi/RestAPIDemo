package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class Utils {

    public static RequestSpecification req; //make it static, it is shared amongst all tests
    public RequestSpecification requestSpecification() throws IOException {
        // we use file output stream because we are writing to a file
        if (req == null) { // if req is null, then the logging file has not been created
            PrintStream log = new PrintStream(Files.newOutputStream(Paths.get("logging.txt")));
            req = new RequestSpecBuilder()
                    .setBaseUri(getGlobalValue().getProperty("baseUrl"))
                    .addQueryParam("key", "qaclick123")
                    .addFilter(RequestLoggingFilter.logRequestTo(log))
                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
                    .setContentType(ContentType.JSON).build();


            return req;
        }
        return req;

    }

    public static Properties getGlobalValue() throws IOException {


            Properties prop = new Properties();
            // file input streams to read from file
            try(FileInputStream fis = new FileInputStream("C:\\Users\\mathe\\IdeaProjects\\RestAPITesting\\CucumberRestAssured\\src\\test\\java\\resources\\global.properties")){
                prop.load(fis);
                return prop;

            }

    }

    public String getJsonPath(Response response, String key){

        String resp = response.asString();
        JsonPath js = new JsonPath(resp);
        return js.get(key).toString();

    }

    public static String getHello(){
        return "Hello World!";

    }
}
