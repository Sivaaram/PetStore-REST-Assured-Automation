package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndPoints;
import api.endpoints.StoreEndPoints;
import api.payload.Category;
import api.payload.Pet;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.*;
public class PetTests {
	
	Faker faker;
	Pet petpayload;
	public Logger log;
	@BeforeClass
	public void setupData()
	{
		faker = new Faker();
		petpayload = new Pet();
		petpayload.setId(faker.number().numberBetween(0,999));
		petpayload.setName(faker.dog().name());
		petpayload.setStatus(faker.options().option("available","sold","pending"));
		log = LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority=1)
	public void verifyCreatepet()
	{
		log.info("----------------------- Creating Pet -----------------------");
		Response response = PetEndPoints.createPet(petpayload);
		response.then()
		.body("id", equalTo(petpayload.getId()))
		.body("name", equalTo(petpayload.getName()))
		.body("status",equalTo(petpayload.getStatus()))
		.log().all();
		log.info("----------------------- Pet is Created -----------------------");
		
	}
	@Test(priority=2)
	public void verifyGetpetByID()
	{
		log.info("----------------------- Reading Pet Info -----------------------");
		Response response = PetEndPoints.getPetByID(this.petpayload.getId());
		response.then()
		.body("id", equalTo(petpayload.getId()))
		.body("name", equalTo(petpayload.getName()))
		.body("status",equalTo(petpayload.getStatus()))
		.log().all();
		log.info("----------------------- Pet Info is Displayed -----------------------");
	}
	@Test(priority=3)
	public void verifyUpdatePet()
	{
		log.info("----------------------- Updating Pet Details -----------------------");
		Category category = new Category();
		category.setId(faker.number().numberBetween(0, 999));
		category.setName(faker.options().option("Dog","Cat"));
		petpayload.setCategory(category);
		Response response = PetEndPoints.updatePet(this.petpayload);
		response.then()
		.statusCode(200)
		.body("id", equalTo(petpayload.getId()))
		.body("category.id", equalTo(category.getId()))
		.body("category.name", equalTo(category.getName()))
		.body("name", equalTo(petpayload.getName()))
		.body("status",equalTo(petpayload.getStatus()))
		.log().all();
		log.info("----------------------- Pet Details are Updated -----------------------");
	}
	
	@Test(priority=4)
	public void verifyGetByStatus()
	{
		log.info("----------------------- Reading Pet Info By Status -----------------------");
		Response response = PetEndPoints.getPetByStatus(this.petpayload.getStatus());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		log.info("----------------------- Pet Details are Displayed -----------------------");
	}
	
	@Test(priority=5)
	public void verifyDeletePetByID()
	{
		log.info("----------------------- Deleting Pet Details By ID -----------------------");
		Response response = PetEndPoints.deletePet(this.petpayload.getId());
		response.then()
		.statusCode(200)
		.body("message", equalTo(String.valueOf(petpayload.getId())))
		.log().all();
		log.info("----------------------- Pet Details are Deleted -----------------------");
	}
	@Test(priority=6)
	public void verifyPetAfterDeletion()
	{
		log.info("----------------------- Reading Pet Details After Updation -----------------------");
		Response responseAfterDeleted = PetEndPoints.getPetByID(this.petpayload.getId());
		responseAfterDeleted.then()
		.statusCode(404)
		.body("message", equalTo("Pet not found"))
		.log().all();
		log.info("----------------------- Pet Details are Displayed After Updation -----------------------");
	}
	
	@Test(priority=7)
	public void verifyGetPetWithNonexistentID() {
		log.info("----------------------- Reading Non Exist Pet Details -----------------------");
	    int nonexistentId = faker.number().numberBetween(10000,99999);
	    Response response = PetEndPoints.getPetByID(nonexistentId);
	    response.then()
			    .statusCode(404)
				.body("message", equalTo("Pet not found"))
	            .log().all();
	    log.info("----------------------- Pet Not Found -----------------------");
	}
	@Test(priority=8)
	public void verifyDeletePetWithNonexistentID() {
		log.info("----------------------- Deleting Non Exist Pet -----------------------");
	    int nonexistentId = faker.number().numberBetween(10000,99999);
	    Response response = PetEndPoints.deletePet(nonexistentId);
	    response.then()
			    .statusCode(404)
	            .log().all();
	    log.info("----------------------- Pet Not Found -----------------------");
	}
	
}
