package GUI.Product;

import GUI.*;
import GUI.Product.*;
import Entity.Product;
import EntityList.ProductList;
import File.ProductIO.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class ProductPage implements ActionListener {
	
	JFrame frame;
	JTextArea textArea;
	JPanel topPanel, middlePanel, bottomPanel;
	JLabel label, label2, label3, label4, label5, label6, label7, label8, label9;
	JButton backButton, homeButton, deleteButton, searchButton, showAllButton, addButton;
	JTextField tf3, tf4, tf5, tf7, tf8;
	JComboBox  cb1, cb2;
	String type[] = {" ", "Food", "Beverages", "Furniture", "Electronics", "Home Appliances",
			"Clothing", "Personal Care", "Sports", "Fitness", "Health", "Medicine",
			"Beauty Product", "Other"};
	String country[] = {" ", "Australia", "Bangladesh", "Brazil", "Canada", "China", 
			"France", "Germany", "India", "Indonesia", "Italy", "Japan", "Pakistan",
			"Russia", "Saudi Arabia", "South Korea", "Switzerland", "Taiwan", "Turkey",
			"United Kingdom", "United States", "Vietnam"};
	
	Font f30 = new Font("Times New Roman", Font.PLAIN, 30);
	Font f20 = new Font("Times New Roman", Font.PLAIN, 20);
	Font f20b = new Font("Times New Roman", Font.BOLD, 20);
		
	public ProductPage(){
		
		this.products = products;
			
		int tf = 60; //text field vertical positioning start
		int tfS = 330; //text field start
		int tfL = 300; //text field length
		int txtS = 10; //text start
		int gap = 40;
		
		label = new JLabel("Insert New Product");
		label.setForeground(Color.magenta);
		label.setBounds(310,30,700,40);
		label.setFont(new Font("Algerian", Font.ITALIC, 33));
		
		label2 = new JLabel("Put all details of the product...");
		label2.setForeground(Color.magenta);
		label2.setBounds(80, 10, 700, 40);
		label2.setFont(new Font("Times New Roman", Font.PLAIN, 35));
		
		label3 = new JLabel("Product Name: ");
		label3.setForeground(Color.black);
		label3.setBounds(txtS, tf, 300, 35);
		label3.setFont(f30);
		
		tf3 = new JTextField();
		tf3.setBounds(tfS, tf, tfL, 35);
		tf3.setBackground(Color.lightGray);
		tf3.setFont(f30);
		tf3.setForeground(Color.black);
		
		tf += gap;
		label4 = new JLabel("Product ID: ");
		label4.setForeground(Color.black);
		label4.setBounds(txtS, tf, tfL, 35);
		label4.setFont(f30);
		
		tf4 = new JTextField();
		tf4.setBounds(tfS, tf, tfL, 35);
		tf4.setBackground(Color.lightGray);
		tf4.setFont(f30);
		tf4.setForeground(Color.black);
		
		tf += gap;
		label5 = new JLabel("Product Price: ");
		label5.setForeground(Color.black);
		label5.setBounds(txtS, tf, tfL, 35);
		label5.setFont(f30);
		
		tf5 = new JTextField();
		tf5.setBounds(tfS, tf, tfL, 35);
		tf5.setBackground(Color.lightGray);
		tf5.setFont(f30);
		tf5.setForeground(Color.black);
		
		tf += gap;
		label6 = new JLabel("Product Type: ");
		label6.setForeground(Color.black);
		label6.setBounds(txtS, tf, tfL, 35);
		label6.setFont(f30);
		
		cb1 = new JComboBox(type);
		cb1.setBounds(tfS, tf, tfL - 20, 35);
		cb1.setBackground(Color.lightGray);
		cb1.setFont(f30);
		cb1.setForeground(Color.black);
		
		tf += gap;
		label7 = new JLabel("Manufacturer Company:");
		label7.setForeground(Color.black);
		label7.setBounds(txtS, tf, tfL, 35);
		label7.setFont(f30);
		
		tf7 = new JTextField();
		tf7.setBounds(tfS, tf, tfL, 35);
		tf7.setBackground(Color.lightGray);
		tf7.setFont(f30);
		tf7.setForeground(Color.black);
		
		tf += gap;
		label8 = new JLabel("Manufactured Date: ");
		label8.setForeground(Color.black);
		label8.setBounds(txtS, tf, tfL, 35);
		label8.setFont(f30);
		
		tf8 = new JTextField();
		tf8.setBounds(tfS, tf, tfL, 35);
		tf8.setBackground(Color.lightGray);
		tf8.setFont(f30);
		tf8.setForeground(Color.black);
		
		tf += gap;
		label9 = new JLabel("Product origin: ");
		label9.setForeground(Color.black);
		label9.setBounds(txtS, tf, tfL - 20, 35);
		label9.setFont(f30);
		
		cb2 = new JComboBox(country);
		cb2.setBounds(tfS, tf, tfL, 35);
		//cb2.setBackground(Color.green);
		cb2.setFont(f30);
		cb2.setForeground(Color.black);
		
		//Text Area for data Display
		textArea = new JTextArea();
		textArea.setFont(f20b);
		textArea.setBackground(Color.black);
		textArea.setForeground(Color.white);
		
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(650,20,310,550);
				
		updateTextArea();
		
		tf += gap;
		//add Button
		addButton = new JButton("Add Product");
      	addButton.setBounds(tfS + 30, tf, tfL - 100, 35);
      	addButton.setBackground(new Color(0x50AB60));
      	addButton.setForeground(Color.white);
      	addButton.setFont(f30);
      	addButton.setFocusable(false); 
      	addButton.addActionListener(this);
		
		tf += gap;
		//Delete Button
		deleteButton = new JButton("Delete Product");
      	deleteButton.setBounds(tfS + 30, tf, tfL - 100, 35);
      	deleteButton.setBackground(Color.red);
      	deleteButton.setForeground(Color.white);
      	deleteButton.setFont(f20);
      	deleteButton.setFocusable(false); 
      	deleteButton.addActionListener(this);
		
		tf += gap;
		//search Button
		searchButton = new JButton("Search Product");
      	searchButton.setBounds(tfS + 30, tf, tfL - 100, 35);
      	searchButton.setBackground(Color.cyan);
      	searchButton.setForeground(Color.black);
      	searchButton.setFont(f20);
      	searchButton.setFocusable(false); 
      	//searchButton.addActionListener(this);
		
		tf += gap;
		//showAll Button
		showAllButton = new JButton("Show All Product");
      	showAllButton.setBounds(tfS + 30, tf, tfL - 100, 35);
      	showAllButton.setBackground(Color.cyan);
      	showAllButton.setForeground(Color.black);
      	showAllButton.setFont(f20);
      	showAllButton.setFocusable(false); 
      	//showAllButton.addActionListener(this);
					
				//Back button
      	backButton = new JButton("<Back");
      	backButton.setBounds(850, 3, 100, 30);
      	backButton.setBackground(new Color(0x50AB60));
      	backButton.setForeground(Color.white);
      	backButton.setFocusable(false);
      	backButton.setFont(f20);
      	backButton.addActionListener(this);
      	
      	 		//Home Button
      	homeButton = new JButton("<Home");
      	homeButton.setBounds(50, 3, 100, 30);
      	homeButton.setBackground(new Color(0x50AB60));
      	homeButton.setForeground(Color.white);
      	homeButton.setFocusable(false);
      	homeButton.setFont(f20);
      	homeButton.addActionListener(this);
      	      	
      	topPanel = new JPanel();
		topPanel.setLayout(null);
		topPanel.setBounds(0, 0, 1000, 80);
		topPanel.add(label);
		topPanel.setBackground(Color.cyan);
		
		middlePanel = new JPanel();
		middlePanel.setBounds(0, 80, 1000, 595);
		middlePanel.setLayout(null);
		middlePanel.setBackground(new Color(0xD4FFFD));
		middlePanel.add(label2);
		middlePanel.add(label3);
		middlePanel.add(tf3);
		middlePanel.add(label4);
		middlePanel.add(tf4);
		middlePanel.add(label5);
		middlePanel.add(tf5);
		middlePanel.add(label6);
		middlePanel.add(cb1);
		middlePanel.add(label7);
		middlePanel.add(tf7);
		middlePanel.add(label8);
		middlePanel.add(tf8);
		middlePanel.add(label9);
		middlePanel.add(cb2);
		middlePanel.add(addButton);
		middlePanel.add(deleteButton);
		middlePanel.add(showAllButton);
		middlePanel.add(searchButton);
		middlePanel.add(jsp);
										
		bottomPanel = new JPanel();
		bottomPanel.setLayout(null);
		bottomPanel.setBounds(0, 675, 1000, 75);
		bottomPanel.setBackground(Color.cyan);
		bottomPanel.add(backButton);
		bottomPanel.add(homeButton);
				
		frame = new JFrame("Insert product");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1000, 750);
		frame.setLocation(250, 50);
		frame.setLayout(null);
		frame.add(topPanel);
		frame.add(middlePanel);
		frame.add(bottomPanel);
		frame.setResizable(false);
		frame.setVisible(true);
		
	}
	ProductList products = new ProductList();
	@Override
    public void actionPerformed(ActionEvent e){
		
		if (e.getSource() == backButton){
			new HomePage();
			frame.dispose();
		}
		if (e.getSource() == homeButton) {
  			new HomePage();
  			frame.dispose();
  		}
		if(e.getSource() == addButton){
			if(!tf3.getText().isEmpty() && !tf4.getText().isEmpty() && !tf5.getText().isEmpty()) {
				Product p = new Product(tf3.getText(), tf4.getText(), Double.parseDouble(tf5.getText()), cb1.getSelectedItem(), tf7.getText(), tf8.getText(), cb2.getSelectedItem());
				products.insertProduct(p);
				ProductFileIO.addProduct(p);
				JOptionPane.showMessageDialog(frame, "New Product Added Successful...",
						"Information", JOptionPane.INFORMATION_MESSAGE);
				updateTextArea();
			}
		else {					
			JOptionPane.showMessageDialog(frame, "Please input product's Name, ID and price",
					"Error", JOptionPane.ERROR_MESSAGE);
			}
		}
		if(e.getSource() == deleteButton){
			Product p = products.getByProductId(tf4.getText());
			if(p!=null){
				products.removeProduct(tf4.getText());
				JOptionPane.showMessageDialog(frame,"Product Deleted");
				
			}
			else{
				JOptionPane.showMessageDialog(frame,"Product Not Found","Warning",JOptionPane.ERROR_MESSAGE);
			}
			updateTextArea();
		}
	}
	public void updateTextArea(){
		
		textArea.setText(products.getAllProductAsString());
		}

}
