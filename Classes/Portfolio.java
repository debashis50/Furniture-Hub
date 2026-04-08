package Classes;
import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Portfolio extends JFrame implements ActionListener {

	
	JLabel l1, l2, l3,l4,l5, l6,l7,l8,l9;
	JButton b1;
	JPanel p1,p2, p3;
	
	public Portfolio() {
		this.setTitle("Furniture Hub");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(600,500);
		ImageIcon image =new ImageIcon("images/logo.png");
		this.setIconImage(image.getImage());
		this.setLocationRelativeTo ( null );
		getContentPane().setBackground(Color.white);
		this.setLayout(new BorderLayout());
	
		//Main panel
		p1 = new JPanel();
		p1.setBackground(new Color(0x493829));
		p1.setPreferredSize(new Dimension(600,1000));
		p1.setLayout(new BorderLayout());
		this.add(p1,BorderLayout.NORTH);
		
		//Content Panel.1
		p2 = new JPanel();
		p2.setBackground(new Color(0x493829));
		p2.setPreferredSize(new Dimension(600,1000));
		p2.setLayout(null);
		p2.setBounds(0,0,600,1000);
		p1.add(p2);
		
		b1 = new JButton("Return Home");
		b1.setFont(new Font("Corbel Light",Font.PLAIN,15));
		b1.setBackground(new Color(0x595541));
		b1.setForeground(new Color(0xEDDDD4));
		b1.setLayout(null);
		b1.setFocusPainted(false);
		b1.setBounds(420,0,140,55);
		b1.addActionListener(this);
		p2.add(b1);
		
				
		ImageIcon icon = new ImageIcon("images/port4.jpg");
		l1 = new JLabel();
		l1.setLayout(null);
		l1.setBounds(0,0,260,500);
		l1.setIcon(icon);
		p2.add(l1);
		
		ImageIcon icon1 = new ImageIcon("images/port5.jpg");
		l2 = new JLabel();
		l2.setLayout(null);
		l2.setBounds(265,05,330,270);
		l2.setIcon(icon1);
		p2.add(l2);
		
		ImageIcon icon2 = new ImageIcon("images/port6.jpg");
		l3 = new JLabel();
		l3.setLayout(null);
		l3.setBounds(265,280,330,220);
		l3.setIcon(icon2);
		p2.add(l3);
		
		
		ImageIcon icon3 = new ImageIcon("images/port7.jpg");
		l4 = new JLabel();
		l4.setLayout(null);
		l4.setBounds(265,600,330,220);
		l4.setIcon(icon3);
		p2.add(l4);
		
		
		JPanel newPanel = new JPanel();
		newPanel.setBackground(new Color(0x493829));
		newPanel.add(p2);
		newPanel.setPreferredSize(new Dimension(600,1000));
		//newPanel.add(p3);
		JScrollPane pane = new JScrollPane(newPanel);
		pane.getVerticalScrollBar().setBackground(new Color(0x493829));
		pane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
		    protected void configureScrollBarColors() {
		        this.thumbColor = new Color(0xA9A18C);
		    }
		});
		p1.add(pane);
		
		this.setVisible(true);
		
		
		
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b1)
		{
			new Home();
			this.dispose();
			
			
		}
	}
}
