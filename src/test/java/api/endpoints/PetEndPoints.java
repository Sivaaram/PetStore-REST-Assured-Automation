package api.endpoints;
import static io.restassured.RestAssured.*;

import java.io.File;

import api.payload.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class PetEndPoints {
	
	public static Response createPet(Pet petpayload)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(petpayload)
		.when()
			.post(Routes.post_pet_url);
		return response;
	}
	
	public static Response getPetByID(int petId)
	{
		Response response = given()
			.pathParam("petId", petId)
		.when()
			.get(Routes.get_petById_url);
		return response;
		
	}
	
	public static Response updatePet(Pet petpayload)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(petpayload)
		.when()
			.put(Routes.put_pet_url);
		return response;
	}
	
	public static Response getPetByStatus(String status)
	{
		Response response = given()
			.queryParam("status",status)
		.when()
			.get(Routes.get_petByStatus_url);
		return response;
	}
	
	public static Response deletePet(int petId)
	{
		Response response = given()
			.pathParam("petId", petId)
		.when()
			.delete(Routes.delete_pet_url);
		return response;
	}
	
	public static Response postPetImageByID(int id, String filePath)
	{
		File file = new File(filePath);
		Response response = given()
			.contentType(ContentType.MULTIPART)
			.accept(ContentType.JSON)
			.multiPart("file", file)
			.pathParam("petId",id)
			.body(filePath)
		.when()
			.post(Routes.post_petImageById_url);
		return response;
		
	}

}
