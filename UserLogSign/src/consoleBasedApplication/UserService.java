package consoleBasedApplication;
import java.util.*;

public class UserService {
	List<User> users = new ArrayList<>();
	
	public String registerUser(String userName , String email , String password) {
		for(User user:users) {
			if(user.getUserName().equalsIgnoreCase(userName)) {
				return "User already exist! please Login";
			}
		}
		users.add(new User(userName,email,password));
		return "User Registered Successfully";
	}
	
	public String loginUser(String userName , String password) {
		if(users.isEmpty()) {
			return "First Register the User";
		}
		
		for(User user:users) {
			if(user.getUserName().equalsIgnoreCase(userName)&&user.getPassword().equals(password)) {
				return "Login Successfully! welcome, "+ userName;
			}
		}
		
		return "Invalid UserName or Password";
	}
	
	public void showAll() {
		if(users.isEmpty()) {
			System.out.println("First Register the User");
		}else {
			for(User user:users) {
				System.out.println("UserName: "+user.getUserName()+" | Email: "+user.getEmail());
			}
		}
	}

}
