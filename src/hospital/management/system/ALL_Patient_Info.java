package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ALL_Patient_Info extends JFrame {
    ALL_Patient_Info(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 1390, 600);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,70,1370,450);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(table);


        try{
            conn c = new conn();
            String q = "select * from Patient_Info";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel labeled = new JLabel("PATIENT DETAILS");
        labeled.setBounds(585,11,250,20);
        labeled.setFont(new Font("Tahoma", Font.BOLD, 20));
        labeled.setForeground(Color.BLACK);
        panel.add(labeled);

        JLabel label1 = new JLabel("ID Type");
        label1.setBounds(11,48,100,18);
        label1.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label1.setForeground(Color.BLACK);
        panel.add(label1);

        JLabel label2 = new JLabel("ID Number");
        label2.setBounds(163,48,100,14);
        label2.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label2.setForeground(Color.BLACK);
        panel.add(label2);

        JLabel label3 = new JLabel("Name");
        label3.setBounds(314,48,100,14);
        label3.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel label4 = new JLabel("Age");
        label4.setBounds(466,45,100,22);
        label4.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JLabel label5 = new JLabel("Gender");
        label5.setBounds(617,48,100,14);
        label5.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label5.setForeground(Color.BLACK);
        panel.add(label5);

        JLabel label6 = new JLabel("Disease");
        label6.setBounds(770,48,100,14);
        label6.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label6.setForeground(Color.BLACK);
        panel.add(label6);

        JLabel label7 = new JLabel("Room");
        label7.setBounds(923,48,100,14);
        label7.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label7.setForeground(Color.BLACK);
        panel.add(label7);

        JLabel label8 = new JLabel("Time");
        label8.setBounds(1073,48,100,14);
        label8.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label8.setForeground(Color.BLACK);
        panel.add(label8);

        JLabel label9 = new JLabel("Deposit");
        label9.setBounds(1229,48,100,18);
        label9.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label9.setForeground(Color.BLACK);
        panel.add(label9);

        JButton button = new JButton("BACK");
        button.setBounds(605, 550, 120, 30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        panel.add(button);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(1400, 600);
        setLayout(null);
        setLocation(260, 280);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ALL_Patient_Info();
    }
}
