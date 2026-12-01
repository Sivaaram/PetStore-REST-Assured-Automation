package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.*;

public class UserTests {
	Faker faker;
	User userPayload;
	public Logger log;

	@BeforeClass 				// this will execute before every test method 
	public void setUp()
	{
		faker = new Faker();
		userPayload = new User();
		userPayload.setId(faker.number().numberBetween(0,999));
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(7, 14));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		log = LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority=1)
	public void verifyCreateUser()
	{
		log.info("----------------------- Creating User -----------------------");
		Response response = UserEndPoints.createUser(userPayload);
		response.then()
        .statusCode(200)
        .body("code", equalTo(200))
        .body("message", equalTo(String.valueOf(userPayload.getId())))
		.log().all();
		log.info("----------------------- User is Created -----------------------");
		
	}
	
	@Test(priority=2)
	public void verifyGetUser()
	{
		log.info("----------------------- Reading User Info -----------------------");
		Response response = UserEndPoints.readUser(this.userPayload.getUsername());
		response.then()
		.body("id",equalTo(userPayload.getId()))
		.body("username",equalTo(userPayload.getUsername()))
		.body("firstName",equalTo(userPayload.getFirstName()))
		.body("lastName",equalTo(userPayload.getLastName()))
		.body("email",equalTo(userPayload.getEmail()))
		.body("password",equalTo(userPayload.getPassword()))
		.body("phone",equalTo(userPayload.getPhone()))
		.body("userStatus",equalTo(userPayload.getUserStatus()))
		.statusCode(200) 
		.log().all();
		log.info("----------------------- User Info is Displayed  -----------------------");
	}
	
	@Test(priority=3)
	public void verifyUpdateUser()
	{
		log.info("----------------------- Updating User Details -----------------------");
		// update data using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndPoints.updateUser(userPayload,this.userPayload.getUsername());
		response.then()
		.statusCode(200)
	    .body("code", equalTo(200))
	    .body("message", notNullValue())
	    .log().all();
		log.info("----------------------- User Details are Updated -----------------------");
	}
	@Test(priority=4)
	public void verifyGetUserAfterUpdation()
	{
		log.info("----------------------- Reading User Info After Updation -----------------------");
		Response responseAfterUpdate = UserEndPoints.readUser(this.userPayload.getUsername());
		responseAfterUpdate.then()
		.body("id",equalTo(this.userPayload.getId()))
		.body("username",equalTo(this.userPayload.getUsername()))
		.body("firstName",equalTo(this.userPayload.getFirstName()))
		.body("lastName",equalTo(this.userPayload.getLastName()))
		.body("email",equalTo(this.userPayload.getEmail()))
		.body("password",equalTo(this.userPayload.getPassword()))
		.body("phone",equalTo(this.userPayload.getPhone()))
		.body("userStatus",equalTo(this.userPayload.getUserStatus()))
		.statusCode(200) 
		.log().all();
		log.info("----------------------- User Info is Displayed After Updation -----------------------");
	}
	@Test(priority=5)
	public void verifyLoginUser()
	{
		log.info("----------------------- Login User -----------------------");
		Response response = UserEndPoints.loginUser(this.userPayload.getUsername(),this.userPayload.getPassword());			response.then()
		.statusCode(200)
	    .body("code", equalTo(200))
	    .body("message", notNullValue())
	    .log().all();
		log.info("----------------------- User Logged Succesfully -----------------------");
			
	}
	
	@Test(priority=6)
	public void verifyLogoutUser()
	{
		log.info("----------------------- Logout User -----------------------");
		Response response = UserEndPoints.logoutUser();
		response.then()
		.statusCode(200)
	    .body("code", equalTo(200))
	    .body("type", equalTo("unknown"))
	    .body("message", equalTo("ok"))
	    .log().all();
		log.info("----------------------- User Logged out Succesfully -----------------------");
	}
	@Test(priority=7)
	public void verifyDeleteUserByName()
	{
		log.info("----------------------- Deleting User Info -----------------------");
		Response response = UserEndPoints.deleteUser(this.userPayload.getUsername());
		response.then()
		.statusCode(200)
	    .body("code", equalTo(200))
	    .body("type", equalTo("unknown"))
	    .body("message", equalTo(userPayload.getUsername()))
	    .log().all();
		log.info("----------------------- User Info is Deleted -----------------------");
	}

	@Test(priority=8)
	public void verifyUserAfterDeletion()
	{
		log.info("----------------------- Reading User Info After Deletion -----------------------");
		Response responseAfterDelete = UserEndPoints.readUser(this.userPayload.getUsername());
		responseAfterDelete.then()
		.statusCode(404)
	    .body("code", equalTo(1))
	    .body("type", equalTo("error"))
	    .body("message", equalTo("User not found"))
	    .log().all();
		log.info("----------------------- User Info is Displayed After Deletion -----------------------");
	}
	
	@Test(priority=9)
	public void verifyGetUserWithNonexistentUsername() {
		log.info("----------------------- Reading Non Exist User Details -----------------------");
	    String nonexistentname = faker.name().username();
	    Response response = UserEndPoints.readUser(nonexistentname);
	    response.then()
	            .statusCode(404)
	    		.body("message", equalTo("User not found"))
	            .log().all();
	    log.info("----------------------- User not found -----------------------");
	}
	
	@Test(priority=10)
	public void verifyDeleteUserWithNonexistentUsername() {
		log.info("----------------------- Deleting Non Exist User -----------------------");
	    String nonexistentname = faker.name().username();
	    Response response = UserEndPoints.deleteUser(nonexistentname);

	    response.then()
	            .log().all()
	            .statusCode(404);
	    log.info("----------------------- User not found -----------------------");
	}
	
	

}
