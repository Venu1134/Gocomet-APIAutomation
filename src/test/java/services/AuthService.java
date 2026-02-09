package services;

import static io.restassured.RestAssured.given;

import endPoints.Endpoints;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.CreateTokenPayload;

public class AuthService {

	public Response createToken(CreateTokenPayload payload) {
		
		return given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
				.when().post(Endpoints.createToken)
				.then().log().all().extract().response();
	}
}
