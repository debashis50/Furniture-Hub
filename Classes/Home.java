package Classes;
import javax.swing.*;

import Interfaces.IHomeOperation;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Home extends JFrame implements ActionListener,IHomeOperation{

	
	JLabel l1, l2, l3,l4,l5, l6,l7,l8,l9;
	JButton b1, b2, b3,b4,b5, b6, b7,b9;
	JPanel p1,p2;
	public Home() {
		this.setTitle("Furniture Hub");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(600,500);
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo ( null );
		
		p1 = new JPanel();
		p1.setBackground(new Color(0x000000));
		p1.setPreferredSize(new Dimension(600,250));
		p1.setLayout(new BorderLayout());
		
		this.add(p1,BorderLayout.NORTH);

		b1 = new JButton("Login |");
		b1.setFont(new Font("Corbel",Font.BOLD,15));
		b1.setBackground(new Color(0x772E25));
		b1.setForeground(new Color(0x493829));
		b1.setOpaque(false);
		b1.setContentAreaFilled(false);
		b1.setFocusPainted(false);
		b1.setBorderPainted(false);
		p1.setLayout(null);
		b1.setBounds(40,10,80,20);
		b1.addActionListener(this);
		p1.add(b1);
		
		b2 = new JButton("Register |");
		b2.setFont(new Font("Corbel",Font.BOLD,15));
		b2.setBackground(new Color(0x772E25));
		b2.setForeground(new Color(0x493829));
		b2.setOpaque(false);
		b2.setContentAreaFilled(false);
		b2.setFocusPainted(false);
		b2.setBorderPainted(false);
		p1.setLayout(null);
		b2.setBounds(90,10,100,20);
		b2.addActionListener(this);
		p1.add(b2);
		
		b5 = new JButton("Contact Us |");
		b5.setFont(new Font("Corbel",Font.BOLD,15));
		b5.setBackground(new Color(0x772E25));
		b5.setForeground(new Color(0x493829));
		b5.setOpaque(false);
		b5.setContentAreaFilled(false);
		b5.setBorderPainted(false);
		b5.setFocusPainted(false);
		p1.setLayout(null);
		b5.setBounds(150,10,150,20);
		b5.addActionListener(this);
		p1.add(b5);
		
		b6 = new JButton("Book Now |");
		b6.setFont(new Font("Corbel",Font.BOLD,15));
		b6.setBackground(new Color(0x772E25));
		b6.setForeground(new Color(0xf3e3d3));
		b6.setOpaque(false);
		b6.setContentAreaFilled(false);
		b6.setFocusPainted(false);
		b6.setBorderPainted(false);
		b6.addActionListener(this);
		p1.setLayout(null);
		b6.setBounds(250,10,120,20);
		b6.addActionListener(this);
		p1.add(b6);
		
		b9 = new JButton("Catalogue");
		b9.setFont(new Font("Corbel",Font.BOLD,15));
		b9.setBackground(new Color(0x744c24));
		b9.setForeground(new Color(0xf3e3d3));
		b9.setOpaque(false);
		b9.setContentAreaFilled(false);
		b9.setFocusPainted(false);
		b9.setBorderPainted(false);
		p1.setLayout(null);
		b9.setBounds(320,10,150,20);
		b9.addActionListener(this);
		p1.add(b9);
		
		l1 = new JLabel("Mood Board?");
		l1.setFont(new Font("Corbel Light",Font.BOLD,45));
		l1.setForeground(new Color(0x493829));
		l1.setLayout(null);
		l1.setBounds(40,60,600,50);
		p1.add(l1);
		
		l2 = new JLabel("Your space. Your personality. Your pick.");
		l2.setFont(new Font("Corbel",Font.PLAIN,17));
		l2.setForeground(new Color(0x493829));
		l2.setLayout(null);
		l2.setBounds(40,120,520,30);
		p1.add(l2);
		
		l3 = new JLabel("What fits your decor needs? ");
	l3.setFont(new Font("Corbel",Font.PLAIN,20));
				l3.setForeground(new Color(0x493829));
				l3.setLayout(null);
				l3.setBounds(40,150,520,30);
				p1.add(l3);
				
				b7 = new JButton("Build");
				b7.setFont(new Font("Corbel Light",Font.PLAIN,15));
				b7.setBackground(new Color(0x595541));
				b7.setForeground(new Color(0xEDDDD4));
				p1.setLayout(null);
				b7.setBounds(40,195,140,55);
				b7.addActionListener(this);
				p1.add(b7);
				
				p2 = new JPanel();
				p2.setBackground(new Color(0x45b4AE));
				p2.setPreferredSize(new Dimension(600,250));
				p2.setLayout(null);
				p2.setBounds(0,0,600,250);
				this.add(p2);

				l4 = new JLabel("Portfolio");
				l4.setFont(new Font("Corbel Light",Font.PLAIN,25));
				l4.setForeground(new Color(0xDCDCDB));
				l4.setLayout(null);
				l4.setBounds(40,15,600,40);
				p2.add(l4);
				
				ImageIcon icon = new ImageIcon("images/port1.jpg");
				l5 = new JLabel();
				l5.setLayout(null);
				l5.setBounds(40,55,150,100);
				l5.setIcon(icon);
				p2.add(l5);
				
				ImageIcon icon1 = new ImageIcon("images/port2.jpg");
				l6 = new JLabel();
				l6.setLayout(null);
				l6.setBounds(200,55,150,100);
				l6.setIcon(icon1);
				p2.add(l6);
				
				ImageIcon icon2 = new ImageIcon("images/port3.jpg");
				l7 = new JLabel();
				l7.setLayout(null);
				l7.setBounds(360,55,150,100);
				l7.setIcon(icon2);
				p2.add(l7);
				
				ImageIcon icon3 = new ImageIcon("images/Picture3.jpg");
				l8 = new JLabel();
				l8.setLayout(null);
				l8.setBounds(0,0,600,250);
				l8.setIcon(icon3);
				p1.add(l8);
				
				b4 = new JButton("More...");
				b4.setFont(new Font("Corbel Light",Font.PLAIN,15));
				b4.setOpaque(false);
				b4.setContentAreaFilled(false);
				b4.setBorderPainted(false);
				b4.setBackground(new Color(0xDCDCDB));
				b4.setForeground(new Color(0xEDDDD4));
				p1.setLayout(null);
				b4.setBounds(380,165,140,55);
				b4.addActionListener(this);
				p2.add(b4);
				
				ImageIcon icon4 = new ImageIcon("images/Wood.jpg");
				l9 = new JLabel();
				l9.setLayout(null);
				l9.setBounds(0,0,600,250);
				l9.setIcon(icon4);
				p2.add(l9);
				this.setVisible(true);
				
				
						
	}

	
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b4)
		{
			new Portfolio();
			this.dispose();
		}
		else if(e.getSource()==b5)
		{
			new Contact();
			this.dispose();
	}
	else if(e.getSource()==b6)
		{
			this.dispose();
			new Booking();
		}
	
     else if(e.getSource()==b1)
		{
			this.dispose();
			new Login("Username","pass");
		}
	else if(e.getSource()==b2)
		{
			this.dispose();
			new Registration("UNfield", "FNfield", "EmailField", "PassField");
		}
		
		else if(e.getSource()==b9)
		{
			this.dispose();
            new furniture();			
			
		}
		
		else if(e.getSource()==b7)
		{
			this.dispose();
            new Exp();			
			
		}
		
	}


	
	public void Home() {}
}