package sq;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.border.EmptyBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.MatteBorder;
import java.awt.SystemColor;
import javax.swing.JToggleButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import javax.swing.UIManager;

public class Homepage {

	
	public JFrame frame;
	private JTable table;
	private JTable table_1;
    DefaultTableModel model;
	Color MouseEnteredColor=new Color(0,0,0);
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Homepage window = new Homepage();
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
	public Homepage() {
		  DefaultTableModel model;
		initialize();
	}
public void setBookDetailToTable1() {
		
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`bookdetails` ;");

		ResultSet rs=pstmt.executeQuery();
		// Use a while loop instead of an if statement
		while(rs.next()) {
			String bookId=rs.getString("idbookdetails");
			String bookName=rs.getString("bookname");
			String author=rs.getString("author");
			String quantity=rs.getString("quantity");
			Object objec[]= {bookId,bookName,author,quantity};

			model=(DefaultTableModel) table_1.getModel();
			model.addRow(objec);
	}}
catch(Exception e){
e.printStackTrace();
		}}
	/**
	 * Initialize the contents of the frame.
	 */
	public void setStudentDetailToTable() {
		
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`managestudents` ;");

		ResultSet rs=pstmt.executeQuery();
		// Use a while loop instead of an if statement
		while(rs.next()) {
			String StudentId=rs.getString("StudentId");
			String StudentName=rs.getString("StudentName");
			String Course=rs.getString("Course");
			String Branch=rs.getString("Branch");
			Object objec[]= {StudentId,StudentName,Course,Branch};

			model=(DefaultTableModel) table.getModel();
			model.addRow(objec);
	}}
catch(Exception e){
e.printStackTrace();
		}}
	
	
	
	
	
	
	
	
	public void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100,1400, 1023);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setUndecorated(true);
		frame.getContentPane().setLayout(null);
		
		

		
		
		
		
		
		
		//Color panelColor = new Color(32, 58, 67);
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 1462, 69);
		panel.setBackground(new Color(102, 102, 255));
		panel.setBackground(new Color(102, 102, 255));
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\adminIcons\\icons8_menu_48px_1.png"));
		lblNewLabel.setBounds(10, 11, 46, 47);
		panel.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 0, 51));
		panel_1.setBounds(75, 11, 4, 47);
		panel.add(panel_1);
		
		JLabel lblNewLabel_1 = new JLabel("Admas Library Managment System");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(106, 11, 334, 47);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Welcome,Admin");
		lblNewLabel_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\male_user_50px.png"));
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(1077, 11, 192, 47);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2 = new JLabel("X");
		lblNewLabel_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		lblNewLabel_2.setForeground(Color.BLACK);
		lblNewLabel_2.setFont(new Font("Sitka Heading", Font.BOLD | Font.ITALIC, 36));
		lblNewLabel_2.setBounds(1332, 13, 38, 47);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\colors wallpers\\Cool Sky (1).jpg"));
		lblNewLabel_6.setBounds(0, 0, 1402, 69);
		panel.add(lblNewLabel_6);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(0, 68, 325, 955);
		panel_2.setBackground(CustomPanel.PANEL_COLOR);
		frame.getContentPane().add(panel_2);
		panel_2.setLayout(null);

		
		JPanel panel001 = new JPanel();
		panel001.setFocusable(false);
		panel001.setEnabled(false);
		panel001.setDoubleBuffered(false);
		panel001.setFocusTraversalKeysEnabled(false);
		panel001.setBorder(null);
		panel001.setBorder(null);
		
		panel001.setBackground(new Color(255, 0, 51));
		panel001.setForeground(Color.WHITE);
		panel001.setBounds(0, 52, 325, 59);
		panel_2.add(panel001);
		panel001.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("Home Page");
		lblNewLabel_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
			}
			@Override
			public void mouseExited(MouseEvent e) {
			}
		});
		lblNewLabel_3.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\home_24px.png"));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3.setBounds(72, 11, 243, 36);
		panel001.add(lblNewLabel_3);
		
		JLabel lblNewLabel_3_2 = new JLabel("Features");
		lblNewLabel_3_2.setForeground(Color.WHITE);
		lblNewLabel_3_2.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_2.setBounds(27, 122, 86, 36);
		panel_2.add(lblNewLabel_3_2);
		
		JPanel panel003 = new JPanel();
		panel003.setLayout(null);
		panel003.setForeground(Color.WHITE);
		panel003.setFocusTraversalKeysEnabled(false);
		panel003.setFocusCycleRoot(true);
		panel003.setBorder(null);
		panel003.setBackground(Color.DARK_GRAY);
		panel003.setBounds(0, 169, 325, 59);
		panel_2.add(panel003);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Manage Books");
		lblNewLabel_3_1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ManageBook manage=new ManageBook();
				manage.setVisible(true);
				manage.setLocationRelativeTo(null);
				
				
				
				
				
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				panel003.setBackground(MouseEnteredColor);
			
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panel003.setBackground(Color.DARK_GRAY);
			}
		});
		lblNewLabel_3_1_1.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_Book_26px.png"));
		lblNewLabel_3_1_1.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1.setBounds(72, 11, 243, 36);
		panel003.add(lblNewLabel_3_1_1);
		
		JPanel panel004 = new JPanel();
		panel004.setLayout(null);
		panel004.setForeground(Color.WHITE);
		panel004.setFocusTraversalKeysEnabled(false);
		panel004.setFocusCycleRoot(true);
		panel004.setBorder(null);
		panel004.setBackground(Color.DARK_GRAY);
		panel004.setBounds(0, 228, 325, 59);
		panel_2.add(panel004);
		
		JLabel lblNewLabel_3_1_1_1 = new JLabel("Manage Students");
		lblNewLabel_3_1_1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panel004.setBackground(MouseEnteredColor);
				
				
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panel004.setBackground(Color.DARK_GRAY);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ManageStudents1 ms=new ManageStudents1();
				ms.setVisible(true);
				
				frame.dispose();
			}
		});
		lblNewLabel_3_1_1_1.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_Read_Online_26px.png"));
		lblNewLabel_3_1_1_1.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1_1.setBounds(72, 11, 243, 36);
		panel004.add(lblNewLabel_3_1_1_1);
		
		JPanel panel005 = new JPanel();
		panel005.setLayout(null);
		panel005.setForeground(Color.WHITE);
		panel005.setFocusTraversalKeysEnabled(false);
		panel005.setFocusCycleRoot(true);
		panel005.setBorder(null);
		panel005.setBackground(Color.DARK_GRAY);
		panel005.setBounds(0, 288, 325, 59);
		panel_2.add(panel005);
		
		JLabel lblNewLabel_3_1_1_2 = new JLabel("Issue Books");
		lblNewLabel_3_1_1_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panel005.setBackground(MouseEnteredColor);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panel005.setBackground(Color.DARK_GRAY);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				IssueBooks b=new IssueBooks();
				b.setLocationRelativeTo(null);
				b.setVisible(true);
			}
		});
		lblNewLabel_3_1_1_2.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_Sell_26px.png"));
		lblNewLabel_3_1_1_2.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1_2.setBounds(72, 11, 243, 36);
		panel005.add(lblNewLabel_3_1_1_2);
		
		JPanel panel006 = new JPanel();
		panel006.setLayout(null);
		panel006.setForeground(Color.WHITE);
		panel006.setFocusTraversalKeysEnabled(false);
		panel006.setFocusCycleRoot(true);
		panel006.setBorder(null);
		panel006.setBackground(Color.DARK_GRAY);
		panel006.setBounds(0, 347, 325, 59);
		panel_2.add(panel006);
		
		JLabel lblNewLabel_3_1_1_3 = new JLabel("Return Books");
		lblNewLabel_3_1_1_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panel006.setBackground(MouseEnteredColor);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panel006.setBackground(Color.DARK_GRAY);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ReturnBook R=new ReturnBook();
				R.setVisible(true);
				R.setLocationRelativeTo(null);
				
			}
		});
		lblNewLabel_3_1_1_3.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_Return_Purchase_26px.png"));
		lblNewLabel_3_1_1_3.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1_3.setBounds(72, 11, 243, 36);
		panel006.add(lblNewLabel_3_1_1_3);
		
		JPanel panel007 = new JPanel();
		panel007.setLayout(null);
		panel007.setForeground(Color.WHITE);
		panel007.setFocusTraversalKeysEnabled(false);
		panel007.setFocusCycleRoot(true);
		panel007.setBorder(null);
		panel007.setBackground(Color.DARK_GRAY);
		panel007.setBounds(0, 407, 325, 59);
		panel_2.add(panel007);
		
		JLabel lblNewLabel_3_1_1_4 = new JLabel("View Records");
		lblNewLabel_3_1_1_4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panel007.setBackground(MouseEnteredColor);
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				panel007.setBackground(Color.DARK_GRAY);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ViewAllRecords v=new ViewAllRecords();
			v.setVisible(true);
			v.setLocationRelativeTo(null);
			}
			
		});
		lblNewLabel_3_1_1_4.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1_4.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_View_Details_26px.png"));
		lblNewLabel_3_1_1_4.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1_4.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1_4.setBounds(72, 11, 243, 36);
		panel007.add(lblNewLabel_3_1_1_4);
		
		JPanel panel_3_1_1_7 = new JPanel();
		panel_3_1_1_7.setLayout(null);
		panel_3_1_1_7.setForeground(Color.WHITE);
		panel_3_1_1_7.setFocusTraversalKeysEnabled(false);
		panel_3_1_1_7.setFocusCycleRoot(true);
		panel_3_1_1_7.setBorder(null);
		panel_3_1_1_7.setBackground(Color.BLUE);
		panel_3_1_1_7.setBounds(0, 466, 325, 59);
		panel_2.add(panel_3_1_1_7);
		
		JLabel lblNewLabel_3_1_1_7 = new JLabel("Log Out");
		lblNewLabel_3_1_1_7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				panel_3_1_1_7.setBackground(Color.BLUE);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				frame.dispose();
				Loginpage l=new Loginpage();
				l.frame.setVisible(true);
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				panel_3_1_1_7.setBackground(Color.RED);
			}
		});
		lblNewLabel_3_1_1_7.setBackground(SystemColor.activeCaptionBorder);
		lblNewLabel_3_1_1_7.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\adminIcons\\icons8_Exit_26px_2.png"));
		lblNewLabel_3_1_1_7.setForeground(UIManager.getColor("Button.light"));
		lblNewLabel_3_1_1_7.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_3_1_1_7.setBounds(72, 11, 243, 36);
		panel_3_1_1_7.add(lblNewLabel_3_1_1_7);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(UIManager.getColor("controlText"));
		panel_4.setBounds(324, 68, 1076, 955);
		frame.getContentPane().add(panel_4);
		panel_4.setLayout(null);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBounds(202, 89, 187, 124);
		panel_5.setBackground(SystemColor.scrollbar);
		panel_5.setForeground(Color.LIGHT_GRAY);
		panel_5.setBorder(new MatteBorder(15, 0, 0, 0, (Color) Color.RED));
		panel_4.add(panel_5);
		panel_5.setLayout(null);
		
		JLabel Noofbooks = new JLabel("10");
		Noofbooks.setForeground(Color.DARK_GRAY);
		Noofbooks.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\adminIcons\\icons8_Book_Shelf_50px.png"));
		Noofbooks.setFont(new Font("Tahoma", Font.BOLD, 40));
		Noofbooks.setBounds(40, 37, 104, 49);
		panel_5.add(Noofbooks);
		
		JLabel lblNewLabel_4 = new JLabel("No Of Books");
		lblNewLabel_4.setBounds(226, 59, 158, 25);
		lblNewLabel_4.setForeground(Color.GRAY);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel_4.add(lblNewLabel_4);
		
		JPanel panel_5_1 = new JPanel();
		panel_5_1.setBounds(443, 89, 187, 124);
		panel_5_1.setLayout(null);
		panel_5_1.setForeground(Color.LIGHT_GRAY);
		panel_5_1.setBorder(new MatteBorder(15, 0, 0, 0, (Color) Color.BLUE));
		panel_5_1.setBackground(SystemColor.scrollbar);
		panel_4.add(panel_5_1);
		
		JLabel lblNewLabel_5_1 = new JLabel("10");
		lblNewLabel_5_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\adminIcons\\icons8_People_50px.png"));
		lblNewLabel_5_1.setForeground(Color.DARK_GRAY);
		lblNewLabel_5_1.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel_5_1.setBounds(40, 37, 104, 49);
		panel_5_1.add(lblNewLabel_5_1);
		
		JLabel lblNewLabel_4_1 = new JLabel("No Of Students");
		lblNewLabel_4_1.setBounds(467, 59, 158, 25);
		lblNewLabel_4_1.setForeground(Color.GRAY);
		lblNewLabel_4_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel_4.add(lblNewLabel_4_1);
		
		JPanel panel_5_2 = new JPanel();
		panel_5_2.setBounds(687, 89, 187, 124);
		panel_5_2.setLayout(null);
		panel_5_2.setForeground(Color.LIGHT_GRAY);
		panel_5_2.setBorder(new MatteBorder(15, 0, 0, 0, (Color) Color.ORANGE));
		panel_5_2.setBackground(SystemColor.scrollbar);
		panel_4.add(panel_5_2);
		
		JLabel lblNewLabel_5_2 = new JLabel("10");
		lblNewLabel_5_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\adminIcons\\icons8_Sell_50px.png"));
		lblNewLabel_5_2.setForeground(Color.DARK_GRAY);
		lblNewLabel_5_2.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel_5_2.setBounds(39, 36, 104, 49);
		panel_5_2.add(lblNewLabel_5_2);
		
		JLabel lblNewLabel_4_2 = new JLabel("Issue Books");
		lblNewLabel_4_2.setBounds(711, 59, 158, 25);
		lblNewLabel_4_2.setForeground(Color.GRAY);
		lblNewLabel_4_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel_4.add(lblNewLabel_4_2);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(27, 266, 957, 189);
		scrollPane.setBackground(new Color(0, 0, 204));
		panel_4.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.BOLD, 17));
		table.setRowHeight(40);
		table.setBackground(Color.LIGHT_GRAY);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Student Id", "Name ", "Course", "Branch"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(147);
		scrollPane.setViewportView(table);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(27, 500, 957, 189);
		scrollPane_1.setBackground(new Color(0, 0, 204));
		panel_4.add(scrollPane_1);
		
		table_1 = new JTable();
		table_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		table_1.setBackground(Color.LIGHT_GRAY);
		table_1.setRowHeight(40);
		table_1.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Book Id", "Book Name", "Course", "Branch"
			}
		));
		scrollPane_1.setViewportView(table_1);
		
		JLabel lblNewLabel_6_1 = new JLabel("Book Detail");
		lblNewLabel_6_1.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 20));
		lblNewLabel_6_1.setBounds(37, 466, 163, 25);
		panel_4.add(lblNewLabel_6_1);
		
		JLabel lblNewLabel_6_1_1 = new JLabel("Student Detail");
		lblNewLabel_6_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 20));
		lblNewLabel_6_1_1.setBounds(37, 230, 163, 25);
		panel_4.add(lblNewLabel_6_1_1);
		
		
		setStudentDetailToTable();
		setBookDetailToTable1();
		int y=table.getRowCount();
		int x=table_1.getRowCount();
		Noofbooks.setText(String.valueOf(x));
		lblNewLabel_5_1.setText(String.valueOf(y));
		
ViewAllRecords v=new ViewAllRecords();
v.setBookIssueDetailToTable();
lblNewLabel_5_2.setText(String.valueOf(v.records));

	}
}
