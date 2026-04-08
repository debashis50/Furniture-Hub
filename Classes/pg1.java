package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class pg1 extends JFrame implements ActionListener
{
	JPanel p1,p2;
	JLabel l1;
	JButton b1,b2;
	public pg1(String username)
	{
		super("Login");
		this.setLayout(null); 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        ImageIcon image =new ImageIcon("images/logo.png");
        this.setIconImage(image.getImage());
        this.setLocationRelativeTo ( null );
        this.setSize(900, 700);
		
		p1 = new JPanel();
		p1.setSize(new Dimension(900,900));
		p1.setBackground(new Color(0x6a301a));
		p1.setLayout(null);
		
		p2 = new JPanel();
		p2.setBounds(0,100,900,500);
		p2.setBackground(Color.white);
		p2.setLayout(null);
		p1.add(p2);
		
		
		l1 = new JLabel("Username is "+username);
		l1.setFont(new Font("Arial",Font.BOLD,25));
		l1.setBounds(250,10,700,50);
		l1.setForeground(Color.red);
		p2.add(l1);
		
		b1 = new JButton("BACK");
		b1.setFont(new Font("Arial", Font.BOLD,23));
		b1.setBounds(250,425,150,50);
		b1.setForeground(Color.white);
		b1.setBackground(Color.red);
		b1.addActionListener(this);
		p2.add(b1);
		
		b2 = new JButton("EXIT");
		b2.setFont(new Font("Arial", Font.BOLD,23));
		b2.setBounds(500,425,150,50);
		b2.setBackground(Color.red);
		b2.setForeground(Color.white);
		b2.addActionListener(this);
		p2.add(b2);
		
		this.add(p1);
	}
	public void actionPerformed(ActionEvent a)
	{
		if(a.getSource()== b1)
		{
			new Login("Username","pass");
		this.dispose();
		}
		else if(a.getSource()== b2 )
		{
			System.exit(0);
		}
	}
}