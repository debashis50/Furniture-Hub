package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Form extends JFrame implements ActionListener
{
	PaymentOperation po;
	JPanel jp1;
	JLabel l1,l2;
	JRadioButton R1,R2;
	ButtonGroup bg1;
	Font f1;
	JButton jb1;
	
	public Form(/*PaymentOperation po*/)
	{
		//this.po=po;
		super("PAYMENT");
		this.setBounds(200,160,400,500);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo ( null );
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		
		jp1=new JPanel();
		jp1.setBounds(0,0,500,650);
		jp1.setLayout(null);
		
		f1=new Font("Arial",Font.BOLD,18);
		l1= new JLabel("Select Option:");
		l1.setBounds(30, 60, 160, 30);
		l1.setFont(f1);
		jp1.add(l1);
		
		R1 = new JRadioButton("Bank Payment");
		R1.setBounds(60, 100, 200, 30);
		R1.setFont(f1);
		jp1.add(R1);
		
		R2 = new JRadioButton("Mobile Banking Payment");
		R2.setBounds(60, 130, 280, 30);
		R2.setFont(f1);
		jp1.add(R2);
		
		jb1=new JButton("SELECT");
		jb1.setBounds(130,190,100,40);
		jb1.addActionListener(this);
		jp1.add(jb1);
		
		bg1 = new ButtonGroup();
		bg1.add(R1);
		bg1.add(R2);
		
		

		this.add(jp1);
	}
	
	public void actionPerformed(ActionEvent ae)
	{
			if(R1.isSelected()){
				dispose();
				Bank b=new Bank();
				b.setVisible(true);
			}
			else if(R2.isSelected()){
				dispose();
				MobileBankingApp f3=new MobileBankingApp();
				f3.setVisible(true);
			}
			else{
				
			}
			
	}
	
	
}

