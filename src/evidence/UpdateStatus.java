package evidence;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateStatus extends JFrame implements ActionListener {

    JTextField id, status;

    public UpdateStatus() {
        setTitle("Update Status");
        setSize(300,150);
        setLayout(new GridLayout(3,2));

        id = new JTextField();
        status = new JTextField();

        add(new JLabel("Evidence ID")); add(id);
        add(new JLabel("New Status")); add(status);

        JButton btn = new JButton("Update");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "UPDATE evidence SET status=? WHERE id=?"
            );

            pst.setString(1, status.getText());
            pst.setInt(2, Integer.parseInt(id.getText()));
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Status Updated");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
