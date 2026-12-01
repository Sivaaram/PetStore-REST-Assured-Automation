package api.endpoints;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.payload.User;
public class UserEndPoints {
	
	// for create user request
	public static Response createUser(User payload)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.post_user_url);
		
		return response;
	}
	// for get user request
	public static Response readUser(String userName)
	{
		Response response = given()
			.pathParam("username", userName)
		.when()
			.get(Routes.get_user_url);
		return response;	
	}
	// for update user request
	public static Response updateUser(User payload, String userName)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(payload)
		.when()
				.put(Routes.put_user_url);	
			return response;
	}
	// for delete user request
	public static Response deleteUser(String userName)
	{
		Response response = given()
			.pathParam("username", userName)
		.when()
			.delete(Routes.delete_user_url);
		return response;
	}
	// for login user request
	public static Response loginUser(String userName, String password)
	{
		Response response = given()
			.queryParam("username",userName)
			.queryParam("password",password)
		.when()
			.get(Routes.login_user_url);
		return response;
	}
	// for logout user request
	public static Response logoutUser()
	{
		Response response = given()
		.when()
			.get(Routes.logout_user_url);
		return response;
	}
		

}
