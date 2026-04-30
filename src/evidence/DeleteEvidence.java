package evidence;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteEvidence extends JFrame implements ActionListener {

    JTextField id;

    public DeleteEvidence() {
        setTitle("Delete Evidence");
        setSize(300,150);
        setLayout(new GridLayout(2,2));

        id = new JTextField();
        add(new JLabel("Evidence ID")); add(id);

        JButton btn = new JButton("Delete");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "DELETE FROM evidence WHERE id=?"
            );

            pst.setInt(1, Integer.parseInt(id.getText()));
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Evidence Deleted");
            dispose(); new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
