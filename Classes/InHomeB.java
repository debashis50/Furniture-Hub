package Classes;
import javax.swing.*;
import java.awt.event.*; 
import javax.swing.Icon;
import javax.swing.JLabel;

import Interfaces.IInHomeOBperation;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.*;
	
		
public class InHomeB extends JFrame implements ActionListener,IInHomeOBperation{
		JPanel p1,p2,p3;
		JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10;
		JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
		JButton b1,b2; 
        JComboBox comboBox;
			
		public InHomeB(){
					
		super("Furniture Hub");
		this.setSize(1000,570);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		this.setResizable(false);
		
		ImageIcon image =new ImageIcon("images/logo.png");
        this.setIconImage(image.getImage());
        getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo ( null );
		
		p1 = new JPanel();
		p1.setSize(new Dimension(1000,20));
		p1.setBackground(new Color(0x383938));
		p1.setLayout(null);
		
		
		p2 = new JPanel();
		p2.setSize(new Dimension(600,100));
		p2.setBackground(Color.white);
		p2.setLayout(null);
		
		
		
		l1 = new JLabel("Provide your contact information:");
		l1.setFont(new Font("Serif",Font.BOLD,30));
		l1.setForeground(Color.white);
		l1.setBounds(10,20,600,40);
		p2.add(l1);
		
		l2 = new JLabel("First Name");
		l2.setFont(new Font("Serif",Font.PLAIN,15));
		l2.setForeground(Color.BLACK);
		l2.setBounds(10,70,150,20);
		p2.add(l2);
		
		t2 = new JTextField();
		t2.setBounds(10,100,100,25);
		p2.add(t2);
		
		l3 = new JLabel("Last Name");
		l3.setFont(new Font("Serif",Font.PLAIN,15));
		l3.setForeground(Color.BLACK);
		l3.setBounds(250,70,150,20);
		p2.add(l3);
		
		t3= new JTextField();
		t3.setBounds(250,100,100,25);
		p2.add(t3);
		
		l4 = new JLabel("Email Address");
		l4.setFont(new Font("Serif",Font.PLAIN,15));
		l4.setForeground(Color.BLACK);
		l4.setBounds(10,140,150,20);
		p2.add(l4);
		
		
		t4 = new JTextField();
		t4.setBounds(10,170,100,25);
		p2.add(t4);
		
		
		l5 = new JLabel("Mobile Phone");
		l5.setFont(new Font("Serif",Font.PLAIN,15));
		l5.setForeground(Color.BLACK);
		l5.setBounds(250,140,150,20);
		p2.add(l5);
		
		
		t5 = new JTextField();
		t5.setBounds(250,170,100,25);
		p2.add(t5);
		
		l6 = new JLabel("Street Address");
		l6.setFont(new Font("Serif",Font.PLAIN,15));
		l6.setForeground(Color.BLACK);
		l6.setBounds(10,210,150,20);
		p2.add(l6);
		
		
		t6 = new JTextField();
		t6.setBounds(10,230,100,25);
		p2.add(t6);
		
		
		l7 = new JLabel("City ");
		l7.setFont(new Font("Serif",Font.PLAIN,15));
		l7.setForeground(Color.BLACK);
		l7.setBounds(250,200,150,20);
		p2.add(l7);
		
		
		t7 = new JTextField();
		t7.setBounds(250,230,100,25);
		p2.add(t7);
		
		
		l8 = new JLabel("House No ");
		l8.setFont(new Font("Serif",Font.PLAIN,15));
		l8.setForeground(Color.BLACK);
		l8.setBounds(10,260,100,25);
		p2.add(l8);
		
		
		t8 = new JTextField();
		t8.setBounds(10,290,100,25);
		p2.add(t8);
		
		
		l9 = new JLabel("Plot No");
		l9.setFont(new Font("Serif",Font.PLAIN,15));
		l9.setForeground(Color.BLACK);
		l9.setBounds(250,260,100,25);
		p2.add(l9);
		
		
		t9 = new JTextField();
		t9.setBounds(250,290,100,25);
		p2.add(t9);

        b1 = new JButton("Back");  
	    b1.setBounds(340,390,85,40);   
		b1.setBackground(new Color(0x485a27));
		b1.setForeground(new Color(0xf3e3d3));		
		b1.addActionListener(this);	

		this.add(p1);		
        this.add(p2);
		p2.add(b1);
		
		ImageIcon icon = new ImageIcon("images/inhome.jpg");
				l10 = new JLabel();
				l10.setLayout(null);
				l10.setBounds(0,10,1000,569);
				l10.setIcon(icon);
				p2.add(l10);
				
				
		}		
		
		
		public void actionPerformed(ActionEvent e){
	 
	 if(e.getSource() == b1){
		this.dispose();
		 new Booking();
	}
	}


	
		public void InHomeB() {}
}