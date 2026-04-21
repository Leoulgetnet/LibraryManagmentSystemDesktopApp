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

public class ManageBook extends JFrame {

	private JPanel contentPane;
	private JTextField Bookidtextfield;
	private JTextField Booknametextfield;
	private JTextField Authornametextfield;
	private JTextField Quantitytextfield;
	private JTable table;
	
    String book_name,author;
    int book_id,quantity;
    DefaultTableModel model;
    
  

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageBook frame = new ManageBook();
					frame.setVisible(true);
					
					frame.setLocationRelativeTo(null);
					 
					//frame.setUndecorated(true);
				} catch (Exception e) {
					e.printStackTrace();
				}}});
		}
	
	
	
	
	
	
	public void ClearTable() {
		DefaultTableModel model=(DefaultTableModel) table.getModel();
		model.setRowCount(0);}
	
	
	
	
	//to update book details
	public boolean updatebooks() {
		book_id=Integer.parseInt(Bookidtextfield.getText());
		book_name=Booknametextfield.getText();
		author=Authornametextfield.getText();
		quantity=Integer.parseInt(Quantitytextfield.getText());
		boolean isUpdated=false;
		try {
Class.forName("com.mysql.cj.jdbc.Driver");   
Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
PreparedStatement pstmt = conn.prepareStatement("UPDATE `lms`.`bookdetails` SET `bookname` = ?,`author` = ?,`quantity` = ? WHERE `idbookdetails` =? ;");
pstmt.setString(1, book_name);		
pstmt.setString(2, author);	
pstmt.setInt(3, quantity);	
pstmt.setInt(4, book_id);	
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
		book_id=Integer.parseInt(Bookidtextfield.getText());
		book_name=Booknametextfield.getText();
		author=Authornametextfield.getText();
		quantity=Integer.parseInt(Quantitytextfield.getText());
		boolean isadded=false;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");   
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO `lms`.`bookdetails`(`idbookdetails`,`bookname`,`author`,`quantity`)VALUES(?,?,?,?);");
		pstmt.setInt(1,book_id);
		pstmt.setString(2,book_name);
		pstmt.setString(3,author);
		pstmt.setInt(4, quantity);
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
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM `lms`.`bookdetails` ;");

		ResultSet rs=pstmt.executeQuery();
		// Use a while loop instead of an if statement
		while(rs.next()) {
			String bookId=rs.getString("idbookdetails");
			String bookName=rs.getString("bookname");
			String author=rs.getString("author");
			String quantity=rs.getString("quantity");
			Object objec[]= {bookId,bookName,author,quantity};

			model=(DefaultTableModel) table.getModel();
			model.addRow(objec);
	}}
catch(Exception e){
e.printStackTrace();
		}}
	
	
	
	
	
	
	
	public boolean deletebook() {
		book_id=Integer.parseInt(Bookidtextfield.getText());
		boolean isDeleted=false;
		try {
			
			Connection conn=null;
			Class.forName("com.mysql.cj.jdbc.Driver");   
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "root");
			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM `lms`.`bookdetails` WHERE idbookdetails=?;");
			pstmt.setInt(1, book_id);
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
	public ManageBook() {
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
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Java Materials\\Library managment system materials\\AddNewBookIcons\\icons8_Rewind_48px.png"));
		lblNewLabel.setBounds(10, 0, 105, 44);
		panel_1.add(lblNewLabel);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(97, 112, 46, 50);
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Contact_26px.png"));
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Enter Book ID");
		lblNewLabel_2_1_1.setBounds(160, 75, 190, 54);
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1);
		
		Bookidtextfield = new JTextField();
		Bookidtextfield.setBounds(163, 122, 236, 29);
		Bookidtextfield.setForeground(Color.WHITE);
		Bookidtextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Bookidtextfield.setBackground(new Color(0, 51, 255));
		Bookidtextfield.setColumns(10);
		panel.add(Bookidtextfield);
		
		JLabel lblNewLabel_3_1 = new JLabel("");
		lblNewLabel_3_1.setBounds(97, 229, 46, 50);
		lblNewLabel_3_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Moleskine_26px.png"));
		panel.add(lblNewLabel_3_1);
		
		Booknametextfield = new JTextField();
		Booknametextfield.setBounds(163, 239, 236, 29);
		Booknametextfield.setForeground(Color.WHITE);
		Booknametextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Booknametextfield.setBackground(new Color(0, 51, 255));
		Booknametextfield.setColumns(10);
		panel.add(Booknametextfield);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("Enter Book Name");
		lblNewLabel_2_1_1_1.setBounds(160, 192, 190, 44);
		lblNewLabel_2_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1_1);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("");
		lblNewLabel_3_1_1.setBounds(97, 371, 46, 50);
		lblNewLabel_3_1_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Collaborator_Male_26px.png"));
		panel.add(lblNewLabel_3_1_1);
		
		Authornametextfield = new JTextField();
		Authornametextfield.setBounds(163, 381, 236, 29);
		Authornametextfield.setForeground(Color.WHITE);
		Authornametextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Authornametextfield.setBackground(new Color(0, 51, 255));
		Authornametextfield.setToolTipText("");
		Authornametextfield.setColumns(10);
		panel.add(Authornametextfield);
		
		JLabel lblNewLabel_2_1_1_1_1 = new JLabel("Author Name");
		lblNewLabel_2_1_1_1_1.setBounds(160, 334, 190, 44);
		lblNewLabel_2_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1_1_1.setFont(new Font("Franklin Gothic Demi Cond", Font.BOLD, 20));
		panel.add(lblNewLabel_2_1_1_1_1);
		
		JLabel lblNewLabel_3_1_2 = new JLabel("");
		lblNewLabel_3_1_2.setBounds(97, 485, 46, 50);
		lblNewLabel_3_1_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Unit_26px.png"));
		panel.add(lblNewLabel_3_1_2);
		
		Quantitytextfield = new JTextField();
		Quantitytextfield.setBounds(163, 495, 236, 29);
		Quantitytextfield.setForeground(Color.WHITE);
		Quantitytextfield.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 15));
		Quantitytextfield.setBackground(new Color(0, 51, 255));
		Quantitytextfield.setColumns(10);
		panel.add(Quantitytextfield);
		
		JLabel lblNewLabel_2_1_1_1_2 = new JLabel("Quantity");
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
				Bookidtextfield.setText(model.getValueAt(rowno,0).toString());
				Booknametextfield.setText(model.getValueAt(rowno,1).toString());
				Authornametextfield.setText(model.getValueAt(rowno,2).toString());
				Quantitytextfield.setText(model.getValueAt(rowno,3).toString());
				
				
				
				
				
				
				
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
				Bookidtextfield.setText(model.getValueAt(rowno,0).toString());
				Booknametextfield.setText(model.getValueAt(rowno,1).toString());
				Authornametextfield.setText(model.getValueAt(rowno,2).toString());
				Quantitytextfield.setText(model.getValueAt(rowno,3).toString());
				
				
			}
		});
		table.setFont(new Font("Yu Gothic Light", Font.BOLD, 14));
		table.setRowHeight(40);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Book Id", "Name", "Author", "Quantity"
			}
		));
		scrollPane_1.setViewportView(table);
		
		JLabel lblNewLabel_1 = new JLabel("Manage Books");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\Library managment system materials\\AddNewBookIcons\\icons8_Books_52px_1.png"));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblNewLabel_1.setBounds(303, 94, 297, 54);
		panel_2.add(lblNewLabel_1);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(255, 69, 0));
		panel_3.setBounds(303, 159, 285, 3);
		panel_2.add(panel_3);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\GECHO\\Desktop\\colors wallpers\\Shroom Haze.jpg"));
		lblNewLabel_2.setBounds(0, 0, 868, 686);
		panel_2.add(lblNewLabel_2);
		 setBookDetailToTable();
	}
}
