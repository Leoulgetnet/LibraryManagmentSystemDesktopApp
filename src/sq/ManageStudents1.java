package sq;

import java.awt.BorderLayout;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JComboBox.*;
import javax.swing.DefaultComboBoxModel;

public class ManageStudents1 extends JFrame {
	JComboBox combo1 = new JComboBox();
	JComboBox combo2 = new JComboBox();
	private JPanel contentPane;
	private JTextField Studentidtextfield;
	private JTextField Nametextfield;
	private JTable table;
	
   public String Studentname,Course,Branch;
    int StudentId;
    DefaultTableModel model;
    
   

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageStudents1 frame = new ManageStudents1();
					frame.setVisible(true);
					
					frame.setLocationRelativeTo(null);
					 
					//frame.setUndecorated(true);
				} catch (Exception e) {
					e.printStackTrace();
				}}});}
	
	
	
	
	
	
	public void ClearTable() {
		DefaultTableModel model=(DefaultTableModel) table.getModel();
		model.setRowCount(0);}
	
	
	
	
	//to update book details
	public boolean updatebooks() {
		StudentId=Integer.parseInt(Studentidtextfield.getText());
		Studentname=Nametextfield.getText();
		Course=combo1.getSelectedItem().toString();
		Branch=combo2.getSelectedItem().toString();
		boolean isUpdated=false;
	
		try {
Class.forName("com.mysql.cj.jdbc.Driver");   
Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
PreparedStatement pstmt = conn.prepareStatement("UPDATE `lms`.`managestudents` SET `StudentName` = ?,`Course` = ?,`Branch` = ? WHERE `StudentId` =? ;");

pstmt.setString(1, Studentname);	
pstmt.setString(2, Course);	
pstmt.setString(3, Branch);	
pstmt.setInt(4, StudentId);		
int rowcount=pstmt.executeUpdate();
if(rowcount>0) {
	isUpdated=true;
}
else {
	isUpdated=false;
}}
		catch(Exception e) {
		e.printStackTrace();}	
return isUpdated;}
	
	
	
	
	
	
	public boolean addBook() {
	   StudentId=Integer.parseInt(Studentidtextfield.getText());
	Studentname=Nametextfield.getText();
	   Course=combo1.getSelectedItem().toString();
	   Branch=combo2.getSelectedItem().toString();
		
		boolean isadded=false;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO `lms`.`managestudents`(`StudentId`,`StudentName`,`Course`,`Branch`)VALUES(?,?,?,?);");
		pstmt.setInt(1,StudentId);
		pstmt.setString(2,Studentname);
		pstmt.setString(3,Course);
		pstmt.setString(4, Branch);
		int rowcount=pstmt.executeUpdate();
		if (rowcount>0) {
			isadded=true;
		}
		else
		{
			isadded=false;
		}
		    
		}
		catch(Exception e){
		e.printStackTrace();
		}
return isadded;}

	
	
	

	
	//book detail

	public void setBookDetailToTable() {
		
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
	
	
	
	
	//"INSERT INTO `lms`.`managestudents`(`StudentId`,`StudentName`,`Course`,`Branch`)VALUES(?,?,?,?);
	
	
	public boolean deletebook() {
		StudentId=Integer.parseInt(Studentidtextfield.getText());
		boolean isDeleted=false;
		try {
			
			Connection conn=null;
			Class.forName("com.mysql.cj.jdbc.Driver");   
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM `lms`.`managestudents` WHERE StudentId=?;");
			pstmt.setInt(1, StudentId);
			int rowCount=pstmt.executeUpdate();
			if(rowCount>0) {
				isDeleted=true;
			}
			else {
				isDeleted=false;
			}
			
		
		
		
		}
		catch (Exception e) {
			e.printStackTrace();}
		
		
		return isDeleted;
	}

	
	
	
	
	
	
	
	
	
	
	
	/**
	 * Create the frame.
	 */
	public ManageStudents1() {
		setBookDetailToTable();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1417, 725);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 503, 686);
		panel.setBackground(new Color(0, 0, 255));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(0, 0, 115, 44);
		panel_1.setBackground(Color.LIGHT_GRAY);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Back");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Homepage home=new Homepage();
				home.frame.setVisible(true);
				dispose();
			}
		});
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Rewind_48px.png"));
		lblNewLabel.setBounds(10, 0, 105, 44);
		panel_1.add(lblNewLabel);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(97, 112, 46, 50);
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Contact_26px.png"));
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Student Id");
		lblNewLabel_2_1_1.setBounds(160, 75, 190, 54);
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1);
		
		Studentidtextfield = new JTextField();
		Studentidtextfield.setBounds(163, 122, 236, 29);
		Studentidtextfield.setForeground(Color.WHITE);
		Studentidtextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Studentidtextfield.setBackground(new Color(0, 51, 255));
		Studentidtextfield.setColumns(10);
		panel.add(Studentidtextfield);
		
		JLabel lblNewLabel_3_1 = new JLabel("");
		lblNewLabel_3_1.setBounds(97, 229, 46, 50);
		lblNewLabel_3_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Moleskine_26px.png"));
		panel.add(lblNewLabel_3_1);
		
		Nametextfield = new JTextField();
		Nametextfield.setBounds(163, 239, 236, 29);
		Nametextfield.setForeground(Color.WHITE);
		Nametextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Nametextfield.setBackground(new Color(0, 51, 255));
		Nametextfield.setColumns(10);
		panel.add(Nametextfield);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("Name");
		lblNewLabel_2_1_1_1.setBounds(160, 192, 190, 44);
		lblNewLabel_2_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1_1);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("");
		lblNewLabel_3_1_1.setBounds(97, 371, 46, 50);
		lblNewLabel_3_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Collaborator_Male_26px.png"));
		panel.add(lblNewLabel_3_1_1);
		
		JLabel lblNewLabel_2_1_1_1_1 = new JLabel("Course");
		lblNewLabel_2_1_1_1_1.setBounds(160, 334, 190, 44);
		lblNewLabel_2_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1_1_1);
		
		JLabel lblNewLabel_3_1_2 = new JLabel("");
		lblNewLabel_3_1_2.setBounds(97, 485, 46, 50);
		lblNewLabel_3_1_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Unit_26px.png"));
		panel.add(lblNewLabel_3_1_2);
		
		JLabel lblNewLabel_2_1_1_1_2 = new JLabel("Branch");
		lblNewLabel_2_1_1_1_2.setBounds(160, 448, 190, 44);
		lblNewLabel_2_1_1_1_2.setForeground(Color.WHITE);
		lblNewLabel_2_1_1_1_2.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1_1_2);
		
		JButton Addbutton = new JButton("Add");
		Addbutton.setBounds(30, 577, 129, 50);
		Addbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(addBook()==true) {
					JOptionPane.showMessageDialog(null, "Inserted successfully");
					ClearTable();
					 setBookDetailToTable();
					
				}
				else {
					JOptionPane.showMessageDialog(null, "Insertion failed");
				}
			}
		});
		Addbutton.setForeground(Color.RED);
		Addbutton.setBackground(Color.WHITE);
		Addbutton.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(Addbutton);
		
		JButton updatebutton = new JButton("Update");
		updatebutton.setBounds(189, 577, 129, 50);
		updatebutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
					if(updatebooks()==true) {
						JOptionPane.showMessageDialog(null, "Updated successfully");
						
						 ClearTable();
						 setBookDetailToTable();
						
					}
					else {
						JOptionPane.showMessageDialog(null, "Updating failed");
					}
				
				
				
				
			}
		});
		updatebutton.setForeground(Color.RED);
		updatebutton.setBackground(Color.WHITE);
		updatebutton.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(updatebutton);
		
		JButton deletebutton = new JButton("Delete");
		deletebutton.setBounds(353, 577, 129, 50);
		deletebutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(deletebook()==true) {
					JOptionPane.showMessageDialog(null, "Deleted successfully");
					 ClearTable();
					 setBookDetailToTable();
					}
				else {
					JOptionPane.showMessageDialog(null, "Deletion failed");
				}
				
			}
		});
		deletebutton.setForeground(Color.RED);
		deletebutton.setBackground(Color.WHITE);
		deletebutton.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(deletebutton);
		combo1.setFont(new Font("Times New Roman", Font.BOLD, 17));
		combo1.setModel(new DefaultComboBoxModel(new String[] {"Bachelor Degree", "Masters Degree", "Phd"}));
		combo1.setBounds(160, 389, 239, 32);
		panel.add(combo1);

		

		
		
		
		combo2.setModel(new DefaultComboBoxModel(new String[] {"Computer Science", "Accounting ", "Hotel Managment", "Business Managment", "Managment "}));
		combo2.setFont(new Font("Times New Roman", Font.BOLD, 17));
		combo2.setBounds(160, 503, 239, 32);
		panel.add(combo2);
		
		
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setBounds(0, 0, 503, 686);
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\colors wallpers\\Witching Hour.jpg"));
		panel.add(lblNewLabel_4);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(Color.WHITE);
		panel_2.setBounds(502, 0, 868, 686);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				int rowno=table.getSelectedRow();
				TableModel model=table.getModel();
				Studentidtextfield.setText(model.getValueAt(rowno,0).toString());
				Nametextfield.setText(model.getValueAt(rowno,1).toString());
			    
				
				
				
				
				
				
				
				
			}
		});
		scrollPane_1.setBounds(74, 229, 715, 208);
		scrollPane_1.setBackground(new Color(0, 0, 204));
		panel_2.add(scrollPane_1);
		
		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int rowno=table.getSelectedRow();
				TableModel model=table.getModel();
				Studentidtextfield.setText(model.getValueAt(rowno,0).toString());
				Nametextfield.setText(model.getValueAt(rowno,1).toString());
				combo1.setSelectedItem(model.getValueAt(rowno,2).toString());
				combo2.setSelectedItem(model.getValueAt(rowno,3).toString());
				
			   
				
			}
		});
		table.setFont(new Font("Yu Gothic Light", Font.BOLD, 14));
		table.setRowHeight(40);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Student Id", "Name", "Course", "Branch"
			}
		));
		scrollPane_1.setViewportView(table);
		
		JLabel lblNewLabel_1 = new JLabel("Manage Students");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Student_Male_100px.png"));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblNewLabel_1.setBounds(286, 58, 414, 94);
		panel_2.add(lblNewLabel_1);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(255, 69, 0));
		panel_3.setBounds(303, 159, 350, 4);
		panel_2.add(panel_3);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\colors wallpers\\Shroom Haze.jpg"));
		lblNewLabel_2.setBounds(0, 0, 868, 686);
		panel_2.add(lblNewLabel_2);
		 setBookDetailToTable();
	}
}
