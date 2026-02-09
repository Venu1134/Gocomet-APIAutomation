package payloads;

public class CreateTokenPayload {

	private String username;
	private String password;
	
	public CreateTokenPayload(String username, String password) {
		this.username = username;
		this.password = password;
	}
	
	public void SetUsername(String username) {
		this.username = username;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void SetPassword(String password) {
		this.password = password;
	}
	
	public String getPassword() {
		return password;
	}
}
