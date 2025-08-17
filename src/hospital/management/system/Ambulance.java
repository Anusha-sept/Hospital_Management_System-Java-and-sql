package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame{

    Ambulance(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 1200, 590);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,70,1180,430);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma", Font.PLAIN, 17));
        panel.add(table);


        try{
            conn c = new conn();
            String q = "select * from Ambulance";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel labeled = new JLabel("AMBULANCE DETAILS");
        labeled.setBounds(485,13,250,20);
        labeled.setFont(new Font("Tahoma", Font.BOLD, 18));
        labeled.setForeground(Color.BLACK);
        panel.add(labeled);

        JLabel label1 = new JLabel("Driver Id");
        label1.setBounds(11,46,100,14);
        label1.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label1.setForeground(Color.BLACK);
        panel.add(label1);

        JLabel label2 = new JLabel("Driver Name");
        label2.setBounds(180,46,120,14);
        label2.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label2.setForeground(Color.BLACK);
        panel.add(label2);

        JLabel label3 = new JLabel("Status");
        label3.setBounds(349,46,100,14);
        label3.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel label4 = new JLabel("Contact Number");
        label4.setBounds(516,46,180,14);
        label4.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JLabel label5 = new JLabel("Ambulance Id");
        label5.setBounds(685,46,150,14);
        label5.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label5.setForeground(Color.BLACK);
        panel.add(label5);

        JLabel label6 = new JLabel("Ambulance Type");
        label6.setBounds(853,46,150,14);
        label6.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label6.setForeground(Color.BLACK);
        panel.add(label6);

        JLabel label7 = new JLabel("Vehicle Number");
        label7.setBounds(1023,46,150,14);
        label7.setFont(new Font("Times New Roman", Font.BOLD, 19));
        label7.setForeground(Color.BLACK);
        panel.add(label7);




        JButton button = new JButton("BACK");
        button.setBounds(520, 500, 120, 30);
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
        setSize(1200, 600);
        setLayout(null);
        setLocation(400, 280);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Ambulance();
    }
}
