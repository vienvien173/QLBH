package Phanmemquanlybanhang;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JToolBar;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Label;
import java.awt.TextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import org.eclipse.wb.swing.FocusTraversalOnArray;
import java.awt.Component;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Sanpham {

	private JFrame frame;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Sanpham window = new Sanpham();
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
	public Sanpham() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 892, 547);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Quản lý thông tin sản phẩm");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 32));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(151, 11, 570, 61);
		frame.getContentPane().add(lblNewLabel);
		
		Label label = new Label("Mã SP");
		label.setBounds(101, 104, 60, 21);
		frame.getContentPane().add(label);
		
		Label label_1 = new Label("Đơn giá");
		label_1.setBounds(101, 161, 60, 21);
		frame.getContentPane().add(label_1);
		
		TextField textField = new TextField();
		textField.setBounds(184, 104, 199, 21);
		frame.getContentPane().add(textField);
		
		TextField textField_1 = new TextField();
		textField_1.setBounds(184, 161, 199, 21);
		frame.getContentPane().add(textField_1);
		
		Label label_2 = new Label("Tên SP");
		label_2.setBounds(518, 104, 60, 21);
		frame.getContentPane().add(label_2);
		
		Label label_3 = new Label("Xuất xứ");
		label_3.setBounds(518, 161, 60, 21);
		frame.getContentPane().add(label_3);
		
		Label label_4 = new Label("Loại SP");
		label_4.setBounds(518, 226, 60, 21);
		frame.getContentPane().add(label_4);
		
		TextField textField_2 = new TextField();
		textField_2.setBounds(598, 104, 216, 21);
		frame.getContentPane().add(textField_2);
		
		TextField textField_3 = new TextField();
		textField_3.setBounds(598, 161, 216, 21);
		frame.getContentPane().add(textField_3);
		
		TextField textField_4 = new TextField();
		textField_4.setBounds(598, 226, 216, 21);
		frame.getContentPane().add(textField_4);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 335, 858, 164);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, "", null, null},
				{null, null, null, null, null},
				{null, null, null, "", null},
				{null, null, null, null, null},
			},
			new String[] {
				"M\u00E3 HH", "T\u00EAn HH", "Gi\u00E1", "Xu\u1EA5t x\u1EE9", "Lo\u1EA1i h\u00E0ng"
			}
		));
		scrollPane.setViewportView(table);
		
		JButton btnNewButton = new JButton("Ghi");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBackground(Color.BLACK);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setBounds(72, 279, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Không...");
		btnNewButton_1.setBackground(Color.BLACK);
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_1.setBounds(255, 279, 89, 23);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Sửa");
		btnNewButton_2.setBackground(Color.BLACK);
		btnNewButton_2.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_2.setBounds(472, 279, 89, 23);
		frame.getContentPane().add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Xóa");
		btnNewButton_3.setBackground(Color.BLACK);
		btnNewButton_3.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_3.setBounds(703, 279, 89, 23);
		frame.getContentPane().add(btnNewButton_3);
		frame.getContentPane().setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{lblNewLabel, label, label_1, textField, textField_1, label_2, label_3, label_4, textField_2, textField_3, textField_4, scrollPane, table, btnNewButton, btnNewButton_1, btnNewButton_2, btnNewButton_3}));
	}
}
