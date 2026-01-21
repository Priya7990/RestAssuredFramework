package Resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import java.io.*;
import java.util.Properties;
public class ReusableMethods {
    RequestSpecification requestSpecification;
    ResponseSpecification responseSpecification;
    public RequestSpecification getRequestSpecification() throws IOException {
        PrintStream logger = new PrintStream(new FileOutputStream("outputfile.txt"));
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getValueFromPropertyFile("BaseURL"))
                .addQueryParam("key","qaclick123")
                .addFilter(RequestLoggingFilter.logRequestTo(logger))
                .addFilter(ResponseLoggingFilter.logResponseTo(logger))
                .setContentType(ContentType.JSON).build();
        return requestSpecification;
    }
    public ResponseSpecification getResponseSpecification(){
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();
        return responseSpecification;
    }
    public String getValueOfKeyInResponse(Response res, String key){
        JsonPath js = new JsonPath(res.asString());
        return  js.get(key).toString();
    }
    public static String getValueFromPropertyFile(String key) throws IOException {
        Properties properties = new Properties();
        FileInputStream fisObj = new FileInputStream
        		(System.getProperty("user.dir") + "/src/test/java/Resources/config.properties"
    );
        properties.load(fisObj);
        String value =properties.getProperty(key);
        return value;
    }
}