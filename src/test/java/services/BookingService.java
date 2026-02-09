package services;

import static io.restassured.RestAssured.given;

import endPoints.Endpoints;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.CreateBookingPayload;

public class BookingService {

	public Response createBooking(CreateBookingPayload payload) {
		return given().header("Content-Type", "application/json").header("Accept", "application/json").body(payload)
				.when().post(Endpoints.createBooking).then().log().all().extract().response();
	}

	public Response getBookingById(int bookingId) {
		return given().accept(ContentType.JSON).when().get(Endpoints.getBooking + bookingId).then().log().all()
				.extract().response();
	}
}
