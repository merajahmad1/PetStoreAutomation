package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndpoints;
import api.payload.Order;
import io.restassured.response.Response;

public class StoreTest {
	
	Faker faker;
	Order order;
	public Logger logger;
	
	@BeforeClass
	public void setup()
	{
		faker = new Faker();
		order = new Order();
		
		order.setId(faker.number().numberBetween(1, 10));
		order.setPetID(faker.number().hashCode());
		order.setQuantity(faker.number().hashCode());
		//order.setShipDate(faker.date().toString());
		
		logger = LogManager.getLogger(this.getClass());
	}

	@Test(priority=1)
	void testPostOrder()
	{
		
		logger.info("order creation started");
		
		
		Response response = StoreEndpoints.createOrder(order);
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("order creation ended");
		
	}
	
	
	@Test(priority=2)
	void testReadOrder()
	{
		logger.info("order reading started");
		
		Response response = StoreEndpoints.getOrder(this.order.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("order reading ended");
		
	}
	
	
	@Test(priority=3)
	void testDeleteOrder()
	{
		logger.info("order deletion started");
		
		Response response = StoreEndpoints.deleteOrder(this.order.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("order deletion ended");
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
