package miscellaneous_topics;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.io.File;

public class UplaodImageTest {
	@Test
	public void uploadImagetest() {
		given()
		.multiPart(new File("C:\\Users\\User\\eclipse-workspace\\Trxn_DataSimulation\\src\\test\\resources\\bird.jpg"))
		.when().post("http://postman-echo.com/post")
		.then().log().all();
		
	}
}
