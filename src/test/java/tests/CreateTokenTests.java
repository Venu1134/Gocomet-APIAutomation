package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import payloads.CreateTokenPayload;
import services.AuthService;

public class CreateTokenTests {

	@Test
	public void createTokenTest() {
		AuthService authService = new AuthService();
		CreateTokenPayload payload = new CreateTokenPayload("admin","password123");
		Response response = authService.createToken(payload);
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		String token = response.jsonPath().getString("token");
		Assert.assertNotNull(token);
	}
}
