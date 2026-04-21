package sq;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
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

public class IssueBooks extends JFrame {

	private JPanel contentPane;
	private JTextField BookIdTextField;
	private JTextField StudentIdTextField;
	private JTextField BookIDTextFieldUnedited;
	private JTextField BookNameTextFieldUnediteda;
	private JTextField AuthorTextFieldUnedited;
	private JTextField QuantityTextFieldUnedited;
	JLabel StudentId = new JLabel("");
	JLabel StudentName = new JLabel("");
	JLabel Course = new JLabel("");
	JLabel Branch = new JLabel("");
	JLabel InvalidBook = new JLabel("");
	JLabel InvalidStudent = new JLabel("");
	RSDateChooser DueDate = new RSDateChooser();
	RSDateChooser IssueDate = new RSDateChooser();
/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					IssueBooks frame = new IssueBooks();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
					frame.setUndecorated(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
public void getBookDetails() {
	int BoookId=Integer.parseInt(BookIdTextField.getText());
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");   
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
		PreparedStatement pstmt = conn.prepareStatement("select * from lms.bookdetails where idbookdetails=?; ");
	pstmt.setInt(1,BoookId);
		ResultSet rs=pstmt.executeQuery();
	if(rs.next()) {
			BookIDTextFieldUnedited.setText(rs.getString("idbookdetails"));
			BookNameTextFieldUnediteda.setText(rs.getString("bookname"));
			AuthorTextFieldUnedited.setText(rs.getString("author"));
			QuantityTextFieldUnedited.setText(rs.getString("quantity"));

			
			
			
		}
	
	else {
		BookIDTextFieldUnedited.setText("");
		BookNameTextFieldUnediteda.setText("");
		AuthorTextFieldUnedited.setText("");
		QuantityTextFieldUnedited.setText("");

		InvalidBook.setText("INVALID BOOK ID!");
		
		
		
	}
		}
				catch(Exception e) {
				e.printStackTrace();}}

public boolean issuebook() {
	boolean isadded=false;
	int bookid=Integer.parseInt(BookIdTextField.getText());
	int studentid=Integer.parseInt(StudentId.getText());
	String bookname=BookNameTextFieldUnediteda.getText();
	String Studentname=StudentName.getText();
	
	Date uIssueDate=IssueDate.getDatoFecha();
	Date uDueDate=DueDate.getDatoFecha();
	
	Long l1=uIssueDate.getTime();
	Long l2=uDueDate.getTime();
	
	java.sql.Date sissuedate=new java.sql.Date(l1);
	java.sql.Date sduedate=new java.sql.Date(l2);
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");   
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
		PreparedStatement pstmt = conn.prepareStatement("INSERT INTO `lms`.`issue_book_details`(`Book id`,`Book Name`,`Student_id`,`Student name`,`issue date`,`due date`,`status`)VALUES(?,?,?,?,?,?,?);");
		pstmt.setInt(1, bookid);
		pstmt.setString(2,bookname);
		pstmt.setInt(3,studentid);
		pstmt.setString(4, Studentname);
		pstmt.setDate(5, sissuedate);
		pstmt.setDate(6, sduedate);
		pstmt.setString(7,"pending");
		int row=pstmt.executeUpdate();
		
		if(row>0) {
			isadded=true;
		}
		else {
			isadded=false;
		}
		
	}
	catch(Exception e) {
		e.printStackTrace();
		
		
	}
	
	
	
	
	
	
	
	return isadded;
}

public boolean ensurerebookrturned() {
	boolean ensure=false;
	int studentid=Integer.parseInt(StudentId.getText());
	

	try {
		Class.forName("com.mysql.cj.jdbc.Driver");   
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
		PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`issue_book_details` where `status`=? and `Student_id`=?;");
		pstmt.setString(1, "pending");
		pstmt.setInt(2,studentid);
	
		ResultSet rs=pstmt.executeQuery();
		if(rs.next()) {
			ensure=true;
		}
		else {
			ensure=false;
		}
		
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	
	
	
	
	
	
	
	
	
	return ensure;
	
}



public void getStudentDetails() {
int Studentidd=Integer.parseInt(StudentIdTextField.getText());	
try {
	Class.forName("com.mysql.cj.jdbc.Driver");   
	Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
	PreparedStatement pstmt = conn.prepareStatement("select * from lms.managestudents where StudentId=?; ");
	pstmt.setInt(1, Studentidd);
	ResultSet rs=pstmt.executeQuery();
	if(rs.next()) {
		StudentId.setText(rs.getString("StudentId"));
		StudentName.setText(rs.getString("StudentName"));
		Course.setText(rs.getString("Course"));
		Branch.setText(rs.getString("Branch"));
		
		
		
		
		
	}
	else {
		InvalidStudent.setText("INVALID STUDENT ID!");
	}
	
}
catch(Exception e) {
	e.printStackTrace();
	
}

	
	
	
	
	
	
	
	
	
	
}






	public IssueBooks() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1417, 725);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 149, 237));
		contentPane.setForeground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel_2_1_1 = new JPanel();
		panel_2_1_1.setBackground(new Color(255, 0, 0));
		panel_2_1_1.setForeground(Color.WHITE);
		panel_2_1_1.setBounds(983, 190, 305, 3);
		contentPane.add(panel_2_1_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Issue Book");
		lblNewLabel_2_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Books_52px_1.png"));
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2_1_1.setBounds(1007, 64, 242, 108);
		contentPane.add(lblNewLabel_2_1_1);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.GRAY);
		panel.setBounds(0, 0, 398, 686);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Homepage h=new Homepage();
				h.frame.setVisible(true);
			}
		});
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Rewind_48px.png"));
		lblNewLabel_6.setBounds(10, 11, 70, 32);
		panel.add(lblNewLabel_6);
		
		
		InvalidBook.setForeground(new Color(255, 0, 0));
		InvalidBook.setFont(new Font("MS Reference Sans Serif", Font.BOLD, 20));
		InvalidBook.setBounds(72, 503, 265, 32);
		panel.add(InvalidBook);
		
		QuantityTextFieldUnedited = new JTextField();
		QuantityTextFieldUnedited.setEditable(false);
		QuantityTextFieldUnedited.setColumns(10);
		QuantityTextFieldUnedited.setBounds(165, 375, 146, 20);
		panel.add(QuantityTextFieldUnedited);
		
		AuthorTextFieldUnedited = new JTextField();
		AuthorTextFieldUnedited.setEditable(false);
		AuthorTextFieldUnedited.setColumns(10);
		AuthorTextFieldUnedited.setBounds(165, 329, 146, 20);
		panel.add(AuthorTextFieldUnedited);
		
		BookNameTextFieldUnediteda = new JTextField();
		BookNameTextFieldUnediteda.setEditable(false);
		BookNameTextFieldUnediteda.setColumns(10);
		BookNameTextFieldUnediteda.setBounds(165, 283, 146, 20);
		panel.add(BookNameTextFieldUnediteda);
		
		BookIDTextFieldUnedited = new JTextField();
		BookIDTextFieldUnedited.setEditable(false);
		BookIDTextFieldUnedited.setBounds(165, 239, 146, 20);
		panel.add(BookIDTextFieldUnedited);
		BookIDTextFieldUnedited.setColumns(10);
		
		JPanel panel_2 = new JPanel();
		panel_2.setForeground(Color.WHITE);
		panel_2.setBounds(66, 185, 245, 3);
		panel.add(panel_2);
		
		JLabel lblQuantity = new JLabel("Quantity:");
		lblQuantity.setForeground(Color.WHITE);
		lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblQuantity.setBounds(48, 371, 77, 24);
		panel.add(lblQuantity);
		
		JLabel Quantity = new JLabel("");
		Quantity.setForeground(Color.WHITE);
		Quantity.setFont(new Font("Tahoma", Font.BOLD, 15));
		Quantity.setBounds(145, 371, 164, 24);
		panel.add(Quantity);
		
		JLabel Autho = new JLabel("Author:");
		Autho.setForeground(Color.WHITE);
		Autho.setFont(new Font("Tahoma", Font.BOLD, 15));
		Autho.setBounds(48, 325, 77, 24);
		panel.add(Autho);
		
		JLabel Author = new JLabel("");
		Author.setForeground(Color.WHITE);
		Author.setFont(new Font("Tahoma", Font.BOLD, 15));
		Author.setBounds(145, 325, 164, 24);
		panel.add(Author);
		
		JLabel BookNameTextField = new JLabel("Book Name:");
		BookNameTextField.setForeground(Color.WHITE);
		BookNameTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		BookNameTextField.setBounds(48, 279, 98, 24);
		panel.add(BookNameTextField);
		
		JLabel BookName = new JLabel("");
		BookName.setForeground(Color.WHITE);
		BookName.setFont(new Font("Tahoma", Font.BOLD, 15));
		BookName.setBounds(145, 279, 164, 24);
		panel.add(BookName);
		
		JLabel lblNewLabel_3 = new JLabel("Book Id:");
		lblNewLabel_3.setForeground(Color.WHITE);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3.setBounds(48, 235, 77, 24);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_2 = new JLabel("Book Details");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Literature_100px_1.png"));
		lblNewLabel_2.setBounds(66, 66, 255, 108);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Best for Assignment\\Midnight City.jpg"));
		lblNewLabel.setBounds(0, 0, 398, 686);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setBounds(165, 541, 121, 14);
		panel.add(lblNewLabel_5);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.LIGHT_GRAY);
		panel_1.setForeground(Color.LIGHT_GRAY);
		panel_1.setBounds(408, 0, 431, 686);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		
		InvalidStudent.setForeground(Color.RED);
		InvalidStudent.setFont(new Font("MS Reference Sans Serif", Font.BOLD, 20));
		InvalidStudent.setBounds(84, 498, 265, 32);
		panel_1.add(InvalidStudent);
		
		
		StudentId.setForeground(new Color(250, 240, 230));
		StudentId.setFont(new Font("Tahoma", Font.BOLD, 17));
		StudentId.setBounds(218, 236, 164, 24);
		panel_1.add(StudentId);
		
		
		Course.setForeground(new Color(250, 240, 230));
		Course.setFont(new Font("Tahoma", Font.BOLD, 17));
		Course.setBounds(218, 326, 164, 24);
		panel_1.add(Course);
		
		JPanel panel_2_1 = new JPanel();
		panel_2_1.setForeground(Color.WHITE);
		panel_2_1.setBounds(97, 188, 285, 3);
		panel_1.add(panel_2_1);
		
	
		StudentName.setForeground(new Color(250, 240, 230));
		StudentName.setFont(new Font("Tahoma", Font.BOLD, 17));
		StudentName.setBounds(218, 280, 164, 24);
		panel_1.add(StudentName);
		
		
		Branch.setForeground(new Color(250, 240, 230));
		Branch.setFont(new Font("Tahoma", Font.BOLD, 17));
		Branch.setBounds(218, 372, 164, 24);
		panel_1.add(Branch);
		
		JLabel lblStudentName = new JLabel("Student Name:");
		lblStudentName.setForeground(Color.WHITE);
		lblStudentName.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblStudentName.setBounds(84, 280, 115, 24);
		panel_1.add(lblStudentName);
		
		JLabel lblNewLabel_3_1 = new JLabel("Student Id:");
		lblNewLabel_3_1.setForeground(Color.WHITE);
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1.setBounds(84, 236, 108, 24);
		panel_1.add(lblNewLabel_3_1);
		
		JLabel lblBranch = new JLabel("Branch:");
		lblBranch.setForeground(Color.WHITE);
		lblBranch.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblBranch.setBounds(84, 372, 77, 24);
		panel_1.add(lblBranch);
		
		JLabel lblCourse = new JLabel("Course:");
		lblCourse.setForeground(Color.WHITE);
		lblCourse.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblCourse.setBounds(84, 326, 77, 24);
		panel_1.add(lblCourse);
		
		JLabel lblNewLabel_2_1 = new JLabel("Student Details");
		lblNewLabel_2_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Student_Registration_100px_2.png"));
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2_1.setBounds(105, 69, 277, 108);
		panel_1.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBounds(0, 0, 431, 686);
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Best for Assignment\\Anwar.jpg"));
		panel_1.add(lblNewLabel_1);
		
		JLabel lblNewLabel_4 = new JLabel("New label");
		lblNewLabel_4.setBounds(224, 236, 142, 24);
		panel_1.add(lblNewLabel_4);
		
		JLabel StudentId_1 = new JLabel("");
		StudentId_1.setForeground(Color.WHITE);
		StudentId_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		StudentId_1.setBounds(218, 280, 164, 24);
		panel_1.add(StudentId_1);
		
		JLabel StudentId_2 = new JLabel("");
		StudentId_2.setForeground(Color.WHITE);
		StudentId_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		StudentId_2.setBounds(218, 326, 164, 24);
		panel_1.add(StudentId_2);
		
		JLabel StudentId_3 = new JLabel("");
		StudentId_3.setForeground(Color.WHITE);
		StudentId_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		StudentId_3.setBounds(218, 372, 164, 24);
		panel_1.add(StudentId_3);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Book ID:");
		lblNewLabel_3_1_1.setForeground(Color.WHITE);
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1.setBounds(889, 232, 108, 24);
		contentPane.add(lblNewLabel_3_1_1);
		
		JLabel lblNewLabel_3_1_1_1 = new JLabel("Student Id:");
		lblNewLabel_3_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_3_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1_1.setBounds(889, 307, 108, 24);
		contentPane.add(lblNewLabel_3_1_1_1);
		
		JLabel lblNewLabel_3_1_1_1_1 = new JLabel("Issue Date");
		lblNewLabel_3_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_3_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1_1_1.setBounds(889, 382, 108, 24);
		contentPane.add(lblNewLabel_3_1_1_1_1);
		
		
		IssueDate.setPlaceholder("");
		IssueDate.setBounds(1023, 366, 240, 40);
		contentPane.add(IssueDate);
		
		JLabel lblNewLabel_3_1_1_1_2 = new JLabel("Student Id:");
		lblNewLabel_3_1_1_1_2.setForeground(Color.WHITE);
		lblNewLabel_3_1_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3_1_1_1_2.setBounds(889, 460, 108, 24);
		contentPane.add(lblNewLabel_3_1_1_1_2);
		
	
		DueDate.setPlaceholder("");
		DueDate.setBounds(1023, 444, 240, 40);
		contentPane.add(DueDate);
		
		BookIdTextField = new JTextField();
		BookIdTextField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				InvalidBook.setText("");
				getBookDetails();
			}
		});
		BookIdTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		BookIdTextField.setBounds(1023, 230, 200, 33);
		contentPane.add(BookIdTextField);
		BookIdTextField.setColumns(10);
		
		StudentIdTextField = new JTextField();
		StudentIdTextField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				InvalidStudent.setText("");
				getStudentDetails();
			}
		});
		StudentIdTextField.setFont(new Font("Tahoma", Font.BOLD, 15));
		StudentIdTextField.setColumns(10);
		StudentIdTextField.setBounds(1023, 298, 200, 33);
		contentPane.add(StudentIdTextField);
		
		RSMaterialButtonCircle IssueBookButton = new RSMaterialButtonCircle();
		IssueBookButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(ensurerebookrturned()==false) {
					if(issuebook()==true) {
					
					JOptionPane.showMessageDialog(null, "Book Issued Sucessfully");
				}
				else {
					JOptionPane.showMessageDialog(null, "Book Issued UnSucessfull");}
			}
				else {
					JOptionPane.showMessageDialog(null, "Student already issued a book and did not returned or invalid book or student id");
				}
				
				
			

			}
		});
		IssueBookButton.setBackground(Color.RED);
		IssueBookButton.setText("Issue Book");
		IssueBookButton.setBounds(1007, 510, 237, 70);
		contentPane.add(IssueBookButton);
	}
}
