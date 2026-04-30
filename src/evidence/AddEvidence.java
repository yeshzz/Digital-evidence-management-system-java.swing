package evidence;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddEvidence extends JFrame implements ActionListener {

    JTextField id, caseId, description;

    public AddEvidence() {
        setTitle("Add Evidence");
        setSize(300,200);
        setLayout(new GridLayout(4,2));

        id = new JTextField();
        caseId = new JTextField();
        description = new JTextField();

        add(new JLabel("Evidence ID")); add(id);
        add(new JLabel("Case ID")); add(caseId);
        add(new JLabel("Description")); add(description);

        JButton btn = new JButton("Add");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO evidence VALUES (?, ?, ?, 'Stored')"
            );

            pst.setInt(1, Integer.parseInt(id.getText()));
            pst.setInt(2, Integer.parseInt(caseId.getText()));
            pst.setString(3, description.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Evidence Added");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
