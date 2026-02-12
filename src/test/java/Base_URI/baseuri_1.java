package Base_URI;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class baseuri_1 {
	@BeforeClass
	public void setup() {
		RestAssured.baseURI="https://reqres.in";
	}
	@DataProvider(name="UserIDs")
	public Object[][]getUserIDs(){
		return new Object[][] {
			{1},{2},{3}
		};
	}
	@Test(dataProvider="UserIDs")
	
	public void validateUserAPI(int UserID) {
		
		Response response=RestAssured
				.given()
				.when()
				.get("/api/users/"+ UserID)
				.then()
				.extract()
				.response();
		Assert.assertEquals(response.getStatusCode(),200,"Status code validation failed");
		int responseUserID=response.jsonPath().getInt("data.ID");
		Assert.assertEquals(responseUserID, UserID,"User ID mismatch");
		Assert.assertNotNull(response.jsonPath().getString("data.name"),"name is missing");
		System.out.println("Test passed for User ID:"+ UserID);
		}
		
	
		
	}
	
	


