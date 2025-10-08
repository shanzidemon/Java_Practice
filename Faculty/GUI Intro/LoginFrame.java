import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.*;
import java.awt.event.*;


public class LoginFrame extends JFrame implements ActionListener{
	
	JLabel output = new JLabel("");
	JButton btnReg;
	JButton btnLogin;
	public LoginFrame(){
		setSize(800,450);//w,h in pixel
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocation(250,100);//to start the frame in defined position
		
		
		setLayout(null);
		
		Font font15P = new Font("Cambria",Font.PLAIN,15);
		Font font15B = new Font("Cambria",Font.BOLD,15);
		Font font15I = new Font("Cambria",Font.ITALIC,15);
		
		
		JLabel lb1 = new JLabel("Login Page");
		lb1.setBounds(330,0,100,20);//x,y,w,h
		lb1.setFont(font15B);
		add(lb1);
		
		JLabel lb2 = new JLabel();
		lb2.setText("Another Label");
		
		JLabel lbUname = new JLabel("Username");
		lbUname.setBounds(270,50,90,20);
		lbUname.setFont(font15B);
		add(lbUname);
		
		JTextField txtUname = new JTextField();
		txtUname.setBounds(370,50,120,30);
		txtUname.setFont(font15B);
		add(txtUname);
		
		JLabel lbEmail = new JLabel("Email");
		lbEmail.setBounds(270,90,90,20);
		lbEmail.setFont(font15B);
		add(lbEmail);
		
		JTextField txtEmail = new JTextField();
		txtEmail.setBounds(370,90,120,30);
		txtEmail.setFont(font15B);
		txtEmail.setBackground(Color.BLACK);
		txtEmail.setForeground(Color.WHITE);
		add(txtEmail);
		
		btnLogin = new JButton("Login");
		btnLogin.setBounds(450,130,120,30);
		btnLogin.setFont(font15I);
		btnLogin.addActionListener(this);
		add(btnLogin);
		
		btnReg = new JButton("Register");
		btnReg.setBounds(300,130,120,30);
		btnReg.setFont(font15I);
		btnReg.addActionListener(this);
		add(btnReg);
		
		output.setBounds(0,0,120,30);
		output.setFont(font15B);
		add(output);
		
		
		setVisible(true);//this must be the last line in constructor
		
		
	}
	
	public void actionPerformed(ActionEvent event){
		if(event.getSource()==btnLogin){
			output.setText("Login Clicked");
			System.out.println("Login Clicked");
		}
		else if(event.getSource()==btnReg){
			output.setText("Registration Clicked");
			System.out.println("Registration Clicked");
		}
		
		
	}
	
}