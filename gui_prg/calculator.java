package gui_prg;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
public class calculator implements ActionListener 
{
	JFrame frm;
	Image img;
	Color col;
	JLabel l1,l2,l3,l4,l5;
	JTextField t1,t2,t3;
	JButton b1,b2,b3,b4,b5,b6;
	Font fi;
	public void setObj()
	{
		fi=new Font("Arial", Font.BOLD, 24);
		img=Toolkit.getDefaultToolkit().getImage("calculator_icon.png");
		frm=new JFrame("CALCULATOR");
		frm.setIconImage(img);
		l1=new JLabel("Calculator");
		l1.setFont(fi);
		l1.setForeground(Color.blue);
		//l1.setOpaque(true);
		//l1.setBackground(Color.blue);
		fi=new Font("Arial", Font.BOLD, 18);
		l2=new JLabel("First Number :");
		
		l3=new JLabel("Second Number :");
		l4=new JLabel("Answer :");
		l2.setFont(fi);
		l3.setFont(fi);
		l4.setFont(fi);
		l2.setForeground(Color.black);
		l3.setForeground(Color.black);
		l4.setForeground(Color.black);
		t1=new JTextField(10);
		t2=new JTextField(10);
		t3=new JTextField(10);
		t3.setEditable(false);
		b1=new JButton("New");
		b2=new JButton("+");
		b3=new JButton("-");
		b4=new JButton("*");
		b5=new JButton("/");
		b6=new JButton("Exit");
		
		
		JFrame.setDefaultLookAndFeelDecorated(true);
		
		frm.setSize(600, 450);
		frm.setLayout(null);
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frm.setResizable(false);
		frm.setLocationRelativeTo(frm);
		frm.add(l1);
		frm.add(l2);
		frm.add(t1);
		frm.add(l3);
		frm.add(t2);
		frm.add(l4);
		frm.add(t3);
		frm.add(b1);
		frm.add(b2);
		frm.add(b3);
		frm.add(b4);
		frm.add(b5);
		frm.add(b6);
		frm.getContentPane().setBackground(Color.CYAN);
		l1.setBounds(240, 30, 120, 30);
		l2.setBounds(100, 100, 160, 30);
		l3.setBounds(100, 150, 160, 30);
		l4.setBounds(100, 200, 100, 30);
		
		t1.setBounds(260, 100, 100, 30);
		t2.setBounds(260, 150, 100, 30);
		t3.setBounds(260, 200, 100, 30);
		
		b1.setBounds(50, 320, 80, 30);
		b2.setBounds(150, 320, 50, 30);
		b3.setBounds(220, 320, 50, 30);
		b4.setBounds(300, 320, 50, 30);
		b5.setBounds(390, 320, 50, 30);
		b6.setBounds(480, 320, 80, 30);
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
		b6.addActionListener(this);
		b6.setBackground(Color.yellow);
		
		frm.setVisible(true);
		return;
	}
	public void clrTxt()
	{
		t1.setText("");
		t2.setText("");
		t3.setText("");
		t1.requestFocus();
		return;
	}
	public void addNum()
	{
		int a,b,c;
		try
		{
		String a1 = t1.getText();
		String a2 = t2.getText();
		a=Integer.parseInt(a1);
		b=Integer.parseInt(a2);
		c=a+b;
		t3.setText(Integer.toString(c));
		}
		catch(Exception e1)
		{
			JOptionPane.showMessageDialog(frm, "Invalid input");
			clrTxt();
		}
	}
	public void SubNum()
	{
		int a,b,c;
		try
		{
		String a1 = t1.getText();
		String a2 = t2.getText();
		a=Integer.parseInt(a1);
		b=Integer.parseInt(a2);
		c=a-b;
		t3.setText(Integer.toString(c));
		}
		catch(Exception e1)
		{
			JOptionPane.showMessageDialog(frm, "Invalid input");
			clrTxt();
		}
	}
	public void MulNum()
	{
		int a,b,c;
		try
		{
		String a1 = t1.getText();
		String a2 = t2.getText();
		a=Integer.parseInt(a1);
		b=Integer.parseInt(a2);
		c=a*b;
		t3.setText(Integer.toString(c));
		}
		catch(Exception e1)
		{
			JOptionPane.showMessageDialog(frm, "Invalid input");
			clrTxt();
		}
	}
	public void DivNum()
	{
		int a,b,c;
		try
		{
		String a1 = t1.getText();
		String a2 = t2.getText();
		a=Integer.parseInt(a1);
		b=Integer.parseInt(a2);
		c=a/b;
		t3.setText(Integer.toString(c));
		}
		catch(Exception e1)
		{
			JOptionPane.showMessageDialog(frm, "Invalid input");
			clrTxt();
		}
	}
	
	public static void main(String[] args) 
	{
	
		calculator cp=new calculator();
		cp.setObj();
	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b1)
		{
			clrTxt();
		}
		
		if(e.getSource()==b2)
		{
			addNum();
			
		}
		if(e.getSource()==b3) {
			SubNum();
		}
		if(e.getSource()==b4) {
			MulNum();
		}
		if(e.getSource()==b5) {
			DivNum();
		}
		if(e.getSource()==b6)
		{
			frm.dispose();
		}
	}
}
