package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {
    JTable table;

    Room(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600,150,200,200);
        panel.add(label);

        table = new JTable();
        table.setBounds(10,100,560,400);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma", Font.PLAIN, 16));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel labeled = new JLabel("ROOM INFORMATION");
        labeled.setBounds(320,20,250,20);
        labeled.setFont(new Font("Tahoma", Font.BOLD, 22));
        labeled.setForeground(Color.black);
        panel.add(labeled);

        JLabel label1 = new JLabel("Room No");
        label1.setBounds(12,70,100,15);
        label1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label1.setForeground(Color.BLACK);
        panel.add(label1);

        JLabel label2 = new JLabel("Availability");
        label2.setBounds(150,70,100,15);
        label2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label2.setForeground(Color.BLACK);
        panel.add(label2);

        JLabel label3 = new JLabel("Price");
        label3.setBounds(291,70,100,15);
        label3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel label4 = new JLabel("Bed Type");
        label4.setBounds(429,70,250,15);
        label4.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JButton back = new JButton("Back");
        back.setBounds(360,500,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(900,600);
        setLayout(null);
        setLocation(500,230);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Room();
    }

}
