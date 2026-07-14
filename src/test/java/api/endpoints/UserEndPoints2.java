package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//created for perform crud operation

public class UserEndPoints2 {
	
	
	//method created for getting URLs from properties files
	public static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
		
	}
	
	
	public static Response createUser(User payload)
	{
		String post_url = getURL().getString("post_url");
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.when()
		.post(post_url);   // we will use this when we are using routes.properties files
		//.post(Routes.post_url);  //simple approach
		
		return response;
		
	}
	
	public static Response readUser(String userName)
	{
		String get_url = getURL().getString("get_url");
		
		Response response = 
				given()
				.pathParam("username", userName)
				
				.when()
				.get(get_url);   // we will use this when we are using routes.properties files
				//.get(Routes.get_url);
				
				
		return response;
		
	}
	
	public static Response updateUser(String userName, User payload)
	{
		String update_url = getURL().getString("update_url");
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.body(payload)
		.when()
		
		.put(update_url);
		//.put(Routes.update_url);
		
		return response;
		
	}
	
	public static Response deleteUser(String userName)
	{
		String delete_url = getURL().getString("delete_url");
		
		Response response = 
				given()
				.pathParam("username", userName)
				
				.when()
				.delete(delete_url);
				
				//.delete(Routes.delete_url);
				
				
		return response;
		
	}
	

}
