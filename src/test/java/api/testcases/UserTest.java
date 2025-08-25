package api.testcases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payloads.user;
import io.restassured.response.Response;

public class UserTest {
	
	Faker faker;
	user userPayload;
	public static Logger logger;

	@BeforeClass
	public void generateTestData() {
		faker = new Faker();
		userPayload = new user();
		userPayload.setId(faker.number().digits(6));
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());

		
		logger =LogManager.getLogger("RestAssuredAutomationFramework");
	}

	@Test(priority=1)
	public void createUserTest() throws InterruptedException {
		Response response = UserEndPoints.CreateUser(userPayload);
		// log response
		response.then().log().all();

		// Response validation

		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
	//	Thread.sleep(5000);
		
		logger.info("Create user Successfully");

	}

	@Test(priority=2)
	public void getUserData() {
		Response response = UserEndPoints.GetUser(this.userPayload.getUsername());
		
		 System.out.println("Get User Data");

		// log response
		response.then().log().all();

		// Response validation

		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
		logger.info("Get user Successfully");


	}
     @Test(priority=3)
	public void updateUserTest() {
		userPayload.setFirstName(faker.name().firstName());
		Response response = UserEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);
		// log response
		response.then().log().all();

		// Response validation

		AssertJUnit.assertEquals(response.getStatusCode(), 200);

		// To check first name update or not
		System.out.println("After Update User Data");
		Response responseUpdateTest = UserEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);
		responseUpdateTest.then().log().all();
		
		logger.info("Update user Successfully");

	}
	 @Test(priority=4)
	public void deleteUserTest() {
		
		Response response = UserEndPoints.DeleteUser(this.userPayload.getUsername());
		 System.out.println("Delete User Data");
		// log response
		response.then().log().all();

		// Response validation

		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
		logger.info("delete user Successfully");


	}

}
