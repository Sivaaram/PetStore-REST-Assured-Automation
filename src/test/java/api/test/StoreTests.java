package api.test;

import java.time.Instant;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTests {

	Faker faker;
	Store storepayload;
	Logger log;
	@BeforeClass 				
	public void setUpData()
	{
		faker = new Faker();
		storepayload = new Store();
		storepayload.setId(faker.number().numberBetween(0, 10));
		storepayload.setPetId(faker.number().numberBetween(0, 999));
		storepayload.setQuantity(faker.number().numberBetween(0, 30));
		storepayload.setShipDate(Instant.now().toString());
		storepayload.setComplete(faker.bool().bool());
		log = LogManager.getLogger(this.getClass());
	}
	@Test(priority=1)
	public void verifyPostStore()
	{
		log.info("----------------------- Creating Store -----------------------");
		Response response = StoreEndPoints.postOrder(storepayload);
		response.then()
		.statusCode(200)
		.body("id",equalTo(storepayload.getId()))
		.body("petId",equalTo(storepayload.getPetId()))
		.body("quantity",equalTo(storepayload.getQuantity()))
		.body("status",equalTo(storepayload.getStatus()))
		.body("complete",equalTo(storepayload.isComplete()))
		.log().all();
		log.info("----------------------- Store Details are Created -----------------------");
		
	}
	@Test(priority=2)
	public void verifyGetStoreByID()
	{
		log.info("----------------------- Reading Store Info By ID -----------------------");
		Response response = StoreEndPoints.getOrderByID(this.storepayload.getId());
		response.then()
		.statusCode(200)
		.body("id",equalTo(storepayload.getId()))
		.body("petId",equalTo(storepayload.getPetId()))
		.body("quantity",equalTo(storepayload.getQuantity()))
		.body("status",equalTo(storepayload.getStatus()))
		.body("complete",equalTo(storepayload.isComplete()))
		.log().all();
		log.info("----------------------- Store Info is Displayed -----------------------");
	}
	@Test(priority=3)
	public void verifyDeleteStoreByID()
	{
		log.info("----------------------- Delete Store By ID -----------------------");
		Response response = StoreEndPoints.deleteOrderByID(this.storepayload.getId());
		response.then()
		.statusCode(200)
		.body("code", equalTo(200))
		.body("type", equalTo("unknown"))
		.body("message", equalTo(String.valueOf(storepayload.getId())))
		.log().all();
		log.info("----------------------- Store Details are Deleted -----------------------");
	}
	@Test(priority=4)
	public void verifyStoreAfterDeletion()
	{
		log.info("----------------------- Reading Store After Deletion -----------------------");
		Response responseAfterDelete = StoreEndPoints.getOrderByID(this.storepayload.getId());
		responseAfterDelete.then()
		        .statusCode(404)
		        .body("message",equalTo("Order not found"))
		        .log().all();
		log.info("-----------------------  -----------------------");
		
	}
	
	@Test(priority=5)
	public void verifyGetStoreInventory()
	{
		log.info("----------------------- Reading Store Inventory -----------------------");
		Response response = StoreEndPoints.getInventory();
		response.then()
		.statusCode(200)
		.log().all();
		log.info("----------------------- Store Inventory Info is Displayed -----------------------");
	}
	
	
	@Test(priority=6)
	public void verifyGetStoreWithNonexistentID() {
		log.info("----------------------- Reading Non Exist Order -----------------------");
	    int nonexistentId = faker.number().numberBetween(10000, 99999);
	    Response response = StoreEndPoints.getOrderByID(nonexistentId);
	    response.then()
			    .statusCode(404)
		        .body("message",equalTo("Order not found"))
	            .log().all();
	    log.info("----------------------- Order not found -----------------------");
	}
	@Test(priority=7)
	public void verifyDeleteStoreWithNonexistentID() {
		log.info("----------------------- Deleting Non Exist Order -----------------------");
	    int nonexistentId = faker.number().numberBetween(10000, 99999);
	    Response response = StoreEndPoints.deleteOrderByID(nonexistentId);
	    response.then()
	            .statusCode(404)
		        .body("message",equalTo("Order Not Found"))
		        .log().all();
	    log.info("----------------------- Order not found -----------------------");
	}
	

}
