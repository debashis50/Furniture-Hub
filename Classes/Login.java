package Classes;
import javax.swing.*;

import static javax.swing.JOptionPane.showMessageDialog;

import java.awt.*;
import java.awt.event.*;
public class Login extends logC implements ActionListener
{
	public JFrame f1;
	JPanel p1,p2,p3;
	JLabel l1,l2,l3, l4, l5, l6, l7, l8, l9;
	JRadioButton r1, r2;
	 ButtonGroup bg1;
	JTextField username;
	JPasswordField pf;
	JButton b1,b2,b3, b4;
	int pc=0;
	
	public Login(String Username,String pass)
	{
		super(Username,pass);
		
		f1=new JFrame();
		f1.setLayout(null); 
		f1.setTitle("Furniture Hub");
		ImageIcon image =new ImageIcon("images/logo.png");
		f1.setIconImage(image.getImage());
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        f1.setSize(900, 600);
		f1.setResizable(false);
		
		p1 = new JPanel();
		p1.setSize(new Dimension(900,50));
		p1.setBackground(new Color(0x493829));
		p1.setLayout(null);
		
		p2 = new JPanel();
		p2.setBounds(0,50,900,550);
		p2.setBackground(new Color(246,243,240));
		p2.setLayout(null);
		p1.add(p2);
		
		bg1 = new ButtonGroup();

        r1 = new JRadioButton("Admin Login");
        r1.setBounds(100, 180, 150, 20);
        r1.setFont(new Font("Corbel", Font.PLAIN, 15));
        r1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        r1.setForeground(new Color(0x404824));
        r1.setBorderPainted(false);
        r1.setContentAreaFilled(false);
        r1.setFocusPainted(false);
        r1.addActionListener(this);
        p2.add(r1);

        r2 = new JRadioButton("User Login");
        r2.setBounds(250, 180, 150, 20);
        r2.setFont(new Font("Corbel", Font.PLAIN, 15));
        r2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        r2.setForeground(new Color(0x404824));
        r2.setBorderPainted(false);
        r2.setContentAreaFilled(false);
        r2.setFocusPainted(false);
        r2.addActionListener(this);
        p2.add(r2);
		
		l2 = new JLabel("Username");
		l2.setFont(new Font("Corbel",Font.PLAIN,20));
		l2.setBounds(100,230,300,50);
		l2.setForeground(new Color(0x404824));
		p2.add(l2);
		
		username = new JTextField();
		username.setBounds(100,270,300,25);
		username.setFont(new Font("Corbel Light",Font.PLAIN,15));
		username.setForeground(new Color(0x595541));
		username.setCaretColor(new Color(0x595541));
		username.setBorder(null);
		username.setOpaque(false);
		p2.add(username);
		
		l2 = new JLabel("Password");
		l2.setFont(new Font("Corbel",Font.PLAIN,20));
		l2.setBounds(100,310,300,50);
		l2.setForeground(new Color(0x404824));
		p2.add(l2);
		
		pf = new JPasswordField();
		pf.setBounds(100,340,300,25);
		pf.setForeground(new Color(0x7C7761));
		pf.setCaretColor(new Color(0x7C7761));
		pf.setBorder(null);
		pf.setOpaque(false);
		p2.add(pf);
		
		 l5 = new JLabel("_____________________________________________");
	     l5.setBounds(95, 275, 400,30);
	     l5.setForeground(new Color (0x7C7761));
	     l5.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l5);

	     l6 = new JLabel("_____________________________________________");
	     l6.setBounds(95,350, 400,30);
	     l6.setForeground(new Color(0x7C7761));
	     l6.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l6);
		 
		  l7 = new JLabel("Your space. Your design. Your way.");
	     l7.setBounds(85,130, 400,20);
		 l7.setFont(new Font("Corbel",Font.PLAIN,20));
	     l7.setForeground(new Color(0x613318));
	     l7.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l7);
	     
	     l8 = new JLabel("You haven't an account?");
	     l8.setBounds(100,420,150,15);
		 l8.setFont(new Font("Corbel",Font.PLAIN,15));
	     l8.setForeground(new Color(0xAD5A3C));
	     l8.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l8);
	     
	     b2 = new JButton("Sign up.");
			b2.setFont(new Font("Corbel", Font.BOLD,15));
			b2.setBounds(225,420,100,15);
			b2.setForeground(new Color(0xAD5A3C));
			b2.setOpaque(false);
			b2.setFocusPainted(false);
			b2.setContentAreaFilled(false);
			b2.setBorderPainted(false);
			b2.addActionListener(this);
			p2.add(b2);
			
			 b3 = new JButton("Forgot Password?");
				b3.setFont(new Font("Corbel", Font.BOLD,15));
				b3.setBounds(215,420,300,15);
				b3.setForeground(new Color(0x8F3B1B));
				b3.setOpaque(false);
				b3.setFocusPainted(false);
				b3.setContentAreaFilled(false);
				b3.setBorderPainted(false);
				b3.addActionListener(this);
				p2.add(b3);
		
		b1 = new JButton("LOGIN");
		b1.setFont(new Font("Corbel Light", Font.PLAIN,15));
		b1.setBounds(100,460,140,55);
		b1.setForeground(Color.white);
		b1.setFocusPainted(false);
		b1.setBackground(new Color(0x595541));
		b1.addActionListener(this);
		p2.add(b1);
		
		ImageIcon icon = new ImageIcon("images/login.png");
				l4 = new JLabel();
				l4.setLayout(null);
				l4.setBounds(70,10,364,160);
				l4.setIcon(icon);
				p2.add(l4);
				
				ImageIcon icon1 = new ImageIcon("images/Loginpic1.png");
				l9 = new JLabel();
				l9.setLayout(null);
				l9.setBounds(493,0,400,533);
				l9.setIcon(icon1);
				p2.add(l9);

		
		f1.add(p1);
		f1.add(p2);
		
		f1.setVisible(true);
	}
	
	
	public void actionPerformed(ActionEvent a)
	{
		if(a.getSource()== b3)
		{
			String username2 = username.getText();
			pg1 pg = new pg1(username2);
			f1.setVisible(false);
			f1.dispose();
			pg.setVisible(true);
		}
		else if (a.getSource()== b2)
		{
			f1.dispose();
			new Registration("UNfield","FNfield,","EmailField","PassField");
		}
		else if (a.getSource()== b1)
		{			
			  String Username = username.getText().toLowerCase(); 
              String pass = pf.getText();
			
              if (pc == 1) {
              if (!Username.isEmpty() && !pass.isEmpty()){
            	  matchAdmin(Username, pass);
            	  
            	  if (s == 1) {
                      f1.dispose();
                JOptionPane.showMessageDialog(null, " Login Successful ");
			}
            	  }
			
			else	{
				JOptionPane.showMessageDialog(null, " Please fill up the blank fields ");
			}

		
		}
              
		
		 else if (pc == 2) {
             if (!Username.isEmpty() && !pass.isEmpty()) {
            	 matchUser(Username, pass);
		
            	 if (s == 2) {
                     f1.dispose();
                 }
              }	 
             else {
                 showMessageDialog(null, " Please fill up the blank fields ", "Message", -1);
             }	 
		 }
             
		 else if (pc != 2 || pc != 1) {
             showMessageDialog(null, " Choose User type ", "Message", -1);
         }
		}
             
		 
		 else if (a.getSource()== r1)
		{
			  pc = 1;
		}
		else if (a.getSource()== r2)
		{
			  pc = 2;
		}
		 }
}
		