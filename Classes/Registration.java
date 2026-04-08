package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Registration extends registrationC implements ActionListener
{
	public JFrame f1;
	JPanel p1,p2,p3;
	JComboBox day, month, year;

	JLabel l,l1,l2,l3, l4, l5, l6, l7, l8, l9,l10,l11;
	JRadioButton r1, r2;
	ButtonGroup bg1;
	JTextField username,FullName,Email;
	JPasswordField pass;
	JButton b1,b2,b3, b4;
	public Registration(String UNfield, String FNfield, String EmailField,String PassField)
	{
		super(UNfield, FNfield, EmailField,PassField);
		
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
		
		ImageIcon icon1 = new ImageIcon("images/reg.png");
				l11 = new JLabel();
				l11.setLayout(null);
				l11.setBounds(400,0,500,570);
				l11.setIcon(icon1);
				p2.add(l11);
		
		bg1 = new ButtonGroup();
		
		l2 = new JLabel("Register and jump to designing");
		l2.setFont(new Font("Corbel",Font.PLAIN,28));
		l2.setBounds(30,15,400,29);
		l2.setForeground(new Color(0x595541));
		p2.add(l2);
		
		l = new JLabel("Username");
		l.setFont(new Font("Corbel",Font.PLAIN,20));
		l.setBounds(70,50,300,50);
		l.setForeground(new Color(0x404824));
		p2.add(l);
		
		l5 = new JLabel("___________________________________________");
	     l5.setBounds(70, 90, 400,30);
	     l5.setForeground(new Color (0x7C7761));
	     l5.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l5);
		
		username = new JTextField();
		username.setBounds(70,90,300,25);
		username.setFont(new Font("Corbel Light",Font.PLAIN,15));
		username.setForeground(new Color(0x595541));
		username.setCaretColor(new Color(0x595541));
		username.setBorder(null);
		username.setOpaque(false);
		p2.add(username);
		
		l6 = new JLabel("___________________________________________");
	     l6.setBounds(70,170, 400,30);
	     l6.setForeground(new Color (0x7C7761));
	     l6.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l6);
		 
		pass = new JPasswordField();
		pass.setBounds(70,170,300,25);
		pass.setFont(new Font("Corbel Light",Font.PLAIN,15));
		pass.setForeground(new Color(0x595541));
		pass.setCaretColor(new Color(0x595541));
		pass.setBorder(null);
		pass.setOpaque(false);
		p2.add(pass);
		
		l3 = new JLabel("Password");
		l3.setFont(new Font("Corbel",Font.PLAIN,20));
		l3.setBounds(70,130,300,50);
		l3.setForeground(new Color(0x404824));
		p2.add(l3);
		
		
		l2 = new JLabel("Full Name");
		l2.setFont(new Font("Corbel",Font.PLAIN,20));
		l2.setBounds(70,270,300,50);
		l2.setForeground(new Color(0x404824));
		p2.add(l2);
		
		FullName = new JTextField();
		FullName.setBounds(70,310,300,25);
		FullName.setFont(new Font("Corbel Light",Font.PLAIN,15));
		FullName.setForeground(new Color(0x595541));
		FullName.setCaretColor(new Color(0x595541));
		FullName.setBorder(null);
		FullName.setOpaque(false);
		p2.add(FullName);
		
		l7 = new JLabel("___________________________________________");
	     l7.setBounds(70, 310, 400,30);
	     l7.setForeground(new Color (0x7C7761));
	     l7.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l7);
		
		
		 
		l8 = new JLabel("Email");
		l8.setFont(new Font("Corbel",Font.PLAIN,20));
		l8.setBounds(70,350,300,50);
		l8.setForeground(new Color(0x404824));
		p2.add(l8);
		
		l9 = new JLabel("___________________________________________");
	     l9.setBounds(70, 400, 400,30);
	     l9.setForeground(new Color (0x7C7761));
	     l9.setCursor(new Cursor(Cursor.TEXT_CURSOR));
	     p2.add(l9);
		 
		 Email = new JTextField();
		Email.setBounds(70,400,300,25);
		Email.setFont(new Font("Corbel Light",Font.PLAIN,15));
		Email.setForeground(new Color(0x595541));
		Email.setCaretColor(new Color(0x595541));
		Email.setBorder(null);
		Email.setOpaque(false);
		p2.add(Email);
		
		
		l10=new JLabel("DOB");
		l10.setBounds(70,220,100,20);
		p2.add(l10);
		
		String days[]={"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
		String months[]={"Jan","Feb","Mar","Apr","May","Jun","July","Aug","Sep","Oct","Nov","Dec"};
		String years[]={"2000","2001","2002","2003","2004"};
		
		day=new JComboBox(days);
		month=new JComboBox(months);
		year=new JComboBox(years);
		
		day.setBounds(130,220,50,20);
		month.setBounds(190,220,50,20);
		year.setBounds(250,220,60,20);
		
		b1=new JButton("Submit");
		b1.setFont(new Font("Corbel Light", Font.PLAIN,15));
		b1.setBounds(100,460,140,55);
		b1.setForeground(Color.white);
		b1.setFocusPainted(false);
		b1.setBackground(new Color(0x97976A));
		b1.addActionListener(this); 
		
		
		p2.add(day);
		p2.add(month);
		p2.add(year);
		p2.add(b1);
		p2.add(l);
		
		 f1.add(p1);
		f1.add(p2);
		
		f1.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent a)
	{
		if(a.getSource()== b1)
		{
			 String FNfield = FullName.getText(); //Full Name
             String EmailField = Email.getText(); // Email
             String UNfield = username.getText().toLowerCase(); // User Name
             String PassField = pass.getText(); // Password
            
             
             if (FNfield.isEmpty() || EmailField.isEmpty() || FNfield.isEmpty() || PassField.isEmpty())
                {
            	 JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                         JOptionPane.WARNING_MESSAGE);
                }
             else {

                 registration(UNfield, FNfield,EmailField,PassField);

                 if (s == 1) {
                     f1.dispose();
                 }
            	}
	}
	}
}