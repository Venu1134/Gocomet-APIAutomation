package tests;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import utilities.ConfigReader;

public class BaseTest {

	@BeforeClass
	public void setUp() {
		RestAssured.baseURI = ConfigReader.getproperty("baseUrl");
	}
}
