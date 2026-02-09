package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import payloads.BookingDates;
import payloads.CreateBookingPayload;
import services.BookingService;

public class BookingTests {

	@Test
	public void createBookingTest() {
		BookingService bookingService = new BookingService();
		BookingDates bookingDates = new BookingDates("2026-02-09","2027-02-09");
		
		CreateBookingPayload payload = new CreateBookingPayload("Jim","Brown",111,true,bookingDates,"Breakfast");
		
		Response response = bookingService.createBooking(payload);
		Assert.assertEquals(response.getStatusCode(), 200);
		
		int bookingId = response.jsonPath().getInt("bookingid");
		Assert.assertTrue(bookingId > 0);
	}
	
	@Test
	public void getBookingTest() {
		BookingService bookingService = new BookingService();
		
		Response response = bookingService.getBookingById(2);
		Assert.assertEquals(response.getStatusCode(), 200);
		int bookingId = response.jsonPath().getInt("bookingid");
		Assert.assertTrue(bookingId == 2);
	}
}
