package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.Order;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndpoints {
	
	
	public static Response createOrder(Order order)
	{
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(order)
				.when()
				.post(Routes.store_post_url);
				
		
		return response;
	}
	
	
	public static Response getOrder(int id)
	{
		Response response = given()
				.pathParam("orderId", id)
				.when()
				.get(Routes.store_get_url);
				
		
		return response;
	}
	
	public static Response deleteOrder(int id)
	{
		Response response = given()
				.pathParam("orderId", id)
				.when()
				.delete(Routes.store_delete_url);
				
		
		return response;
	}
	
	

}
