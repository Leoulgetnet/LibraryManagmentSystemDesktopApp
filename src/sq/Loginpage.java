package sq;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class Loginpage {

	public JFrame frame;
	private JTextField usernametextfield;
	private JTextField passwordtextfield;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Loginpage window = new Loginpage();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Loginpage() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	//validation
	public boolean validatelogin() {
		
		String username=usernametextfield.getText();
		
		String password=passwordtextfield.getText();
		if(password.equals("")) {
			JOptionPane.showMessageDialog(null, "please Enter Username");
			return false;
		}
		if(password.equals("")) {
			JOptionPane.showMessageDialog(null, "please Enter Password");
			return false;
		}
		
		return true;
	}
	//verify credentials
	public boolean Login() {
String username=usernametextfield.getText();
		
String password=passwordtextfield.getText();
Connection conn = null;
try {
	Class.forName("com.mysql.cj.jdbc.Driver");   
	conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
	PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`users` where name =? and password=?");
pstmt.setString(1,username);
pstmt.setString(2,password);
ResultSet rs=pstmt.executeQuery();
if(rs.next()) {
	JOptionPane.showMessageDialog(null,"Login Successful");
	Homepage home=new Homepage();
	home.frame.setVisible(true);
	frame.dispose();
	
	
}
else {
	JOptionPane.showMessageDialog(null, "Incorrect username and password");
	
}
	
	
}


catch(Exception e){
	e.printStackTrace();
}


		
		
		
		
		
		
		
		
		
		
		
		
		
		return true;
	}
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 1528, 828);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(51, 204, 204));
		panel.setBounds(1010, 0, 360, 749);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Login Page");
		lblNewLabel_2.setBounds(88, 102, 191, 61);
		lblNewLabel_2.setFont(new Font("Sitka Display", Font.PLAIN, 35));
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("Welcome,please login to your account");
		lblNewLabel_2_1.setBounds(35, 147, 315, 61);
		lblNewLabel_2_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		panel.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("username");
		lblNewLabel_2_1_1.setBounds(73, 219, 93, 54);
		lblNewLabel_2_1_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		panel.add(lblNewLabel_2_1_1);
		
		usernametextfield = new JTextField();
		usernametextfield.setBounds(76, 266, 236, 29);
		usernametextfield.setColumns(10);
		panel.add(usernametextfield);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("password");
		lblNewLabel_2_1_1_1.setBounds(78, 307, 93, 54);
		lblNewLabel_2_1_1_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		panel.add(lblNewLabel_2_1_1_1);
		
		passwordtextfield = new JTextField();
		passwordtextfield.setBounds(76, 352, 236, 29);
		passwordtextfield.setColumns(10);
		panel.add(passwordtextfield);
		
		JButton sinupbutton = new JButton("Sign up");
		sinupbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Signuppage s=new Signuppage();
				s.setVisible(true);
				frame.dispose();
			}
		});
		sinupbutton.setBounds(60, 491, 252, 37);
		sinupbutton.setForeground(Color.GRAY);
		sinupbutton.setBackground(Color.WHITE);
		panel.add(sinupbutton);
		
		JButton loginbutton = new JButton("Login");
		loginbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(validatelogin()==true) {
					 Login();
				}
			}
		});
		loginbutton.setBounds(60, 425, 252, 37);
		loginbutton.setForeground(Color.GRAY);
		loginbutton.setBackground(Color.WHITE);
		panel.add(loginbutton);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Secure_50px.png"));
		lblNewLabel_1.setBounds(10, 343, 46, 50);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Account_50px.png"));
		lblNewLabel_3.setBounds(10, 256, 46, 50);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\GECHO\\Downloads\\Argon.jpg"));
		lblNewLabel_4.setBounds(0, 0, 360, 749);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Downloads\\_466d8cfc-a099-42bf-8714-5c782a56d3b8.jpg"));
		lblNewLabel.setBounds(0, 0, 1009, 749);
		frame.getContentPane().add(lblNewLabel);
	}
}
