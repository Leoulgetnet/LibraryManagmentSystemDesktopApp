package sq;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.cj.protocol.Resultset;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import rojeru_san.componentes.RSDateChooser;
import javax.swing.JTextField;
import rojerusan.RSMaterialButtonCircle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Date;
import java.sql.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ReturnBook extends JFrame {

	private JPanel contentPane;
	private JTextField BookIdTextField;
	private JTextField StudentIdTextField;
	JLabel IssueId = new JLabel("");
	JLabel BookName = new JLabel("");
	JLabel StudentName = new JLabel("");
	JLabel IssueDate = new JLabel("");
	JLabel DueDate = new JLabel("");
	JLabel norecordlabel = new JLabel("");
	
	JLabel Status = new JLabel("");
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReturnBook frame = new ReturnBook();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public boolean getissuedetails() {
		int bookid=Integer.parseInt(BookIdTextField.getText());
		int studentid=Integer.parseInt(StudentIdTextField.getText());
		boolean isavaiable=false;
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`issue_book_details` where `status`=? and `Book id`=? and `Student_id`=?;");
			pstmt.setString(1,"pending");
			pstmt.setInt(2,bookid);
			pstmt.setInt(3,studentid);
			
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()){
				IssueId.setText(rs.getString("id"));
				BookName.setText(rs.getString("Book Name"));
				StudentName.setText(rs.getString("Student name"));
				IssueDate.setText(rs.getString("issue date"));
				DueDate.setText(rs.getString("due date"));
			    Status.setText(rs.getString("status"));
			    isavaiable=true;
			}
			
			else {
				IssueId.setText("");
				BookName.setText("");
				StudentName.setText("");
				IssueDate.setText("");
				DueDate.setText("");
			    Status.setText("");
				
				norecordlabel.setText("NO RECORD FOUND!");
				isavaiable=false;
				
			}
			
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	return isavaiable;
		
	}	
	
	
	
	
	
	
	
	
	
	
public void returnbook() {
int bookid=Integer.parseInt(BookIdTextField.getText());
int studentid=Integer.parseInt(StudentIdTextField.getText());
int issueid=Integer.parseInt(IssueId.getText());

try {
	Class.forName("com.mysql.cj.jdbc.Driver");   
	Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
	PreparedStatement pst = conn.prepareStatement("update `lms`.`issue_book_details` SET `status` = ? WHERE `id` = ?;");
    	pst.setString(1,"Returned");
    	pst.setInt(2, issueid);
   
   int row=pst.executeUpdate();
   if(row>0) {
		JOptionPane.showMessageDialog(this, "Returning book succesful");
   }
   else {
	   JOptionPane.showMessageDialog(this, "Returning book unsuccesfull");
   }
    
}
catch(Exception e) {
	e.printStackTrace();
}
		

}


	public ReturnBook() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 970, 725);
		setSize(970,725);
	
		contentPane = new JPanel();
		contentPane.setBounds(100, 100, 970, 725);
		contentPane.setBackground(new Color(100, 149, 237));
		contentPane.setForeground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Book Details");
		lblNewLabel_2.setBounds(117, 87, 255, 108);
		contentPane.add(lblNewLabel_2);
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Literature_100px_1.png"));
		
		JLabel lblQuantity = new JLabel("IssueDate:");
		lblQuantity.setBounds(99, 392, 108, 24);
		contentPane.add(lblQuantity);
		lblQuantity.setForeground(Color.WHITE);
		lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel Autho = new JLabel("Student Name:");
		Autho.setBounds(99, 346, 119, 24);
		contentPane.add(Autho);
		Autho.setForeground(Color.WHITE);
		Autho.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblNewLabel_3 = new JLabel("issue Id:");
		lblNewLabel_3.setBounds(99, 256, 77, 24);
		contentPane.add(lblNewLabel_3);
		lblNewLabel_3.setForeground(Color.WHITE);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel BookNameTextField = new JLabel("Book Name:");
		BookNameTextField.setBounds(99, 300, 98, 24);
		contentPane.add(BookNameTextField);
		BookNameTextField.setForeground(Color.WHITE);
		BookNameTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(117, 206, 245, 3);
		contentPane.add(panel_2);
		panel_2.setForeground(Color.WHITE);
		
		JPanel panel_2_1_1 = new JPanel();
		panel_2_1_1.setBackground(new Color(255, 0, 0));
		panel_2_1_1.setForeground(Color.WHITE);
		panel_2_1_1.setBounds(594, 206, 305, 3);
		contentPane.add(panel_2_1_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Return Books");
		lblNewLabel_2_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Books_52px_1.png"));
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2_1_1.setBounds(639, 85, 242, 108);
		contentPane.add(lblNewLabel_2_1_1);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Book ID:");
		lblNewLabel_3_1_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1.setBounds(533, 258, 108, 24);
		contentPane.add(lblNewLabel_3_1_1);
		
		JLabel lblNewLabel_3_1_1_1 = new JLabel("Student Id:");
		lblNewLabel_3_1_1_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_3_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1_1.setBounds(533, 333, 108, 24);
		contentPane.add(lblNewLabel_3_1_1_1);
		
		BookIdTextField = new JTextField();
		BookIdTextField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
			
			}
		});
		BookIdTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		BookIdTextField.setBounds(667, 256, 200, 33);
		contentPane.add(BookIdTextField);
		BookIdTextField.setColumns(10);
		
		StudentIdTextField = new JTextField();
		StudentIdTextField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
			
			}
		});
		StudentIdTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		StudentIdTextField.setColumns(10);
		StudentIdTextField.setBounds(667, 324, 200, 33);
		contentPane.add(StudentIdTextField);
		
		RSMaterialButtonCircle IssueBookButton = new RSMaterialButtonCircle();
		IssueBookButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				norecordlabel.setText("");
				getissuedetails();
				
				
			}
		});
		IssueBookButton.setBackground(Color.RED);
		IssueBookButton.setText("Find Book");
		IssueBookButton.setBounds(639, 392, 237, 70);
		contentPane.add(IssueBookButton);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0));
		panel.setForeground(new Color(255, 0, 0));
		panel.setBounds(0, 0, 489, 686);
		contentPane.add(panel);
		panel.setLayout(null);
		
	
		Status.setForeground(Color.WHITE);
		Status.setFont(new Font("Tahoma", Font.BOLD, 20));
		Status.setBackground(new Color(51, 204, 255));
		Status.setBounds(235, 488, 155, 24);
		panel.add(Status);
		
		JLabel Status1 = new JLabel("Status:");
		Status1.setForeground(Color.WHITE);
		Status1.setFont(new Font("Tahoma", Font.BOLD, 15));
		Status1.setBounds(98, 488, 108, 24);
		panel.add(Status1);
		BookName.setForeground(Color.WHITE);
		BookName.setBackground(new Color(51, 204, 255));
		BookName.setFont(new Font("Tahoma", Font.BOLD, 20));
		
		
		BookName.setBounds(235, 298, 155, 24);
		panel.add(BookName);
		DueDate.setForeground(Color.WHITE);
		DueDate.setBackground(new Color(51, 204, 255));
		DueDate.setFont(new Font("Tahoma", Font.BOLD, 20));
	
		DueDate.setBounds(235, 438, 155, 24);
		panel.add(DueDate);
		StudentName.setForeground(Color.WHITE);
		StudentName.setBackground(new Color(51, 204, 255));
		StudentName.setFont(new Font("Tahoma", Font.BOLD, 20));
		
	
		StudentName.setBounds(235, 351, 155, 24);
		panel.add(StudentName);
		IssueDate.setForeground(Color.WHITE);
		IssueDate.setBackground(new Color(51, 204, 255));
		IssueDate.setFont(new Font("Tahoma", Font.BOLD, 20));
		
		
		IssueDate.setBounds(235, 395, 155, 24);
		panel.add(IssueDate);
		IssueId.setForeground(Color.WHITE);
		IssueId.setBackground(new Color(51, 204, 255));
		IssueId.setFont(new Font("Tahoma", Font.BOLD, 20));
		
		
		IssueId.setBounds(235, 251, 155, 24);
		panel.add(IssueId);
		
		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.setBounds(0, 0, 48, 48);
		panel.add(lblNewLabel_6);
		lblNewLabel_6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Homepage h=new Homepage();
				h.frame.setVisible(true);
			}
		});
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Rewind_48px.png"));
		
		JLabel lblDueDate = new JLabel("Due Date:");
		lblDueDate.setForeground(Color.WHITE);
		lblDueDate.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblDueDate.setBounds(98, 438, 108, 24);
		panel.add(lblDueDate);
		
		
		norecordlabel.setForeground(Color.WHITE);
		norecordlabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		norecordlabel.setBounds(98, 536, 329, 48);
		panel.add(norecordlabel);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Best for Assignment\\Midnight City.jpg"));
		lblNewLabel.setBounds(0, 0, 489, 686);
		panel.add(lblNewLabel);
		
		RSMaterialButtonCircle mtrlbtncrclReturnBook = new RSMaterialButtonCircle();
		mtrlbtncrclReturnBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(getissuedetails()==true) {
					norecordlabel.setText("");
					returnbook();
				}
			}
		});
		mtrlbtncrclReturnBook.setText("Return Book");
		mtrlbtncrclReturnBook.setBackground(new Color(102, 102, 102));
		mtrlbtncrclReturnBook.setBounds(644, 473, 237, 70);
		contentPane.add(mtrlbtncrclReturnBook);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Best for Assignment\\Cool Sky (1).jpg"));
		lblNewLabel_1.setBounds(487, 0, 467, 686);
		contentPane.add(lblNewLabel_1);
	}
}
