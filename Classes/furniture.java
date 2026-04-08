package Classes;
import javax.swing.*;    
import java.awt.event.*;  
import java.awt.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 

public class furniture extends JFrame implements ActionListener{
		JPanel p1,p2,p3;
		JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
		//JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
		JButton b1,b2,b3,b4,b5,b6,b7; 
        //JComboBox comboBox;
		JScrollPane jp;
		
     //default constructor
		public furniture(){
    // constructor of the JFrame class with the title "Furniture Hub"
		super("Furniture Hub");
		
			
		ImageIcon image =new ImageIcon("images/logo.png");
        this.setIconImage(image.getImage());
        this.setResizable(false);
        getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo ( null );
		
				

		this.setSize(600,500);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
  // Initialize and set properties for panels (p1, p2, p3)

		p1 = new JPanel();
		p1.setSize(new Dimension(20,500));
		p1.setBackground(new Color(0x8e5431));
		p1.setLayout(null);
		
		
		p2 = new JPanel();
		p2.setSize(new Dimension(300,0));
		//p2.setBackground( new Color(0x5e5e5e));
		p2.setLayout(null);
		
		
		p3= new JPanel();
		p3.setSize(new Dimension(600,20));
		p3.setBackground(new Color(0x8e5431));
		p3.setLayout(null);
        
	// Initialize and set properties for buttons (b1 to b7)
		b1 = new JButton("choose your bed ");  
	    b1.setBounds(110,25,150, 80);
		b1.setBackground(new Color(0x546a2e));
		b1.setForeground(Color.white);
        b1.addActionListener(this);	
		
		b2 = new JButton("choose your Sofa");  
	    b2.setBounds(280,25,150,80); 
        b2.setBackground(new Color(0x6a301a));
		b2.setForeground(Color.white);		
        b2.addActionListener(this);	

		b3 = new JButton("Choose your Table");  
	    b3.setBounds(110,120,150,80);  
        b3.setBackground(new Color(0x6a301a));
		b3.setForeground(Color.white);				
        b3.addActionListener(this);	
		
		b4 = new JButton("Choose your Dinning");  
	    b4.setBounds(280,120,150,80);  
        b4.setBackground(new Color(0x546a2e));
		b4.setForeground(Color.white);		
        b4.addActionListener(this);	
		
		b6 = new JButton("Choose your Showcase");  
	    b6.setBounds(110,215,150,80);  
        b6.setBackground(new Color(0x546a2e));
		b6.setForeground(Color.white);		
        b6.addActionListener(this);	
		
		b7 = new JButton("Choose your Door");  
	    b7.setBounds(280,215,150,80);  
        b7.setBackground(new Color(0x6a301a));
		b7.setForeground(Color.white);		
        b7.addActionListener(this);
		
		b5 = new JButton("BACK");  
	    b5.setBounds(450,400,70,40); 
        b5.setBackground(new Color(0x744c24));
		b5.setForeground(new Color(0xf3e3d3));		
        b5.addActionListener(this);	
		
	// Add components to panels and set the visibility of the JFrame	
		this.add(p1);
		this.add(p3);
		this.add(p2);
		p2.add(b1);
		p2.add(b2);
		p2.add(b3);
		p2.add(b4);
		p2.add(b5);
		p2.add(b6);
		p2.add(b7);

		
	b5.addActionListener(this);
	
	ImageIcon icon = new ImageIcon("images/catalouge.png");
				l5 = new JLabel();
				l5.setLayout(null);
				l5.setBounds(20,0,580,500);
				l5.setIcon(icon);
				p2.add(l5);
		this.setVisible(true);
	}
		
		public void actionPerformed(ActionEvent e){
			 if(e.getSource() == b1)
		{
			new designBed();
            
			this.dispose();
		}
	else if (e.getSource() == b2)
	{
		
		new designSofa();
		
		this.dispose();
		
		}
		
	else if (e.getSource() == b3)
	{
				new designTable();
               
				 this.dispose();
		
		
	}
	else if (e.getSource() == b4)
	{
		new designDinning();
        
		 this.dispose();
		
	}
	else if (e.getSource() == b6)
	{
		new designShowcase();
        
		 this.dispose();
	}
	else if (e.getSource() == b7)
	{
		new designDoor();
        
		 this.dispose();
	}
	else if (e.getSource() == b5)
	{
this.dispose();
new Home();
	}
	
	}
		
}
		
		