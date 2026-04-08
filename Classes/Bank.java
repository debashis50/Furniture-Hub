package Classes;
import javax.swing.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;

class Bank extends JFrame implements ActionListener{ 
	JPanel jp1;
	JLabel l1,l2,l3,l4,l5;
	JButton jb1,b;
	JTextField tf1,tf2,tf3;
	Font f1,f2,f3;
	JComboBox c1;
	Color C1;
	
	
	public Bank()
	{
		super("BANK");
		this.setBounds(200,160,400,500);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(null);
		this.setLocationRelativeTo ( null );
		
		C1=new Color(153,153,255);
		
		
		jp1=new JPanel();
		jp1.setBounds(0,0,500,650);
		jp1.setBackground(C1);
		jp1.setLayout(null);
		
		f1=new Font("Arial",Font.BOLD,20);
		f2=new Font("Calibri Light",Font.BOLD,20);
		f3=new Font("Calibri Light",Font.BOLD,19);
		
		l1= new JLabel("Payment");
		l1.setBounds(180, 60, 160, 30);
		l1.setFont(f1);
		jp1.add(l1);
		
		l2=new JLabel("Account No:");
		l2.setBounds(60,100,160,30);
		l2.setFont(f2);
		jp1.add(l2);
		
		tf1=new JTextField();
		tf1.setBounds(170,92,160,30);
		jp1.add(tf1);
		
		l3=new JLabel("Bank :");
		l3.setBounds(85,180,160,30);
		l3.setFont(f2);
		jp1.add(l3);
		
		String[] bank={"Sonali Bank Limited" , "BASIC Bank Limited" , "BRAC Bank Limited" , "Dhaka Bank Limited"};
		c1 = new JComboBox(bank);
		c1.setBounds(170,170,200,30);
		jp1.add(c1);
		
		l4=new JLabel("Passward :");
		l4.setBounds(27,140,160,30);
		l4.setFont(f2);
		jp1.add(l4);

		tf2=new JTextField();
		tf2.setBounds(170,138,150,30);
		jp1.add(tf2);
		
		l5=new JLabel("Your bill is: "/*+bill*/);
		l5.setBounds(40,240,200,30);
		l5.setFont(f3);
		jp1.add(l5);
		
		jb1=new JButton("Pay");
		jb1.setBounds(280,300,80,30);
		jb1.addActionListener(this);
		jp1.add(jb1);
		
		
		b =new JButton("Go Back");
		b.setBounds(40,300,120,30);
		b.addActionListener(this);
		jp1.add(b);
		
		
		
		this.add(jp1);

	}
	
	public void actionPerformed(ActionEvent ae){
		if(ae.getSource()==jb1){
			String acc=tf2.getText();
			String Passward=tf2.getText();
			JOptionPane.showMessageDialog(null,"Payment done");
			dispose();
			//this.setVisible(false);
			Form F1=new Form();
		    F1.setVisible(true);
		}
		else if(ae.getSource()==b)
		{
			dispose();
			Form F1=new Form();
		    F1.setVisible(true);
		}
		else{
			
		}
			
		
		
	}

	
	
}


