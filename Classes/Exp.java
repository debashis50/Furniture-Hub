package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Exp extends JFrame implements ActionListener{

	JLabel l1, l2, l3,l4,l5, l6,l7,l8,l9,l10, l11, l12;
	JButton b1, b2, b3,b4,b5,b6,b7, b8, b9, b10, b11, b12, b13;
	JPanel p1;
	 JPanel p2;
	 
	 Image icon13 = new ImageIcon("images/Back2.jpg").getImage();
	 Image icon12 = new ImageIcon("images/Back1.jpg").getImage();
	Image icon14 = new ImageIcon("images/Back3.jpg").getImage();
	Image icon15 = new ImageIcon("images/build.png").getImage();
	Image icon16 = new ImageIcon("images/SofaBrown.png").getImage();
	Image icon17 = new ImageIcon("images/SofaPeach.png").getImage();
	Image icon18 = new ImageIcon("images/SofaBlack.png").getImage();
	Image icon19 = new ImageIcon("images/BedBrown.png").getImage();
	Image icon20 = new ImageIcon("images/BedPeach.png").getImage();
	Image icon21 = new ImageIcon("images/BedBlack.png").getImage();
	Image icon22 = new ImageIcon("images/ArtBrown.png").getImage();
	Image icon23 = new ImageIcon("images/ArtPeach.png").getImage();
	Image icon24 = new ImageIcon("images/ArtBlack.png").getImage();
	
	
	public Exp() {
		this.setTitle("Furniture Hub");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(600,500);
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		this.setLocationRelativeTo ( null );
		getContentPane().setBackground(new Color(246,243,240));
		this.setLayout(new BorderLayout());
		
		p1 = new JPanel();
		p1.setBackground(new Color(246,243,240));
		p1.setLayout(null);
		p1.setBounds(0,0,195,500);
		
		
		p2 = new JPanel();
		p2.setBackground(new Color(0x493829));
		p2.setPreferredSize(new Dimension(600,500));
		p2.setLayout(null);
		p2.setBounds(200,0,400,500);
	
		
		l1 = new JLabel("Wall");
		l1.setFont(new Font("Corbel",Font.PLAIN,15));
		l1.setForeground(new Color(0x404824));
		l1.setLayout(null);
		l1.setBounds(20,10,50,15);
		p1.add(l1);
		
		 ImageIcon icon = new ImageIcon("images/Wallb.jpg");
		b1 = new JButton(icon);
		p1.setLayout(null);
		b1.setBounds(20,32,50,50);
		b1.addActionListener(this);
		
		
		 ImageIcon icon1 = new ImageIcon("images/Wall2.jpg");
		b2 = new JButton(icon1);
		p1.setLayout(null);
		b2.setBounds(75,32,50,50);
		b2.addActionListener(this);
		
		
		 ImageIcon icon2 = new ImageIcon("images/Wall3.jpg");
			b3 = new JButton(icon2);
			p1.setLayout(null);
			b3.setBounds(130,32,50,50);
			b3.addActionListener(this);
			
			
			l1 = new JLabel("Sofa");
			l1.setFont(new Font("Corbel",Font.PLAIN,15));
			l1.setForeground(new Color(0x404824));
			l1.setLayout(null);
			l1.setBounds(20,96,50,15);
			p1.add(l1);
			
			ImageIcon icon3 = new ImageIcon("images/Sofa1.jpg");
			b4 = new JButton(icon3);
			p1.setLayout(null);
			b4.setBounds(20,120,50,50);
			b4.addActionListener(this);
			
			
			 ImageIcon icon4 = new ImageIcon("images/Sofa2.jpg");
				b5 = new JButton(icon4);
				p1.setLayout(null);
				b5.setBounds(75,120,50,50);
				b5.addActionListener(this);
				
				
				 ImageIcon icon5 = new ImageIcon("images/Sofa3.png");
					b6 = new JButton(icon5);
					p1.setLayout(null);
					b6.setBounds(130,120,50,50);
					b6.addActionListener(this);
					
					
					l3 = new JLabel("Bed");
					l3.setFont(new Font("Corbel",Font.PLAIN,15));
					l3.setForeground(new Color(0xFFFFFF));
					l3.setLayout(null);
					l3.setBounds(20,195,50,15);
					p1.add(l3);	
					
					ImageIcon icon6 = new ImageIcon("images/Bed11.jpg");
					b7 = new JButton(icon6);
					p1.setLayout(null);
					b7.setBounds(20,210,50,50);
					b7.addActionListener(this);
				
					
					 ImageIcon icon7 = new ImageIcon("images/Bed2.jpg");
						b8 = new JButton(icon7);
						p1.setLayout(null);
						b8.setBounds(75,210,50,50);
						b8.addActionListener(this);
						
				
				ImageIcon icon8 = new ImageIcon("images/Bed3.jpg");
				b9 = new JButton(icon8);
				p1.setLayout(null);
				b9.setBounds(130,210,50,50);
				b9.addActionListener(this);
				
				
				l4 = new JLabel("Accessories");
				l4.setFont(new Font("Corbel",Font.PLAIN,15));
				l4.setForeground(new Color(0xFFFFFF));
				l4.setLayout(null);
				l4.setBounds(20,255,150,15);
				p1.add(l4);	
				
				ImageIcon icon9 = new ImageIcon("images/A1.png");
				b10 = new JButton(icon9);
				p1.setLayout(null);
				b10.setBounds(20,285,50,50);
				b10.addActionListener(this);
				
				
				ImageIcon icon10 = new ImageIcon("images/A2.jpg");
				b11 = new JButton(icon10);
				p1.setLayout(null);
				b11.setBounds(75,285,50,50);
				b11.addActionListener(this);
				
				
				ImageIcon icon11 = new ImageIcon("images/A3.jpg");
				b12 = new JButton(icon11);
				p1.setLayout(null);
				b12.setBounds(130,285,50,50);
				b12.addActionListener(this);
				
				b13 = new JButton("Back home ");
				b13.setFont(new Font("Corbel Light",Font.PLAIN,15));
				b13.setBackground(new Color(0x595541));
				b13.setForeground(new Color(0xEDDDD4));
				b13.setLayout(null);
				b13.setBounds(0,410,140,55);
				b13.setFocusPainted(false);
				b13.addActionListener(this);
				p1.add(b13);
				
				
				
				p1.add(b1);
				p1.add(b2);
				p1.add(b3);
				p1.add(b4);
				p1.add(b5);
				p1.add(b6);
				p1.add(b7);
				p1.add(b8);
				p1.add(b9);
				p1.add(b10);
				p1.add(b11);
				p1.add(b12);
				this.add(p1);
				this.add(p2);
				this.setVisible(true);
	}
	boolean Back1=false;
	boolean Back2=false;
	boolean Back3=false;
	boolean SofaBrown=false;
	boolean SofaPeach=false;
	boolean SofaBlack=false;
	boolean BedBrown=false;
	boolean BedPeach=false;
	boolean BedBlack=false;
	boolean ArtBrown= false;
	boolean ArtPeach= false;
	boolean ArtBlack= false;
	
	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;
		g2D.drawImage(icon15,200,0,null);
		if (Back1)
			g2D.drawImage(icon12,200,0,null);
		if (Back2)
			g2D.drawImage(icon13,200,0,null);
		if (Back3)
			g2D.drawImage(icon14,200,0,null);
		if (SofaBrown)
			g2D.drawImage(icon16,200,290,null);
		if (SofaPeach)
			g2D.drawImage(icon17,200,270,null);	
		if (SofaBlack)
			g2D.drawImage(icon18,195,270,null);	
		if (BedBrown)
			g2D.drawImage(icon19,195,220,null);	
		if (BedPeach)
			g2D.drawImage(icon20,220,220,null);	
		if (BedBlack)
			g2D.drawImage(icon21,200,180,null);	
		if (ArtBrown)
			g2D.drawImage(icon22,220,50,null);
		if (ArtPeach)
			g2D.drawImage(icon23,250,0,null);	
		if (ArtBlack)
			g2D.drawImage(icon24,250,10,null);	
		
	}


public void actionPerformed(ActionEvent e) {
	if(e.getSource()==b1)
	{
		Back1 = true;
		Back2 = false;
		Back3 = false;
		repaint();
		
		}
	else if(e.getSource()==b2)
	{
		Back1 = false;
		Back2 =true;
		Back3 =false;
		
		repaint();
		
	}
	else if(e.getSource()==b3)
	{
		Back1 = false;
		Back2 =false;
		Back3 = true;
		repaint();
		
	}
	else if(e.getSource()==b4)
	{
		BedBrown=false;
		SofaBrown=true;
		SofaPeach =false;
		SofaBlack= false;
		BedPeach=false;
		BedBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b5)
	{
		BedBrown=false;
		SofaBrown =false;
		SofaPeach=true;
		SofaBlack=false;
		BedPeach=false;
		BedBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b6)
	{
		SofaBrown =false;
		SofaPeach=false;
		SofaBlack=true;
		BedBrown=false;
		BedPeach=false;
		BedBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b7)
	{   SofaBrown =false;
		SofaPeach=false;
		SofaBlack=false;
		BedBrown=true;
		BedPeach=false;
		BedBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b8)
	{   SofaBrown =false;
		SofaPeach=false;
		SofaBlack=false;
		BedBrown=false;
		BedPeach=true;
		BedBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b9)
	{   SofaBrown =false;
		SofaPeach=false;
		SofaBlack=false;
		BedBrown=false;
		BedPeach=false;
		BedBlack=true;
		repaint();
		
	}
	else if(e.getSource()==b10)
	{  ArtBrown=true;
	   ArtPeach=false;
	   ArtBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b11)
	{  ArtBrown=false;
	   ArtPeach=true;
	   ArtBlack=false;
		repaint();
		
	}
	else if(e.getSource()==b12)
	{  ArtBrown=false;
	   ArtPeach=false;
	   ArtBlack=true;
		repaint();
		
	}
	else if(e.getSource()==b13)
	{ 
		new Home();
		this.dispose();
	}
	}
}