package Classes;
import javax.swing.*;    
import java.awt.event.*;  
import java.awt.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 

public class designBed extends JFrame implements ActionListener{
		JPanel p1,p2,p3;
		JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13;
		//JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
		JButton b1,b2,b3,b4,b5,b6,b7,b8; 
        //JComboBox comboBox;
		//JScrollPane S1;
		public designBed(){
			
		super("Furniture Hub ");
		
			
		ImageIcon image =new ImageIcon("images/logo.png");
        this.setIconImage(image.getImage());
        getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo ( null );
				
  	 
    	ImageIcon image1 =new ImageIcon("images/bed.png");
    	ImageIcon image2 =new ImageIcon("images/bed1.png");
    	ImageIcon image3 =new ImageIcon("images/bed2.png");
    	ImageIcon image4 =new ImageIcon("images/bed3.png");
    	ImageIcon image5 =new ImageIcon("images/bed4.png");
    	ImageIcon image6 =new ImageIcon("images/bed5.png");
		
		//jp = new JScrollPane();
		//jp.set
		
	
		this.setSize(600,500);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		p1 = new JPanel();
		p1.setSize(new Dimension(100,1000));
		p1.setBackground(Color.white);
		p1.setLayout(null);
		
		p2 = new JPanel();
		p2.setSize(new Dimension(500,0));
		p2.setBackground( new Color(0x5e5e5e));
		p2.setLayout(null);
		
		
		b1 = new JButton(image1);  
	    b1.setBounds(110,10,220, 180);   
        b1.addActionListener(this);	
		
		b2 = new JButton(image2);  
	    b2.setBounds(345,10,220,180);   
        b2.addActionListener(this);	

		b3 = new JButton(image3);  
	    b3.setBounds(110,220,220,180);   
        b3.addActionListener(this);	
		
		b4 = new JButton(image4);  
	    b4.setBounds(345,220,220,180);   
        b4.addActionListener(this);

		b7 = new JButton(image5);  
	    b7.setBounds(110,440,220,180);   
        b7.addActionListener(this);	
		
		b8 = new JButton(image6);  
	    b8.setBounds(345,440,220,180);   
        b8.addActionListener(this);	
		
		b5 = new JButton("Next");  
	    b5.setBounds(450,660,70,40); 
        b5.setBackground(new Color(0x744c24));
		b5.setForeground(new Color(0xf3e3d3));		
        b5.addActionListener(this);	
		
		b6 = new JButton("BACK");  
	    b6.setBounds(230,660,70,40); 
        b6.setBackground(new Color(0x744c24));
		b6.setForeground(new Color(0xf3e3d3));		
        b6.addActionListener(this);	
		
        l1 = new JLabel("Price:17k");
		l1.setFont(new Font("Serif",Font.PLAIN,10));
		l1.setForeground(Color.white);
		l1.setBounds(110,175,600,40);
		p2.add(l1);
		
		l2 = new JLabel("CODE:A9");
		l2.setFont(new Font("Serif",Font.PLAIN,10));
		l2.setForeground(Color.white);
		l2.setBounds(110,190,600,40);
		p2.add(l2);
		
		l3 = new JLabel("Price:30k");
		l3.setFont(new Font("Serif",Font.PLAIN,10));
		l3.setForeground(Color.white);
		l3.setBounds(345,175,600,40);
		p2.add(l3);
		
		l4 = new JLabel("CODE:A10");
		l4.setFont(new Font("Serif",Font.PLAIN,10));
		l4.setForeground(Color.white);
		l4.setBounds(345,190,600,40);
		p2.add(l4);
		
		l5= new JLabel("Price:20k");
		l5.setFont(new Font("Serif",Font.PLAIN,10));
		l5.setForeground(Color.white);
		l5.setBounds(110,395,600,40);
		p2.add(l5);
		
		l6= new JLabel("CODE:A11");
		l6.setFont(new Font("Serif",Font.PLAIN,10));
		l6.setForeground(Color.white);
		l6.setBounds(110,410,600,40);
		p2.add(l6);
		
		l6= new JLabel("Price:25k");
		l6.setFont(new Font("Serif",Font.PLAIN,10));
		l6.setForeground(Color.white);
		l6.setBounds(345,395,600,40);
		p2.add(l6);
		
		l7= new JLabel("CODE:A12");
		l7.setFont(new Font("Serif",Font.PLAIN,10));
		l7.setForeground(Color.white);
		l7.setBounds(345,410,600,40);
		p2.add(l7);
		
		l11 = new JLabel("Price:50k");
		l11.setFont(new Font("Serif",Font.PLAIN,10));
		l11.setForeground(Color.white);
		l11.setBounds(110,615,600,40);
		p2.add(l11);
		
		l10 = new JLabel("CODE:A13");
		l10.setFont(new Font("Serif",Font.PLAIN,10));
		l10.setForeground(Color.white);
		l10.setBounds(110,630,600,40);
		p2.add(l10);
		
		l12 = new JLabel("Price:27k");
		l12.setFont(new Font("Serif",Font.PLAIN,10));
		l12.setForeground(Color.white);
		l12.setBounds(345,615,600,40);
		p2.add(l12);
		
		l13 = new JLabel("CODE:A14");
		l13.setFont(new Font("Serif",Font.PLAIN,10));
		l13.setForeground(Color.white);
		l13.setBounds(345,630,600,40);
		p2.add(l13);
		
		this.add(p1);
		this.add(p2);
		p2.add(b1);
		p2.add(b2);
		p2.add(b3);
		p2.add(b4);
		p2.add(b5);
		p2.add(b6);
		p2.add(b7);
		p2.add(b8);
		//p3.setIconImage(icon.getImage());
	b5.addActionListener(this);
	this.setVisible(true);

	}
		
		public void actionPerformed(ActionEvent e){
			 if(e.getSource() == b1)
		{
		}
	else if (e.getSource() == b2)
	{
		
	}else if (e.getSource() == b3)
	{
		
	}else if (e.getSource() == b4)
	{
		
	}else if (e.getSource() == b5)
	{
		
	}else if (e.getSource() == b7)
	{}
     else if (e.getSource() == b7)
	{}
	
	else if (e.getSource() == b6)
	{
           furniture n = new furniture();				
				this.dispose();
	}
	
	}
}

		
		
