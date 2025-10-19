package mainPackage;

import java.sql.*;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Cursor;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.EtchedBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class InterfaceDesign {

	private JFrame frame;
	private JTextField txtPname;
	private JTextField txtQuantity;
	private JTextField txtPrice;
	private JTextField txtSearchId;
	private JTextField txtSellId;
	private JTextField txtSellQuantity;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InterfaceDesign window = new InterfaceDesign();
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
	public InterfaceDesign() {
		initialize();
		buildConnection();
		loadTable();
	}
	
	Connection con;
	PreparedStatement prestm;
	ResultSet rst;
	private JTable table_1;
	
	public void buildConnection() {
		
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/swingprojectdatabase","root","root123");
			System.out.println("Done with Stable Connection");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void loadTable() {
	    try {
	        prestm = con.prepareStatement("select * from inventorytable");
	        rst = prestm.executeQuery();

	        // Set result into table
	        table_1.setModel(DbUtils.resultSetToTableModel(rst));

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	// Method to highlight row in JTable
	private void highlightRow(String searchId) {
	    for (int i = 0; i < table_1.getRowCount(); i++) {
	        String id = table_1.getValueAt(i, 0).toString(); // assuming ID is the 1st column
	        if (id.equals(searchId)) {
	            table_1.setRowSelectionInterval(i, i);  // select the row
	            table_1.scrollRectToVisible(table_1.getCellRect(i, 0, true)); // auto scroll
	            table_1.setSelectionBackground(new Color(144, 238, 144)); // light green background
	            table_1.setSelectionForeground(Color.BLACK); // black text for contrast
	            break;
	        }
	    }
	}



	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		// --- FRAME ---
		frame = new JFrame();
		frame.setTitle("Inventory Management System");
		frame.setBounds(100, 100, 1075, 709);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		frame.getContentPane().setBackground(new Color(208, 211, 216)); 
		// center on screen
		frame.setLocationRelativeTo(null);

		// --- TOP TITLE BAR ------
		JPanel topBar = new JPanel();
		topBar.setBackground(new Color(18, 56, 106));
		topBar.setBounds(0, 0, 1090, 70);
		topBar.setLayout(null);
		frame.getContentPane().add(topBar);

		JLabel lblNewLabel = new JLabel("Inventory Management System");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblNewLabel.setBounds(0, 10, 1075, 50);
		topBar.add(lblNewLabel);

		// --- PANEL: Add Items (left column) ---
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(new LineBorder(new Color(70, 90, 120), 2, true), "Add Items", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(50,70,100)));
		panel.setBackground(new Color(235, 237, 240));
		panel.setBounds(28, 82, 382, 299);
		frame.getContentPane().add(panel);
		panel.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("Product Name");
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(23, 60, 125, 28);
		panel.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("Quantity");
		lblNewLabel_1_1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNewLabel_1_1.setBounds(23, 113, 125, 28);
		panel.add(lblNewLabel_1_1);

		JLabel lblNewLabel_1_1_1 = new JLabel("Price Per Item");
		lblNewLabel_1_1_1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNewLabel_1_1_1.setBounds(23, 164, 125, 28);
		panel.add(lblNewLabel_1_1_1);

		txtPname = new JTextField();
		txtPname.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtPname.setBounds(145, 62, 227, 28);
		panel.add(txtPname);
		txtPname.setColumns(10);

		txtQuantity = new JTextField();
		txtQuantity.setColumns(10);
		txtQuantity.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtQuantity.setBounds(145, 113, 227, 28);
		panel.add(txtQuantity);

		txtPrice = new JTextField();
		txtPrice.setColumns(10);
		txtPrice.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtPrice.setBounds(145, 166, 227, 28);
		panel.add(txtPrice);

		JButton btnAddItem = new JButton("Add Item");
		
		btnAddItem.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        
		        String name = txtPname.getText();
		        String quantity = txtQuantity.getText();
		        String price = txtPrice.getText();
		        
		        try {
		            prestm = con.prepareStatement(
		                "INSERT INTO InventoryTable(ProductName, Quantity, PricePerItem) VALUES (?,?,?)"
		            );
		            
		            prestm.setString(1, name);
		            prestm.setInt(2, Integer.parseInt(quantity));
		            prestm.setDouble(3, Double.parseDouble(price));
		            
		            prestm.executeUpdate(); // INSERT is executed here
		            
		            JOptionPane.showMessageDialog(null, "Item Added!!");
		            
		            loadTable(); // refresh table
		            
		            // clear input fields
		            txtPname.setText("");
		            txtQuantity.setText("");
		            txtPrice.setText("");
		            
		            txtPname.requestFocus();
		            
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Quantity and Price must be numbers!");
		        }
		    }
		});
		// UI styling
		btnAddItem.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnAddItem.setBackground(new Color(80, 120, 200));
		btnAddItem.setForeground(Color.WHITE);
		btnAddItem.setFocusPainted(false);
		btnAddItem.setBounds(25, 226, 112, 45);
		panel.add(btnAddItem);

		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// clear input fields
	            txtPname.setText("");
	            txtQuantity.setText("");
	            txtPrice.setText("");
	            
	            txtPname.requestFocus();
			}
		});
		btnClear.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnClear.setBackground(new Color(200, 80, 80));
		btnClear.setForeground(Color.WHITE);
		btnClear.setFocusPainted(false);
		btnClear.setBounds(242, 226, 112, 45);
		panel.add(btnClear);

		// --- PANEL: Search Item ---
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(new LineBorder(new Color(70, 90, 120), 2, true), "Search Item", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(50,70,100)));
		panel_1.setBackground(new Color(235, 237, 240));
		panel_1.setBounds(22, 392, 388, 135);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);

		JLabel lblNewLabel_1_1_1_1 = new JLabel("Enter Product Id");
		lblNewLabel_1_1_1_1.setBounds(26, 25, 127, 20);
		lblNewLabel_1_1_1_1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		panel_1.add(lblNewLabel_1_1_1_1);

		txtSearchId = new JTextField();
		txtSearchId.setColumns(10);
		txtSearchId.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtSearchId.setBounds(173, 23, 189, 28);
		panel_1.add(txtSearchId);

		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String searchId = txtSearchId.getText().trim();

		        if (searchId.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Please enter a Product ID!");
		            return;
		        }

		        try {
		            prestm = con.prepareStatement("SELECT * FROM inventorytable WHERE ID=?");
		            prestm.setString(1, searchId);
		            rst = prestm.executeQuery();

		            if (rst.next()) {
		                // Fill text fields
		                txtPname.setText(rst.getString("ProductName"));
		                txtQuantity.setText(rst.getString("Quantity"));
		                txtPrice.setText(rst.getString("PricePerItem"));

		                txtPname.requestFocus();

		                // Highlight row in table
		                highlightRow(searchId);

		            } else {
		                JOptionPane.showMessageDialog(null, "Product ID not found!");
		                txtSearchId.setText("");
		                txtSearchId.requestFocus();
		            }

		        } catch (SQLException e1) {
		            e1.printStackTrace();
		        }
		    }
		});
		btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnSearch.setBackground(new Color(80, 120, 200));
		btnSearch.setForeground(Color.WHITE);
		btnSearch.setFocusPainted(false);
		btnSearch.setBounds(110, 74, 112, 39);
		panel_1.add(btnSearch);

		// --- PANEL: Modify Record ---
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Modify Record", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(50,70,100)));
		panel_2.setBounds(27, 538, 383, 108);
		panel_2.setBackground(new Color(235, 237, 240));
		frame.getContentPane().add(panel_2);
		panel_2.setLayout(null);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String name = txtPname.getText();
		        String quantity = txtQuantity.getText();
		        String price = txtPrice.getText();
		        
		        String id = txtSearchId.getText();
		        
		        try {
		            prestm = con.prepareStatement(
		                "update InventoryTable set ProductName=?, Quantity=?, PricePerItem=? where ID=?");
		            
		            prestm.setString(1, name);
		            prestm.setInt(2, Integer.parseInt(quantity));
		            prestm.setDouble(3, Double.parseDouble(price));
		            prestm.setDouble(4, Double.parseDouble(id));
		            
		            
		            prestm.executeUpdate(); // INSERT is executed here
		            
		            JOptionPane.showMessageDialog(null, "Item Updated!!");
		            
		            loadTable(); // refresh table
		            
		            // clear input fields
		            txtPname.setText("");
		            txtQuantity.setText("");
		            txtPrice.setText("");
		            
		            txtPname.requestFocus();
		            
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Quantity and Price must be numbers!");
		        }
		    }
		});
				
		btnUpdate.setBounds(26, 28, 139, 42);
		btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnUpdate.setBackground(new Color(80, 120, 200));
		btnUpdate.setForeground(Color.WHITE);
		btnUpdate.setFocusPainted(false);
		panel_2.add(btnUpdate);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String id = txtSearchId.getText();

		        if (id.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Please enter a Product ID to delete!");
		            return;
		        }

		        try {
		            prestm = con.prepareStatement("DELETE FROM InventoryTable WHERE ID=?");
		            prestm.setInt(1, Integer.parseInt(id)); 

		            int rowsDeleted = prestm.executeUpdate();

		            if (rowsDeleted > 0) {
		                JOptionPane.showMessageDialog(null, "Item Deleted!!");
		                loadTable(); // refresh table

		                // clear input fields
		                txtPname.setText("");
		                txtQuantity.setText("");
		                txtPrice.setText("");
		                txtSearchId.setText("");

		                txtPname.requestFocus();
		            } else {
		                JOptionPane.showMessageDialog(null, "Product ID not found!");
		            }

		        } catch (SQLException ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Invalid ID format. Must be a number!");
		        }
		    }
		});

		btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnDelete.setBounds(209, 28, 148, 42);
		btnDelete.setBackground(new Color(200, 80, 80));
		btnDelete.setForeground(Color.WHITE);
		btnDelete.setFocusPainted(false);
		panel_2.add(btnDelete);

		// --- EXIT button (top-right) ---
		JButton btnExist = new JButton("Exit");
		btnExist.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
			}
		});
		////
	
		btnExist.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnExist.setBounds(923, 41, 112, 37);
		btnExist.setBackground(new Color(60, 80, 110));
		btnExist.setForeground(Color.WHITE);
		btnExist.setFocusPainted(false);
		frame.getContentPane().add(btnExist);

		

		// --- PANEL: See / Sell Items (right column) ---
		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new TitledBorder(new LineBorder(new Color(70, 90, 120), 2, true), "See Items", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(50,70,100)));
		panel_4.setBounds(448, 448, 587, 198);
		panel_4.setBackground(new Color(235, 237, 240));
		frame.getContentPane().add(panel_4);
		panel_4.setLayout(null);

		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Enter Product Id");
		lblNewLabel_1_1_1_1_1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNewLabel_1_1_1_1_1.setBounds(38, 46, 127, 20);
		panel_4.add(lblNewLabel_1_1_1_1_1);

		JLabel lblNewLabel_1_1_1_1_2 = new JLabel("Quantity");
		lblNewLabel_1_1_1_1_2.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNewLabel_1_1_1_1_2.setBounds(38, 91, 127, 20);
		panel_4.add(lblNewLabel_1_1_1_1_2);

		txtSellId = new JTextField();
		txtSellId.setColumns(10);
		txtSellId.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtSellId.setBounds(194, 46, 189, 28);
		panel_4.add(txtSellId);

		txtSellQuantity = new JTextField();
		//key listener
		txtSellQuantity.addKeyListener(new KeyAdapter() {
		    @Override
		    public void keyPressed(KeyEvent e) {
		        // Only proceed when Enter key is pressed
		        if (e.getKeyCode() == KeyEvent.VK_ENTER) {

		            String sellId = txtSellId.getText().trim();
		            String sellQuantity = txtSellQuantity.getText().trim();

		            // Check if both fields are entered
		            if (sellId.isEmpty() || sellQuantity.isEmpty()) {
		                JOptionPane.showMessageDialog(null, "Please enter both Product ID and Quantity!");
		                return;
		            }

		            try {
		                // Fetch product details from the database
		                prestm = con.prepareStatement("SELECT * FROM inventorytable WHERE ID=?");
		                prestm.setString(1, sellId);
		                rst = prestm.executeQuery();

		                if (rst.next()) {

		                    int availableQty = Integer.parseInt(rst.getString("Quantity"));
		                    int sellQty = Integer.parseInt(sellQuantity);
		                    double pricePerItem = Double.parseDouble(rst.getString("PricePerItem"));

		                    if (sellQty <= availableQty) {
		                        // Quantity is available, show data
		                        txtPname.setText(rst.getString("ProductName"));
		                        txtQuantity.setText(String.valueOf(availableQty));
		                        txtPrice.setText(String.valueOf(pricePerItem));

		                        // Calculate total price
		                        double totalPrice = sellQty * pricePerItem;

		                        // Show dialog with total price
		                        JOptionPane.showMessageDialog(
		                            null,
		                            "Stock available!\n" +
		                            "Quantity you want: " + sellQty + "\n" +
		                            "Available: " + availableQty + "\n" +
		                            "Price per item: " + pricePerItem + "\n" +
		                            "Total Price: " + totalPrice,
		                            "Stock Available",
		                            JOptionPane.INFORMATION_MESSAGE
		                        );

		                    } else {
		                        
		                        JOptionPane.showMessageDialog(
		                            null,
		                            "Not enough stock available! Available quantity: " + availableQty,
		                            "Insufficient Stock",
		                            JOptionPane.WARNING_MESSAGE
		                        );

		                        // Clear fields
		                        txtPname.setText("");
		                        txtQuantity.setText("");
		                        txtPrice.setText("");
		                        txtSellQuantity.setText("");
		                        txtSellQuantity.requestFocus();
		                    }

		                } else {
		                    // ID not found
		                    JOptionPane.showMessageDialog(
		                        null,
		                        "Product ID not found!",
		                        "Invalid ID",
		                        JOptionPane.ERROR_MESSAGE
		                    );

		                    txtPname.setText("");
		                    txtQuantity.setText("");
		                    txtPrice.setText("");
		                    txtSellQuantity.setText("");
		                    txtSellId.requestFocus();
		                }

		            } catch (SQLException ex) {
		                ex.printStackTrace();
		            } catch (NumberFormatException ex) {
		                JOptionPane.showMessageDialog(null, "Invalid Quantity input!");
		                txtSellQuantity.setText("");
		            }
		        }
		    }
		});


		txtSellQuantity.setColumns(10);
		txtSellQuantity.setBorder(new LineBorder(new Color(171, 173, 179)));
		txtSellQuantity.setBounds(194, 91, 189, 28);
		panel_4.add(txtSellQuantity);

		JButton btnSellItem = new JButton("Sell Item");
		//item sold
		btnSellItem.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        String id = txtSellId.getText().trim();
		        String sellQuantity = txtSellQuantity.getText().trim();

		        if (id.isEmpty() || sellQuantity.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Please enter Product ID and Quantity!");
		            return;
		        }

		        try {
		            int sellQty = Integer.parseInt(sellQuantity);

		            // Fetch current quantity and price from database
		            prestm = con.prepareStatement("SELECT * FROM inventorytable WHERE ID=?");
		            prestm.setString(1, id);
		            rst = prestm.executeQuery();

		            if (!rst.next()) {
		                JOptionPane.showMessageDialog(null, "Product ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            String name = rst.getString("ProductName");
		            int availableQty = Integer.parseInt(rst.getString("Quantity"));
		            double pricePerItem = rst.getDouble("PricePerItem");

		            if (sellQty > availableQty) {
		                JOptionPane.showMessageDialog(
		                    null,
		                    "Not enough stock available! Available quantity: " + availableQty,
		                    "Insufficient Stock",
		                    JOptionPane.WARNING_MESSAGE
		                );
		                return;
		            }

		            // Enough stock, calculate remaining quantity
		            int remainingQty = availableQty - sellQty;

		            // Update database with remaining quantity
		            prestm = con.prepareStatement("UPDATE InventoryTable SET Quantity=? WHERE ID=?");
		            prestm.setInt(1, remainingQty);
		            prestm.setString(2, id);
		            prestm.executeUpdate();

		            // Calculate total price for sold quantity
		            double totalPrice = sellQty * pricePerItem;

		            // Show success dialog with remaining stock and total price
		            JOptionPane.showMessageDialog(
		                null,
		                "Item Sold Successfully!\n" +
		                "Product: " + name + "\n" +
		                "Quantity Sold: " + sellQty + "\n" +
		                "Price per Item: " + pricePerItem + "\n" +
		                "Total Price: " + totalPrice + "\n" +
		                "Remaining Stock: " + remainingQty,
		                "Sale Successful",
		                JOptionPane.INFORMATION_MESSAGE
		            );

		            // Refresh table
		            loadTable();

		            // Clear input fields for next sale
		            txtPname.setText("");
		            txtQuantity.setText("");
		            txtPrice.setText("");
		            txtSellId.setText("");
		            txtSellQuantity.setText("");
		            txtSellId.requestFocus();

		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Quantity must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
		            txtSellQuantity.setText("");
		            txtSellQuantity.requestFocus();
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
		        }

		    }
		});

		btnSellItem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		btnSellItem.setBounds(426, 124, 112, 39);
		btnSellItem.setBackground(new Color(80, 120, 200));
		btnSellItem.setForeground(Color.WHITE);
		btnSellItem.setFocusPainted(false);
		panel_4.add(btnSellItem);

		// --- PANEL: Inventory Table (right column) ---
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new TitledBorder(new LineBorder(new Color(70, 90, 120), 2, true), "Inventory", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(50,70,100)));
		panel_3.setBounds(448, 89, 582, 337);
		panel_3.setBackground(new Color(235, 237, 240));
		frame.getContentPane().add(panel_3);
		panel_3.setLayout(null); // allow absolute positioning

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 20, 560, 300); // adjust size
		panel_3.add(scrollPane);

		table_1 = new JTable();
		table_1.setGridColor(new Color(150, 150, 150));
		table_1.setBorder(new LineBorder(new Color(200, 200, 200)));
		table_1.getTableHeader().setBackground(new Color(180, 190, 200));
		table_1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
		table_1.setRowHeight(22);
		scrollPane.setViewportView(table_1);  

		// small polish: set cursors for buttons (improves perceived quality)
		Cursor hand = Cursor.getPredefinedCursor(Cursor.HAND_CURSOR);
		btnAddItem.setCursor(hand);
		btnClear.setCursor(hand);
		btnSearch.setCursor(hand);
		btnUpdate.setCursor(hand);
		btnDelete.setCursor(hand);
		btnSellItem.setCursor(hand);
		btnExist.setCursor(hand);

		// small padding adjustments (visual polish)
		btnAddItem.setMargin(new Insets(8, 12, 8, 12));
		btnClear.setMargin(new Insets(8, 12, 8, 12));
		btnSearch.setMargin(new Insets(6, 10, 6, 10));
		btnUpdate.setMargin(new Insets(6, 10, 6, 10));
		btnDelete.setMargin(new Insets(6, 10, 6, 10));
		btnSellItem.setMargin(new Insets(6, 10, 6, 10));
		btnExist.setMargin(new Insets(6, 10, 6, 10));
	}
}
