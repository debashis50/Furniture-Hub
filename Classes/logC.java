package Classes;
import Interfaces.*;
import java.io.*;
import java.nio.*;
import java.nio.file.*;

import javax.swing.JPasswordField;
import javax.swing.JTextField;

import static javax.swing.JOptionPane.showMessageDialog;

public class logC implements IloginOperation {

	 String Username;
	    String pass;
	    int s = 0;

	
	public logC(String Username, String pass) {
		 this.Username=Username;
	        this.pass=pass;
	}

	
	/*public void matchAdmin(String Username, String pass) {
		 String userNameS = "User Name: " + Username;
         String passwordS = "Password: " + pass;
         try (BufferedReader reader = new BufferedReader(new FileReader(".\\Data\\admin_data.txt"))) {
        	 
        	 int totalLines = 0;
             while (reader.readLine() != null)
                 totalLines++;
             reader.close();
             
             for (int i = 0; i <= totalLines; i++) {
                 String line = Files.readAllLines(Paths.get(".\\Data\\admin_data.txt")).get(i);
                 if (line.equals(userNameS)) {
                     String line2 = Files.readAllLines(Paths.get(".\\Data\\admin_data.txt"))
                             .get((i + 1));
                     if (line2.equals(passwordS)) {

                         new Home();
                         s = 1;
                         break;
                     }
                     }
                 }

         
         } 
         
         
         catch (IOException e) {
        	 showMessageDialog(null, " Wrong credentials ", "Message", -1);
		}
	}*/
	public void matchAdmin(String username, String pass) {
    String userNameS = "User Name: " + username;
    String passwordS = "Password: " + pass;

    try (BufferedReader reader = new BufferedReader(new FileReader(".\\Data\\admin_data.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.equals(userNameS)) {
                String line2 = reader.readLine();
                if (line2.equals(passwordS)) {
                    new Home();
                    s = 1;
                    break;
                }
            }
        }
    } catch (IOException e) {
        showMessageDialog(null, "Error reading admin credentials", "Message", -1);
    }
}
		


	
	public void matchUser(String Username, String pass) {
		 try {
	            String userNameS = "User Name : " + Username;
	            String passwordS = "Password : " + pass;
	            BufferedReader reader = new BufferedReader(new FileReader(".\\Data\\user_data.txt"));
		
	            int totalLines = 0;
	            while (reader.readLine() != null)
	                totalLines++;
	            reader.close();

	            for (int i = 0; i <= totalLines; i++) {
	                String line = Files.readAllLines(Paths.get(".\\Data\\user_data.txt")).get(i);
	                if (line.equals(userNameS)) {
	                    String line2 = Files.readAllLines(Paths.get(".\\Data\\user_data.txt"))
	                            .get((i + 1));
	                    if (line2.equals(passwordS)) {
	                    	 new Home();
	                         s = 2;
	                         break;
	                     }
	                 }
	             }
	         }
		 catch (Exception ex) {
	            showMessageDialog(null, " Wrong credentials ", "Message", -1);
	        }
	}
}


