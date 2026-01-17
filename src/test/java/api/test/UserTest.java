package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {
	 Faker faker;
	    User userPayload;
	    public Logger logger;
	 @BeforeClass
	    public void setupData() {

	        faker = new Faker();
	        userPayload = new User();

	        userPayload.setId(faker.idNumber().hashCode());
	        userPayload.setUsername(faker.name().username());
	        userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().safeEmailAddress());
	        userPayload.setPassword(faker.internet().password(5, 10));
	        userPayload.setPhone(faker.phoneNumber().cellPhone());
	       // logs
	        logger=LogManager.getLogger(this.getClass());
	    }
	 @Test(priority = 1)
	 public void testPostUser() {
logger.info("*************************USER CREAtion START**************");
	     Response response = UserEndPoints.createUser(userPayload);
	     response.then().log().all();

	     Assert.assertEquals(response.getStatusCode(), 200);
	     logger.info("*************************USER CREAtion Completed**************");
	 }
	 @Test(priority = 2)
	 public void testGetUserByName() {
		 logger.info("*************************USER retrival Started**************");
	     Response response = UserEndPoints.readUser(this.userPayload.getUsername());
	     response.then().log().all();

	     Assert.assertEquals(response.getStatusCode(), 200);
	     logger.info("*************************USER retrival completed**************");
	 }
	 @Test(priority = 3)
	 public void testUpdateUserByName() {
		 logger.info("*************************USER Updation Started**************");
	     // Update data using payload
	     userPayload.setFirstName(faker.name().firstName());
	     userPayload.setLastName(faker.name().lastName());
	     userPayload.setEmail(faker.internet().safeEmailAddress());

	     Response response = UserEndPoints.updateUser(
	             this.userPayload.getUsername(), userPayload);
	     response.then().log().body();

	     Assert.assertEquals(response.getStatusCode(), 200);
	     logger.info("*************************USER Updation Completed**************");

	     // Checking data after update
	     Response responseAfterUpdate = UserEndPoints.readUser(
	             this.userPayload.getUsername());
	     Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	 }
	 @Test(priority = 4)
	 public void testDeleteUserByName() {
		 logger.info("*************************USER deleteion Started**************");
	     Response response = UserEndPoints.deleteUser(
	             this.userPayload.getUsername());

	     Assert.assertEquals(response.getStatusCode(), 200);
	     logger.info("*************************USER deletion Completed**************");
	 }

}
