package Classes;
import static javax.swing.JOptionPane.showMessageDialog;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Interfaces.iRegistrationOperation;

public class registrationC implements iRegistrationOperation{
	
	String UNfield, FNfield, PassField,EmailField;
	int s=0;
	
	public registrationC(String UNfield, String FNfield, String PassField, String EmailField) {
		this.UNfield=UNfield;
		this.FNfield=FNfield;
		this.PassField=PassField;
		this.EmailField=EmailField;
}

public void registration(String UNfield, String FNfield, String PassField, String EmailField) {
	try {

        File file = new File(".\\Data\\user_data.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileWriter fw = new FileWriter(file, true);
        BufferedWriter bw = new BufferedWriter(fw);
        PrintWriter pw = new PrintWriter(bw);

        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");

        String timeAndDate = myDateObj.format(myFormatObj);

        pw.println("User Name : " + UNfield);
        pw.println("Password : " + PassField);
        pw.println("Email : " + EmailField);
        pw.println("Time & Date : " + timeAndDate);
        pw.println("-------------------------------------");
        pw.close();

        showMessageDialog(null,
                "Welcome in! You Can Log In now ",
                "Registration Complete", 1);
        new Login("Username", "pass");
        s = 1;

    } catch (Exception ex) {
        System.out.print(ex);
    }
}


		
	}
