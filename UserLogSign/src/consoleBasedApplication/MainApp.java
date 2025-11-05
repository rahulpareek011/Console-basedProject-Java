package consoleBasedApplication;
import java.util.*;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserService service = new UserService();
		
		while(true) {
			System.out.println("====== User App Menu ======");
			System.out.println("1.Register");
			System.out.println("2.Login");
			System.out.println("3.Show All User");
			System.out.println("4.Exit");
			
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				sc.nextLine();
				System.out.println("Enter UserName: ");
				String userName = sc.nextLine();
				System.out.println("Enter Email: ");
				String email = sc.nextLine();
				
				System.out.println("Enter Password: ");
				String password = sc.nextLine();
				
				String regMessage = service.registerUser(userName, email, password);
				System.out.println(regMessage);
				break;
				
			case 2:
				sc.nextLine();
				System.out.println("Enter UserName: ");
				String uName = sc.nextLine();
				System.out.println("Enter Password: ");
				String pass = sc.nextLine();
				String logMessage = service.loginUser(uName,pass);
				System.out.println(logMessage);
				break;
				
			case 3:
				service.showAll();
				break;
				
			case 4:
				sc.close();
				System.exit(0);
				
				default:
					System.out.println("Invalid choice");
			}
		}
	}
}
