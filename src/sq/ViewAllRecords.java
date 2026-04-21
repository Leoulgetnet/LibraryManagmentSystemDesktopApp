package sq;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
import javax.swing.ImageIcon;
import rojeru_san.componentes.RSDateChooser;
import rojerusan.RSMaterialButtonCircle;
import javax.swing.JTable;
import rojeru_san.complementos.RSTableMetro;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ViewAllRecords extends JFrame {

	private JPanel contentPane;
	private JTable table;
    DefaultTableModel model;
    public int records;
  
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewAllRecords frame = new ViewAllRecords();
					frame.setVisible(true);
					frame.	setLocationRelativeTo(null);
				
					 
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void ClearTable() {
		DefaultTableModel model=(DefaultTableModel) table.getModel();
		model.setRowCount(0);}
public void setBookIssueDetailToTable() {
		
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`issue_book_details` WHERE status=? ;");
           pstmt.setString(1,"pending");
		ResultSet rs=pstmt.executeQuery();
		// Use a while loop instead of an if statement
		while(rs.next()) {
			String id=rs.getString("id");
			String BookName=rs.getString("Book Name");
			String StudentName=rs.getString("Student name");
			String issueDate=rs.getString("issue date");
			String DueDate=rs.getString("due date");
			String status=rs.getString("status");
			
			Object objec[]= {id,BookName,StudentName,issueDate,DueDate,status};
			model=(DefaultTableModel) table.getModel();
			model.addRow(objec);

		
	}}
catch(Exception e){
e.printStackTrace();
		}}

	
	public ViewAllRecords() {
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1500, 900);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(51, 102, 255));
		panel.setForeground(new Color(51, 102, 255));
		panel.setBounds(0, 0, 1370, 226);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("View All Records");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Literature_100px_1.png"));
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setBounds(588, 23, 355, 110);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel.add(lblNewLabel_2);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(588, 144, 348, 4);
		panel.add(panel_1);
		
		JPanel panel_1_1 = new JPanel();
		panel_1_1.setLayout(null);
		panel_1_1.setBackground(Color.LIGHT_GRAY);
		panel_1_1.setBounds(0, 0, 103, 44);
		panel.add(panel_1_1);
		
		JLabel lblNewLabel_1 = new JLabel("Back");
		lblNewLabel_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Homepage home=new Homepage();
				home.frame.setVisible(true);
				
			}
		});
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Rewind_48px.png"));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(10, 0, 88, 44);
		panel_1_1.add(lblNewLabel_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(Color.WHITE);
		panel_2.setBounds(0, 226, 1370, 523);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
	
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(241, 66, 957, 384);
		scrollPane.setBackground(new Color(0, 0, 204));
		panel_2.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.BOLD, 15));
		table.setRowHeight(40);
		table.setBackground(Color.WHITE);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Id", "Book Name", "Student Name", "Issue Date", "Due Date", "Status"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(147);
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\colors wallpers\\Moonlit Asteroid.jpg"));
		lblNewLabel.setBounds(0, 0, 1370, 523);
		panel_2.add(lblNewLabel);

		setBookIssueDetailToTable();
		records=table.getRowCount();
		
		
	}
}
