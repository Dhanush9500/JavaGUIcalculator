package gui_prg;
		import java.awt.Button;
		import java.awt.Color;
		import java.awt.GraphicsEnvironment;
		import java.awt.Image;
		import java.awt.Rectangle;
		import java.awt.Toolkit;
		import javax.swing.JFrame;
		public class FullScreen  
		{
			JFrame frm;
			Image img;
			Color col;
			Button btn1,btn2;
			int w,h;
			public void setObj()
			{
				
				GraphicsEnvironment gs=GraphicsEnvironment.getLocalGraphicsEnvironment();
				Rectangle si = gs.getMaximumWindowBounds();
				//System.out.println(si.width);
				//System.out.println(si.height);
				w=si.width;
				h=si.height;
				img=Toolkit.getDefaultToolkit().getImage("pic3.png");
				JFrame.setDefaultLookAndFeelDecorated(true);
				frm=new JFrame("Welcome to Our Program...");
				frm.setSize(w,h);
				frm.setLayout(null);
				frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frm.setIconImage(img);
				frm.setVisible(true);
				return;
			}
			public static void main(String[] args) 
			{
			
				FullScreen cp=new FullScreen();
				cp.setObj();
				 
			}

	}

