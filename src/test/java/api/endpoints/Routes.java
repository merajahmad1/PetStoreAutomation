package api.endpoints;



//all url we will put here

public class Routes {
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//User Module
	
	public static String post_url = base_url + "/user";
	public static String get_url = base_url + "/user/{username}";
	public static String update_url = base_url + "/user/{username}";
	public static String delete_url = base_url + "/user/{username}";
	
	
	//store module
	
	public static String store_base_url = "https://petstore.swagger.io/v2/store";
	
	//https://petstore.swagger.io/v2/store/order/4
	
	public static String store_post_url = "https://petstore.swagger.io/v2/store/order";
	public static String store_get_url = store_base_url + "/order/{orderId}";
	public static String store_delete_url = store_base_url + "/order/{orderId}";
	
	
	
	//here we will put all endpoints of store module

}
