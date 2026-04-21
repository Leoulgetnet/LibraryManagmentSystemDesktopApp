package sq;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.UIManager;
import javax.swing.JTabbedPane;
import java.awt.SystemColor;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Signuppage extends JFrame {

	private JPanel contentPane;
	private JTextField nametextfield;
	private JTextField passtextfield;
	private JTextField emailtextfield;
	private JTextField contacttextfield;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Signuppage frame = new Signuppage();
					//frame.setUndecorated(true);
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
	//sign up details
	public void insertsignupdetails () {
		// Declare the connection variable
	
		//Statement stmt = null;
String name=nametextfield.getText();
String password=passtextfield.getText();
String email=emailtextfield.getText();
String contact=contacttextfield.getText();

Connection conn = null;


		// Try to establish the connection using the driver, url, username and password
		try {
		  // Load the driver class
		  Class.forName("com.mysql.cj.jdbc.Driver");      //  Class.forName("com.mysql.jdbc.Driver");
		  
		  // Get the connection object
		  conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
		  
		  // Check if the connection is not null
		  if (conn != null) {
		
			 
			  PreparedStatement pstmt = conn.prepareStatement("INSERT INTO users (name, password, Email, contact) VALUES (?, ?, ?, ?)");

			// set the parameters using the variables
			pstmt.setString(1, name);
			pstmt.setString(2, password);
			pstmt.setString(3, email);
			pstmt.setString(4, contact);

			
			
int UpdatedRowCount=pstmt.executeUpdate();
if(UpdatedRowCount>0) {
	System.out.println("record inserted successfully");
	JOptionPane.showMessageDialog(this,"Record inserted successfully");
	Loginpage page=new Loginpage();
page.frame.setVisible(true);
dispose();

}
			
else {
	JOptionPane.showMessageDialog(this,"Record insertion failture");
}
						// close the PreparedStatement
			pstmt.close();
			 
			 
	//	JOptionPane.showMessageDialog(this,"Record inserted successfully");
			 
			  
		
		//  System.out.println("Connection established successfully");
		    
		 
		  }
		  
		// Catch any exceptions that may occur
		} catch (ClassNotFoundException e) {
		  // Handle the exception for the driver class not found
		  e.printStackTrace();
		} catch (SQLException e) {
		  // Handle the exception for the SQL errors
		  e.printStackTrace();
		} finally {
		  // Close the connection in the finally block
		  try {
		    // Check if the connection is not null
		    if (conn != null) {
		      // Close the connection
		      conn.close();
		    }
		  } catch (SQLException e) {
		    // Handle the exception for closing the connection
		    e.printStackTrace();
		  }
		}}
	//validate sign up
public boolean validatesignup() {
	String name=nametextfield.getText();
	String password=passtextfield.getText();
	String email=emailtextfield.getText();
	String contact=contacttextfield.getText();
	if(name.equals("")) {
		JOptionPane.showMessageDialog(this,"please enter username");
		return false;
	}
	if(password.equals("")) {
		JOptionPane.showMessageDialog(this,"please enter password");
		return false;
	}
	if(email.equals("")||!email.matches("^.+@.+\\..+$")) {
		JOptionPane.showMessageDialog(this,"please enter valid email address");
		return false;
	}
	if(contact.equals("")) {
		JOptionPane.showMessageDialog(this,"please enter Contact number");
		return false;
	}
	
	
	
	return true;
	
}


//checks dublicate user
public boolean checkdublication() {
	String name=nametextfield.getText();
	boolean isExist=false;
	Connection conn = null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");   
		conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
		PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`users` where name =?");
		pstmt.setString(1,name);
		
		ResultSet rs=pstmt.executeQuery();
		if(rs.next()) {   //rs.next() means if the data is already existed
			isExist=true;
			
		}
		else {
			isExist=false;
		}	
	}
	
	
	catch(Exception e){
		e.printStackTrace();
	}
	
	
	
	return isExist;
	
}



	
	public Signuppage() {
		
		setBounds(100, 100, 450, 300);
		setSize(1523,828);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 990, 830);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setBounds(494, 5, 1, 1);
		panel.add(layeredPane);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Downloads\\_00677e4c-980d-4732-bd49-56fb84753623.jpg"));
		lblNewLabel_1.setBounds(0, 0, 990, 750);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(157, 108, 46, 14);
		panel.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.inactiveCaption);
		panel_1.setBounds(990, 0, 380, 749);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Sign up Page");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\male_user_50px.png"));
		lblNewLabel_2.setFont(new Font("Sitka Display", Font.PLAIN, 35));
		lblNewLabel_2.setBounds(46, 46, 241, 61);
		panel_1.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("Create New Account Here");
		lblNewLabel_2_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		lblNewLabel_2_1.setBounds(100, 98, 280, 61);
		panel_1.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("username");
		lblNewLabel_2_1_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		lblNewLabel_2_1_1.setBounds(92, 170, 93, 54);
		panel_1.add(lblNewLabel_2_1_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Account_50px.png"));
		lblNewLabel_3.setBounds(29, 193, 46, 52);
		panel_1.add(lblNewLabel_3);
		
		JLabel lblNewLabel_3_1 = new JLabel("");
		lblNewLabel_3_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Secure_50px.png"));
		lblNewLabel_3_1.setBounds(29, 279, 46, 52);
		panel_1.add(lblNewLabel_3_1);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("password");
		lblNewLabel_2_1_1_1.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		lblNewLabel_2_1_1_1.setBounds(92, 256, 93, 54);
		panel_1.add(lblNewLabel_2_1_1_1);
		
		JLabel lblNewLabel_3_2 = new JLabel("");
		lblNewLabel_3_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Secured_Letter_50px.png"));
		lblNewLabel_3_2.setBounds(29, 377, 46, 52);
		panel_1.add(lblNewLabel_3_2);
		
		JLabel lblNewLabel_2_1_1_2 = new JLabel("Email");
		lblNewLabel_2_1_1_2.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		lblNewLabel_2_1_1_2.setBounds(92, 354, 93, 54);
		panel_1.add(lblNewLabel_2_1_1_2);
		
		JLabel lblNewLabel_3_3 = new JLabel("");
		lblNewLabel_3_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\icons\\icons8_Google_Mobile_50px.png"));
		lblNewLabel_3_3.setBounds(29, 469, 46, 52);
		panel_1.add(lblNewLabel_3_3);
		
		JLabel lblNewLabel_2_1_1_3 = new JLabel("contact");
		lblNewLabel_2_1_1_3.setFont(new Font("Sitka Display", Font.PLAIN, 20));
		lblNewLabel_2_1_1_3.setBounds(92, 446, 93, 54);
		panel_1.add(lblNewLabel_2_1_1_3);
		
		JButton signupButton = new JButton("Sign up");
		signupButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource()==signupButton)
			{
					
					if(validatesignup()==true) {
						if(checkdublication()==false) {
						insertsignupdetails(); 
					}
						else{
							  JOptionPane.showMessageDialog(null, "user name already existed");
						}
						}
				}
			}
		});
		signupButton.setForeground(Color.GRAY);
		signupButton.setBackground(Color.WHITE);
		signupButton.setBounds(74, 566, 252, 37);
		panel_1.add(signupButton);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Loginpage l=new Loginpage();
				l.frame.setVisible(true);
				dispose();
			}
		});
		btnLogin.setForeground(Color.GRAY);
		btnLogin.setBackground(Color.WHITE);
		btnLogin.setBounds(74, 623, 252, 37);
		panel_1.add(btnLogin);
		
		nametextfield = new JTextField();
		nametextfield.addFocusListener(new FocusAdapter() {
			
			// This method checks if the user has entered a duplicate value
			public void focusLost(FocusEvent e) {
			  // If the user has entered a duplicate value, show a message
		  if(checkdublication() == true) {
			    //JOptionPane.showMessageDialog(null, "user name already existed");
	         checkdublication();
			  }
			} // end of focusLost method
			});
		nametextfield.setBounds(95, 218, 210, 29);
		panel_1.add(nametextfield);
		nametextfield.setColumns(10);
		
		passtextfield = new JTextField();
		passtextfield.setColumns(10);
		passtextfield.setBounds(95, 301, 210, 29);
		panel_1.add(passtextfield);
		
		emailtextfield = new JTextField();
		emailtextfield.setColumns(10);
		emailtextfield.setBounds(95, 400, 210, 29);
		panel_1.add(emailtextfield);
		
		contacttextfield = new JTextField();
		contacttextfield.setColumns(10);
		contacttextfield.setBounds(95, 492, 210, 29);
		panel_1.add(contacttextfield);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\GECHO\\Downloads\\Argon.jpg"));
		lblNewLabel_4.setBounds(0, 0, 380, 749);
		panel_1.add(lblNewLabel_4);
	}
}
