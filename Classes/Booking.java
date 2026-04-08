package Classes;

import javax.swing.*;
import java.awt.event.*; 
import java.awt.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 

public class Booking extends JFrame implements ActionListener{


	
	JLabel l1;
	JButton b1, b2, b3,b4;
	JPanel p1;

	public Booking() { 
		ImageIcon icon = new ImageIcon("images/logo.png");
		ImageIcon img = new ImageIcon("images/Picture1.PNG");
	
		this.setTitle("Furniture Hub");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(720,720);
		this.setLocationRelativeTo ( null );
		this.setLayout(new BorderLayout());
		

		this.setIconImage(icon.getImage());
		
		p1 = new JPanel();
		p1.setPreferredSize(new Dimension(720,720));
		p1.setLayout(new BorderLayout());
		p1.setOpaque(false);
		p1.setBorder(BorderFactory.createLineBorder(Color.black));
		this.add(p1,BorderLayout.NORTH);
				
		b1 = new JButton("Book Now");  
		b1.setBounds(120,400,100,30);   
		b1.addActionListener(this);	
		b1.setBackground(new Color(0x744c24));
		b1.setForeground(new Color(0xf3e3d3));	
	 
		b2 = new JButton("Book Now");    
		b2.setBounds(500,400,100,30);  
		b2.addActionListener(this);
        b2.setBackground(new Color(0x744c24));
		b2.setForeground(new Color(0xf3e3d3));		
			

		b3 = new JButton("Book Now");    
		b3.setBounds(310,610,100,30);
		b3.setBackground(new Color(0x744c24));
		b3.setForeground(new Color(0xf3e3d3));	
		b3.addActionListener(this);
		
		b4 = new JButton("Back");  
		b4.setBounds(20,620,90,30); 
        b4.setBackground(new Color(0x744c24));
		b4.setForeground(new Color(0xf3e3d3));			
		b4.addActionListener(this);	
	
		l1 = new JLabel();
		l1.setLayout(null);
		l1.setBounds(0,0,720,720);
		l1.setIcon(icon);
		l1 = new JLabel ("",img,JLabel.CENTER);
		l1.setBounds(0,0,720,720);
		
		
		
		p1.add(b1);
		p1.add(b2);
		p1.add(b3);
		p1.add(b4);
        p1.add(l1);
		
		this.setVisible(true);
	
	}
	
		public void actionPerformed(ActionEvent e) {
		
		//p.setVisible(false);
		
        if(e.getSource() == b1)
		{
			JOptionPane.showMessageDialog(null, "You have selected In-Home");	
			this.dispose();
			new InHomeB();
			
		}
		if(e.getSource() == b2)
		{
			JOptionPane.showMessageDialog(null, "You have selected In-Store");	
			this.dispose();
			new Store();
			
		}
		
		if (e.getSource() == b3)
		{
			JOptionPane.showMessageDialog(null, "You have selected Virtual");
			this.dispose();
             new Virtual();
 }
 
        else if (e.getSource() == b4)
		{
			this.dispose();
            new Home();
 }

		}
}
