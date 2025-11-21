import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class regform2 extends JFrame {
    JTextField idField, nameField, addressField, contactField;
    JRadioButton maleBtn, femaleBtn;
    JButton registerBtn, exitBtn;
    JTable table;
    DefaultTableModel model;
    Connection conn;

    public regform2() {
        setTitle("Registration Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 400);
        setLayout(null);

        // MySQL Database connection and table creation
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/registration2", 
                "root",       
                "1234" 
            );
        } catch(Exception e){
            JOptionPane.showMessageDialog(this,"Database connection failed:\n" + e.getMessage());
            e.printStackTrace();
        }

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBounds(25, 25, 350, 300);
        formPanel.setBorder(BorderFactory.createTitledBorder("Registration Form"));

        JLabel idLbl = new JLabel("ID");
        idLbl.setBounds(30, 40, 100, 25);
        formPanel.add(idLbl);

        idField = new JTextField();
        idField.setBounds(130, 40, 180, 25);
        formPanel.add(idField);

        JLabel nameLbl = new JLabel("Name");
        nameLbl.setBounds(30, 80, 100, 25);
        formPanel.add(nameLbl);

        nameField = new JTextField();
        nameField.setBounds(130, 80, 180, 25);
        formPanel.add(nameField);

        JLabel genderLbl = new JLabel("Gender");
        genderLbl.setBounds(30, 120, 100, 25);
        formPanel.add(genderLbl);

        maleBtn = new JRadioButton("Male");
        maleBtn.setBounds(130, 120, 70, 25);

        femaleBtn = new JRadioButton("Female");
        femaleBtn.setBounds(210, 120, 80, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        formPanel.add(maleBtn);
        formPanel.add(femaleBtn);

        JLabel addressLbl = new JLabel("Address");
        addressLbl.setBounds(30, 160, 100, 25);
        formPanel.add(addressLbl);

        addressField = new JTextField();
        addressField.setBounds(130, 160, 180, 25);
        formPanel.add(addressField);

        JLabel contactLbl = new JLabel("contact");
        contactLbl.setBounds(30, 200, 100, 25);
        formPanel.add(contactLbl);

        contactField = new JTextField();
        contactField.setBounds(130, 200, 180, 25);
        formPanel.add(contactField);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(60, 240, 100, 30);
        exitBtn.addActionListener(e -> System.exit(0));
        formPanel.add(exitBtn);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(190, 240, 120, 30);
        formPanel.add(registerBtn);

        add(formPanel);

        // Table for displaying registered data
        String[] colNames = {"ID", "Name", "Gender", "Address", "contact"};
        model = new DefaultTableModel(colNames, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(400, 25, 360, 300);
        add(scrollPane);

        // Register button action
        registerBtn.addActionListener(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "";
            String address = addressField.getText();
            String contact = contactField.getText();

            if (id.equals("") || name.equals("") || gender.equals("") || address.equals("") || contact.equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            // Insert to database
            try {
                PreparedStatement ps = conn.prepareStatement(
                   "INSERT INTO users (id, name, gender, address, contact) VALUES (?, ?, ?, ?, ?)"
                );
                ps.setInt(1, Integer.parseInt(id));
                ps.setString(2, name);
                ps.setString(3, gender);
                ps.setString(4, address);
                ps.setString(5, contact);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registered Successfully!");

                // Also update table display
                model.addRow(new Object[]{id, name, gender, address, contact});
                idField.setText("");
                nameField.setText("");
                genderGroup.clearSelection();
                addressField.setText("");
                contactField.setText("");
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Error saving record: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new regform2().setVisible(true));
    }
}
