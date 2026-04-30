package evidence;

import javax.swing.*;
import java.sql.*;

public class ViewEvidence extends JFrame {

    JTextArea area;

    public ViewEvidence() {
        setTitle("Evidence Records");
        setSize(500,300);

        area = new JTextArea();
        add(new JScrollPane(area));

        load();
        setVisible(true);
    }

    void load() {
        try (Connection con = DBConnection.getConnection()) {

            ResultSet rs = con.createStatement().executeQuery(
                "SELECT * FROM evidence"
            );

            while (rs.next()) {
                area.append(
                    "ID: " + rs.getInt("id") +
                    " | Case: " + rs.getInt("case_id") +
                    " | Desc: " + rs.getString("description") +
                    " | Status: " + rs.getString("status") + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
