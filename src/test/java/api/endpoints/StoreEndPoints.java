package api.endpoints;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.payload.Store;
public class StoreEndPoints {

	// for place order 
	public static Response postOrder(Store storepayload)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(storepayload)
		.when()
			.post(Routes.post_store_url);
		return response;
	}
	public static Response getOrderByID(int id)
	{
		Response response = given()
			.pathParam("orderId", id)
		.when()
			.get(Routes.get_store_url_byId);
		return response;
	}
	public static Response deleteOrderByID(int id)
	{
		Response response = given()
			.pathParam("orderId", id)
		.when()
			.delete(Routes.delete_store_url);
		return response;
	}
	public static Response getInventory()
	{
		Response response = given()
		.when()
			.get(Routes.get_store_url);
		return response;
	}
}
