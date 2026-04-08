package Classes;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.io.*;


class EnterId extends JFrame implements ActionListener
{
	JPanel jp1;
	JLabel l1;
	Font f1;
	JButton jb1;
    JTextField IDField;
	
	public EnterId()
	{
		super("PAYMENT");
		this.setBounds(200,160,400,300);
		this.setLayout(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo ( null );
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		
		jp1=new JPanel();
		jp1.setBounds(0,0,400,300);
		jp1.setLayout(null);
		
		
		f1=new Font("Arial",Font.BOLD,16);
		l1= new JLabel("Enter Your ID:");
		l1.setBounds(30, 50, 160, 30);
		l1.setFont(f1);
		
		IDField=new JTextField();
		IDField.setBounds(175, 50, 160, 30);
		
		jb1=new JButton("Submit");
		jb1.setBounds(280, 100, 90, 35);
		jb1.addActionListener(this);
		
		
		jp1.add(l1);
		jp1.add(jb1);
		jp1.add(IDField);
		
		this.add(jp1);
		
		
	}
	public void actionPerformed(ActionEvent e){
		String ID=IDField.getText();
		int id=Integer.parseInt(ID);
		PaymentOperation po=new PaymentOperation();
		//if(po.search(id)==true)
		//{
			//JOptionPane.showMessageDialog(null,"You have already Paid");
		//}
		//else{
			Form F1=new Form();
		    F1.setVisible(true);
		//}

	}
	
	
}