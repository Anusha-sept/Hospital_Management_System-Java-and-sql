package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {

    Choice choice;

    JTable table;

    SearchRoom(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel Search = new JLabel("SEARCH ROOM");
        Search.setBounds(268,11,186,31);
        Search.setForeground(Color.black);
        Search.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(Search);

        JLabel status = new JLabel("Status :");
        status.setBounds(70,73,80,20);
        status.setForeground(Color.black);
        status.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(status);

        choice = new Choice();
        choice.setBounds(170,70,120,20);
        choice.add("Available");
        choice.add("Occupied");
        choice.setBackground(Color.black);
        choice.setForeground(Color.white);
        panel.add(choice);

        table = new JTable();
        table.setBounds(0,140,700,270);
        table.setBackground(new Color(90,156,163));
        table.setForeground(Color.black);
        panel.add(table);

        try{
            conn c = new conn();
            String q = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel Roomno = new JLabel("Room Number");
        Roomno.setBounds(0,120,150,20);
        Roomno.setForeground(Color.black);
        Roomno.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(Roomno);

        JLabel availability = new JLabel("Availability");
        availability.setBounds(175,120,150,20);
        availability.setForeground(Color.black);
        availability.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(availability);

        JLabel price = new JLabel("Price");
        price.setBounds(350,120,150,20);
        price.setForeground(Color.black);
        price.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(price);

        JLabel Bed = new JLabel("Bed Type");
        Bed.setBounds(525,120,150,20);
        Bed.setForeground(Color.black);
        Bed.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(Bed);

        JButton search = new JButton("Search");
        search.setBounds(190,430,120,25);
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.setFocusPainted(false);
        panel.add(search);
        search.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from Room where Availability = '" + choice.getSelectedItem()+ "'";
                try{
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton Back = new JButton("Back");
        Back.setBounds(380,430,120,25);
        Back.setBackground(Color.black);
        Back.setForeground(Color.white);
        Back.setFocusPainted(false);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(700,500);
        setLayout(null);
        setLocation(620,280);
        setVisible(true);

    }
    public static void main(String[] args) {
        new SearchRoom();
    }
}
