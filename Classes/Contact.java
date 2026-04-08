package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Contact extends JFrame implements ActionListener
{
	
	
	JLabel l1, l2, l3, l4, l5, l6,l7,l8,l9;
	JTextField t1, t2, t3, t4, t5;
	JTextArea t6;
	JPanel p1, p2;
	JButton b1, b2, b3, b4, b5;
	
	public Contact()
	{
		this.setTitle("Furniture Hub");
		this.setSize(800,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setLocationRelativeTo ( null );
		this.setVisible(true);
		
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		
		
		p1 = new JPanel();
		p1.setBackground(new Color(0x2E3329));
		p1.setPreferredSize(new Dimension(200,105));
		p1.setLayout(new BorderLayout());
		
		this.add(p1,BorderLayout.NORTH);
		
		p2 = new JPanel();
		p2.setBackground(new Color(0x45b4AE));
		p2.setPreferredSize(new Dimension(600,360));
		p2.setLayout(null);
		p2.setBounds(0,0,0,0);
		this.add(p2);
		
		
		b1 = new JButton("Login |");
		b1.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b1.setBackground(new Color(0x772E25));
		b1.setForeground(new Color(0xEDDDD4));
		b1.setOpaque(false);
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		p1.setLayout(null);
		b1.setBounds(40,10,80,20);
		
		//b1.addActionListener(this);
		p1.add(b1);
		
		b2 = new JButton("Register |");
		b2.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b2.setBackground(new Color(0x772E25));
		b2.setForeground(new Color(0xEDDDD4));
		b2.setOpaque(false);
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		p1.setLayout(null);
		b2.setBounds(120,10,100,20);
		
		//b2.addActionListener(this);
		p1.add(b2);
		
		b3 = new JButton("Home |");
		b3.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b3.setBackground(new Color(0x772E25));
		b3.setForeground(new Color(0xEDDDD4));
		b3.setOpaque(false);
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		p1.setLayout(null);
		b3.setBounds(220,10,100,20);
		b3.addActionListener(this);
		p1.add(b3);
		
		b5 = new JButton("Book Now ");
		b5.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b5.setBackground(new Color(0x772E25));
		b5.setForeground(new Color(0xEDDDD4));
		b5.setOpaque(false);
		b5.setContentAreaFilled(false);
		b5.setBorderPainted(false);
		b5.addActionListener(this);
		p1.setLayout(null);
		b5.setBounds(320,10,100,20);
		b5.addActionListener(this);
		p1.add(b5);
		
		l1 = new JLabel("Contact Us!");
		l1.setFont(new Font("Corbel Light",Font.PLAIN,40));
		l1.setForeground(new Color(0xF3E3D3));
		l1.setLayout(null);
		l1.setBounds(40,30,600,110);
		p1.add(l1);
		
		
		l2 = new JLabel("Name: ");
		l2.setFont(new Font("Corbel",Font.PLAIN,15));
		l2.setForeground(new Color(0,0,0));
		l2.setLayout(null);
		l2.setBounds(40,20,250,25);
		p2.add(l2);

		t1 = new JTextField();
		t1.setFont(new Font("Corbel Light",Font.PLAIN,15));
		t1.setLayout(null);
		t1.setForeground(new Color(0x000000));
		t1.setBackground(new Color(0xDCDCDB));
		t1.setBounds(40,40,200,25);
		p2.add(t1);
		
		l3 = new JLabel("Email :");
		l3.setFont(new Font("Corbel",Font.PLAIN,15));
		l3.setForeground(new Color(0,0,0));
		l3.setLayout(null);
		l3.setBounds(40,80,250,25);
		p2.add(l3);
		
		t2 = new JTextField();
		t2.setFont(new Font("Corbel Light",Font.PLAIN,15));
		t2.setLayout(null);
		t2.setForeground(new Color(0x000000));
		t2.setBackground(new Color(0xDCDCDB));
		t2.setBounds(40,105,200,25);
		p2.add(t2);
		
		l4 = new JLabel("Phone: ");
		l4.setFont(new Font("Corbe",Font.PLAIN,15));
		l4.setForeground(new Color(0,0,0));
		l4.setLayout(null);
		l4.setBounds(40,140,250,25);
		p2.add(l4);

		t4 = new JTextField();
		t4.setFont(new Font("Corbel Light",Font.PLAIN,15));
		t4.setLayout(null);
		t4.setForeground(new Color(0x000000));
		t4.setBackground(new Color(0xDCDCDB));
		t4.setBounds(40,165,200,25);
		p2.add(t4);

		l5 = new JLabel("Subject: ");
		l5.setFont(new Font("Corbel",Font.PLAIN,15));
		l5.setForeground(new Color(0,0,0));
		l5.setLayout(null);
		l5.setBounds(40,195,250,25);
		p2.add(l5);

		t5 = new JTextField();
		t5.setFont(new Font("Corbel Light",Font.PLAIN,15));
		t5.setLayout(null);
		t5.setForeground(new Color(0x000000));
		t5.setBackground(new Color(0xDCDCDB));
		t5.setBounds(40,225,200,25);
		p2.add(t5);

		l6 = new JLabel("Project Description: ");
		l6.setFont(new Font("Corbel",Font.PLAIN,15));
		l6.setForeground(new Color(0,0,0));
		l6.setLayout(null);
		l6.setBounds(300,20,250,25);
		p2.add(l6);
		
		t6 = new JTextArea();
		t6.setFont(new Font("Corbel Light",Font.PLAIN,15));
		t6.setLayout(null);
		t6.setForeground(new Color(0x000000));
		t6.setBackground(new Color(0xDCDCDB));
		t6.setBounds(300,40,300,200);
		p2.add(t6);
		
		
		
		ImageIcon icon2 = new ImageIcon("images/contact.jpg");
		l8 = new JLabel();
		l8.setLayout(null);
		l8.setBounds(0,0,800,600);
		l8.setIcon(icon2);
		p2.add(l8);

		b4 = new JButton("Submit ");
		b4.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b4.setBackground(new Color(0x772E25));
		b4.setForeground(new Color(0xEDDDD4));
		p1.setLayout(null);
		b4.setBounds(200,320,140,55);
		p2.add(b4);
		
		this.setVisible(true);

		
	}
		
		public void actionPerformed(ActionEvent e)
		{
			if(e.getSource()==b3)
			{
				new Home();
				this.dispose();
				
				
			}
		
			else if(e.getSource()==b5)
			{
				new Booking();
				this.dispose();
				
				
			}
		}
		/*public void actionPerformed2(ActionEvent e)
		{
			if(e.getSource()==b2)
			{
				this.dispose();
				new Registration();
				
				
			}
		}*/
		/*public void actionPerformed2(ActionEvent e)
		{
			if(e.getSource()==b1)
			{
				this.dispose();
				new Login();
				
				
			}
		}*/
		
	}
	
	

		
		