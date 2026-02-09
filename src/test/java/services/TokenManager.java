package services;

import io.restassured.response.Response;
import payloads.CreateTokenPayload;

public class TokenManager {
	
	private static String token;

	public static String getToken() {
		if(token == null) {
			AuthService authService = new AuthService();
			CreateTokenPayload payload = new CreateTokenPayload("admin","password123");
			Response response = authService.createToken(payload);
			token = response.jsonPath().getString("token");
		}
		return token;
	}
}
