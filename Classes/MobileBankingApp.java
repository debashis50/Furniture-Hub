package Classes;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import java.lang.*;
import java.io.File;
import java.util.Scanner;

public class MobileBankingApp extends JFrame implements ActionListener 
{
	
    private JLabel accountLabel, PasswordLabel,bikash;
    private JTextField accountField,PasswordField;
    private JButton payButton, backButton;
	private Font f1,f2;
	private Color C1;
	private JPanel jp1;

    public MobileBankingApp() {
        super("Mobile Banking App");
		this.setLayout(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo ( null );
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		
		f1=new Font("ItalicT",Font.BOLD,20);
		f2=new Font("Calibri",Font.BOLD,20);
		C1=new Color(195,90,175);
		

		
		
        //bill = new JLabel("Your bill is:");
        accountLabel = new JLabel("Account Number:");
        PasswordLabel = new JLabel("Password:");
        bikash = new JLabel("bKash");
		
		//bill.setBounds(50,250,180,30);
		accountLabel.setBounds(50,120,180,30);
		PasswordLabel.setBounds(50,160,100,30);
		bikash.setBounds(160,40,100,30);
		bikash.setFont(f1);
		//bill.setFont(f2);
		

        accountField = new JTextField();
        PasswordField = new JTextField();
		
		
		accountField.setBounds(200,100,150,30);
		PasswordField.setBounds(200,150,150,30);

        payButton = new JButton("PAY");
        backButton = new JButton("GO BACK");
		payButton.setBounds(320,365,70,40);
		backButton.setBounds(30,365,90,40);

        payButton.addActionListener(this);
        backButton.addActionListener(this);

        JPanel inputPanel = new JPanel();
		inputPanel.setBounds(0,0,420,500);
		inputPanel.setBackground(C1);
		inputPanel.setLayout(null);
		
		
        //inputPanel.add(bill);
        inputPanel.add(bikash);
        inputPanel.add(payButton);
        inputPanel.add(backButton);
        inputPanel.add(accountField);
        inputPanel.add(accountLabel);
        inputPanel.add(PasswordLabel);
        inputPanel.add(PasswordField);
		this.add(inputPanel);


        
        this.setBounds(200,160,420,500);
    }

    public void actionPerformed(ActionEvent e) {
		if(e.getSource()==payButton){
			String acc=accountField.getText();
			String Passward=PasswordField.getText();
			if(PasswordField.getText()==null || accountField.getText()==null){
				JOptionPane.showMessageDialog(null,"Please fill up");
			}
			else{
				
			}
		}
		else if(e.getSource()==backButton)
		{
			dispose();
			//this.setVisible(false);
			Form F1=new Form();
		    F1.setVisible(true);
		}
		else{
			
		}
		
        
    }
	
	
	
}

