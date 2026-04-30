package evidence;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Digital Evidence Management System");
        setSize(650,300);
        setLayout(new FlowLayout());

        JButton addEvidence = new JButton("Add Evidence");
        JButton viewEvidence = new JButton("View Evidence");
        JButton updateStatus = new JButton("Update Status");
        JButton deleteEvidence = new JButton("Delete Evidence");

        add(addEvidence);
        add(viewEvidence);
        add(updateStatus);
        add(deleteEvidence);

        addEvidence.addActionListener(e -> new AddEvidence());
        viewEvidence.addActionListener(e -> new ViewEvidence());
        updateStatus.addActionListener(e -> new UpdateStatus());
        deleteEvidence.addActionListener(e -> new DeleteEvidence());

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
