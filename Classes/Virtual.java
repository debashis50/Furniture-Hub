package Classes;
import javax.swing.*;
import java.awt.event.*; 
import javax.swing.Icon;
import javax.swing.JLabel;

import Interfaces.IVirtual0peration;

import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.*;
	
		
public class Virtual extends JFrame implements ActionListener,IVirtual0peration{
		JPanel p1,p2,p3;
		JLabel l1,l2,l3,l4,l5,l6,l7,l8;
		JTextField t1,t2,t3,t4,t5,t6,t7;
		JButton b1,b2; 
        JComboBox comboBox;
			
		public Virtual(){
					
		super("Furniture Hub");
		this.setSize(800,600);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		this.setResizable(false);
		
		ImageIcon image =new ImageIcon("images/logo.png");
        this.setIconImage(image.getImage());
        getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo ( null );


		
		p1 = new JPanel();
		p1.setSize(new Dimension(800,20));
		p1.setBackground(new Color(0x9b6b43));
		p1.setLayout(null);
		
		
		p2 = new JPanel();
		p2.setSize(new Dimension(600,100));
		p2.setBackground(Color.white);
		p2.setLayout(null);
		
		p3= new JPanel();
		p3.setSize(new Dimension(600,40));
		p3.setBackground(Color.white);
		p3.setLayout(null);
		
		
		l1 = new JLabel("Let's get to know each other.");
		l1.setFont(new Font("Serif",Font.BOLD,30));
		l1.setForeground(Color.white);
		l1.setBounds(10,20,600,40);
		p2.add(l1);
		
		l2 = new JLabel("First Name");
		l2.setFont(new Font("Serif",Font.PLAIN,15));
		l2.setForeground(Color.white);
		l2.setBounds(10,70,150,20);
		p2.add(l2);
		
		t2 = new JTextField();
		t2.setBounds(10,100,100,25);
		p2.add(t2);
		
		
		l3 = new JLabel("Last Name");
		l3.setFont(new Font("Serif",Font.PLAIN,15));
		l3.setForeground(Color.white);
		l3.setBounds(250,70,150,20);
		p2.add(l3);
		
		
		t3= new JTextField();
		t3.setBounds(250,100,100,25);
		p2.add(t3);
		
		
		l4 = new JLabel("Email");
		l4.setFont(new Font("Serif",Font.PLAIN,15));
		l4.setForeground(Color.white);
		l4.setBounds(10,140,150,20);
		p2.add(l4);
		
		
		t4 = new JTextField();
		t4.setBounds(10,170,100,25);
		p2.add(t4);
		
		
		l5 = new JLabel("Phone");
		l5.setFont(new Font("Serif",Font.PLAIN,15));
		l5.setForeground(Color.white);
		l5.setBounds(250,140,150,20);
		p2.add(l5);
		
		
		t5 = new JTextField();
		t5.setBounds(250,170,100,25);
		p2.add(t5);
	
	
		l6 = new JLabel("Zip Code");
		l6.setFont(new Font("Serif",Font.PLAIN,15));
		l6.setForeground(Color.white);
		l6.setBounds(10,220,150,20);
		p2.add(l6);
		
		
		t6 = new JTextField();
		t6.setBounds(10,240,100,25);
		p2.add(t6);
		
		
		l7 = new JLabel("Preferred Contact Method");
		l7.setFont(new Font("Serif",Font.PLAIN,15));
		l7.setForeground(Color.white);
		l7.setBounds(250,220,150,20);
		p2.add(l7);
		
		t7 = new JTextField();
		t7.setBounds(250,240,150,55);
		p2.add(t7);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(20,0,100,60);
		comboBox.addItem("Choose One");
        comboBox.addItem("Email Consulation");
        comboBox.addItem("Phone Consulation");
        comboBox.addItem("Virtual Consulation");
		
		t7.add(comboBox);
		
		b1 = new JButton("CONTINUE");
		b1.setFont(new Font("Serif",Font.BOLD,15));
		b1.setForeground(Color.BLACK);
		b1.setBackground(new Color(0x5e5e5e));
		b1.setBounds(80,360,160,30);
		b1.addActionListener(this);
		p2.add(b1);

        b2 = new JButton("Back");
		b2.setFont(new Font("Serif",Font.BOLD,15));
		b2.setForeground(Color.BLACK);
		b2.setBackground(new Color(0xf3e3d3));
		b2.setBounds(300,390,90,40);
		b2.addActionListener(this);
		p2.add(b2);
		
		
		this.add(p1);		
        this.add(p2);		
     		
	   
	   
	   ImageIcon icon = new ImageIcon("images/virtual.png");
				l8 = new JLabel();
				l8.setLayout(null);
				l8.setBounds(0,10,800,600);
				l8.setIcon(icon);
				p2.add(l8);
	
	}
				
	   public void actionPerformed(ActionEvent ae)
		{
			if(ae.getSource()==b1)
			{}
	 else  if(ae.getSource()==b2)
			{
         this.dispose();
		 new Booking();
}
	   
	   
	}

	
	public void Virtual() {}
	
}

	
