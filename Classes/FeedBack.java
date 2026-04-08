package Classes;
import javax.swing.*;
import java.awt.event.*; 
import java.awt.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 


public class FeedBack extends JFrame implements ActionListener{
	JLabel label;
	JPanel p2;
	FeedBack(){
		
		this.setTitle("Furniture Hub");
         JLabel label = new JLabel();   
		label.setSize(400,150);
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		this.add(label);
		this.setLocationRelativeTo ( null );
		label.setVisible(true);
		
		p2 = new JPanel();
		p2.setSize(new Dimension(600,500));
		p2.setBackground(Color.white);
		p2.setLayout(null);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new FlowLayout());
		JRadioButton GoodButton = new JRadioButton("Good");
		JRadioButton ExcellentButton = new JRadioButton("Excellent");
		JRadioButton AverageButton = new JRadioButton("Average");
		
		this.add(GoodButton);
		this.add(ExcellentButton);
		this.add(AverageButton);
		this.setSize(500,500);
		this.pack();
		this.setVisible(true);
		this.add(p2);
		
	}
	public void actionPerformed(ActionEvent e){
	
	}

}