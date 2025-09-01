package gui_prg;
import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.TextField;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
public class Login_page implements ActionListener,MouseListener
{
	JFrame frm;
	Image img;
	Color col;
	JLabel l1,l2,l3;
	TextField unTxt,pwTxt;
	Button btn1,btn2,btn3;
	JButton sbtn;
	public void setObj()
	{
		sbtn=new JButton("Show");
		
		l1=new JLabel("Login Page");
		l2=new JLabel("User Name :");
		l3=new JLabel("PassWord :");
		 
		unTxt=new TextField(20);
		pwTxt=new TextField(20);
		pwTxt.setEchoChar('*');
		btn1=new Button("Reset");
		btn2=new Button("Sign In");
		btn3=new Button("Sign Out");
		
		img=Toolkit.getDefaultToolkit().getImage("pic.png");
		JFrame.setDefaultLookAndFeelDecorated(true);
		frm=new JFrame("Welcome to Our Login Page...");
		frm.setSize(600, 400);
		frm.setLayout(null);
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.setResizable(false);
		frm.setLocationRelativeTo(frm);
		frm.setIconImage(img);
		frm.add(l1);
		frm.add(l2);
		frm.add(unTxt);
		frm.add(l3);
		frm.add(pwTxt);
		frm.add(sbtn);
		frm.add(btn1);
		frm.add(btn2);
		frm.add(btn3);
		l1.setFont(new Font("Arial", Font.BOLD, 25));
		l2.setFont(new Font("Arial", Font.BOLD, 15));
		l3.setFont(new Font("Arial", Font.BOLD, 15));
		l1.setBounds(200, 25, 300, 40);
		l2.setBounds(130, 80, 100, 40);
		l3.setBounds(130, 120, 80, 40);
		unTxt.setBounds(250, 80, 180, 30);
		pwTxt.setBounds(250, 125, 180, 30);
		btn1.addActionListener(this);
		btn2.addActionListener(this);
		btn3.addActionListener(this);
		sbtn.addMouseListener(this);
		l1.addMouseListener(this);
		frm.addMouseListener(this);
		frm.setVisible(true);
		btn1.setBounds(150, 200, 60, 30);
		btn2.setBounds(250, 200, 60, 30);
		btn3.setBounds(350, 200, 60, 30);
		sbtn.setBounds(450, 125, 80, 30);
		frm.getContentPane().setBackground(new Color(95,244,245));
		btn3.setBackground(new Color(255,253,53));
		btn2.setBackground(new Color(109,250,135));
		btn1.setBackground(new Color(235,85,11));
		return;
	}
	public void clrTxt()
	{
		unTxt.setText("");
		pwTxt.setText("");
		unTxt.requestFocus();
		return;
	}
	public void checkLogin()
	{
		String n,p;
		n=unTxt.getText();
		p=pwTxt.getText();
		if(n.equals("Dhanush") && p.equals("dhanush003"))
		{
			calculator obj=new calculator();
			obj.setObj();
		}
		else
		{
			JOptionPane.showMessageDialog(frm, "Invalid Inputs");
		}
		
	}
	public static void main(String[] args) 
	{
	
		 Login_page cp=new  Login_page();
		cp.setObj();
		 
	}
	@Override
	public void actionPerformed(ActionEvent e) 
	{
	
		if(e.getSource()==btn1)
		{
			clrTxt();
		}
		if(e.getSource()==btn2)
		{
			checkLogin();
		}
		if(e.getSource()==btn3)
		{
			frm.dispose();
		}

		
	}
	@Override
	public void mouseClicked(MouseEvent e) 
	{
		if(e.getSource()==frm)
		{
			JOptionPane.showMessageDialog(frm, "Do not Click");
		}
		
		
	}
	@Override
	public void mouseEntered(MouseEvent e) 
	{
		if(e.getSource()==l1)
		{
			l1.setText("Welcome to our Screen");
		}
		
	}
	@Override
	public void mouseExited(MouseEvent e) 
	{
		if(e.getSource()==l1)
		{
			l1.setText("Login Page");
		}
		
		
	}
	@Override
	public void mousePressed(MouseEvent e) 
	{
		if(e.getSource()==sbtn)
		{
			sbtn.setText("Hide");
			pwTxt.setEchoChar((char)0);
		}
		
	}
	@Override
	public void mouseReleased(MouseEvent e) 
	{
		if(e.getSource()==sbtn)
		{
			sbtn.setText("Show");
			pwTxt.setEchoChar('*');
		}
		
	}
}
