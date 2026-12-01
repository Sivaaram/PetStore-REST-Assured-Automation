package api.endpoints;

public class Routes {
	
	public static String base_url="https://petstore.swagger.io/v2";
	
	// User Module
	public static String post_user_url = base_url+"/user";
	public static String get_user_url = base_url+"/user/{username}";
	public static String put_user_url = base_url+"/user/{username}";
	public static String delete_user_url = base_url+"/user/{username}";
	public static String login_user_url= base_url+"/user/login";
	public static String logout_user_url = base_url+"/user/logout";
	
	// Store Module
	public static String post_store_url = base_url+"/store/order";
	public static String get_store_url = base_url+"/store/inventory";
	public static String delete_store_url = base_url+"/store/order/{orderId}";
	public static String get_store_url_byId = base_url+"/store/order/{orderId}";
	
	// Pet Module
	public static String post_pet_url = base_url+"/pet";
	public static String get_petByStatus_url = base_url+"/pet/findByStatus";
	public static String put_pet_url = base_url+"/pet";
	public static String delete_pet_url = base_url+"/pet/{petId}";
	public static String get_petById_url = base_url+"/pet/{petId}";
	public static String post_petImageById_url = base_url+"/pet/{petId}/uploadImage";
	
	

}
