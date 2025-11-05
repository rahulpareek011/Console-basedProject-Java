package consoleBasedApplication;

public class User {
	private String userName;
	private String email;
	private String password;
	
	User(String userName,String email,String password){
		this.userName = userName;
		this.email = email;
		this.password = password;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public String getPassword() {
		return password;
	}
	
	public String getEmail() {
		return email;
	}
}
