package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {
        Employee_info(){
            JPanel panel = new JPanel();
            panel.setBounds(5,5,1790,590);
            panel.setBackground(new Color(109,164,170));
            panel.setLayout(null);
            add(panel);

            JTable table = new JTable();
            table.setBounds(10,100,1780,390);
            table.setBackground(new Color(109,164,170));
            table.setFont(new Font("Tahoma", Font.PLAIN, 15));
            panel.add(table);

            try{
                conn c = new conn();
                String q = "select * from EMP_INFO";
                ResultSet resultSet = c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch (Exception e){
                e.printStackTrace();
            }

            JLabel labeled = new JLabel("EMPLOYEE DETAILS");
            labeled.setBounds(765,20,250,20);
            labeled.setFont(new Font("Tahoma", Font.BOLD, 20));
            labeled.setForeground(Color.BLACK);
            panel.add(labeled);

            JLabel label1 = new JLabel("Employee Id");
            label1.setBounds(10,70,110,20);
            label1.setFont(new Font("Times New Roman", Font.BOLD, 18));
            label1.setForeground(Color.BLACK);
            panel.add(label1);

            JLabel label2 = new JLabel("Name");
            label2.setBounds(366,70,70,20);
            label2.setFont(new Font("Times New Roman", Font.BOLD, 18));
            label2.setForeground(Color.BLACK);
            panel.add(label2);

            JLabel label3 = new JLabel("Role");
            label3.setBounds(722,70,120,20);
            label3.setFont(new Font("Times New Roman", Font.BOLD, 18));
            label3.setForeground(Color.BLACK);
            panel.add(label3);

            JLabel label4 = new JLabel("Department");
            label4.setBounds(1077,70,150,20);
            label4.setFont(new Font("Times New Roman", Font.BOLD, 18));
            label4.setForeground(Color.BLACK);
            panel.add(label4);

            JLabel label5 = new JLabel("Description");
            label5.setBounds(1434,70,90,20);
            label5.setFont(new Font("Times New Roman", Font.BOLD, 18));
            label5.setForeground(Color.BLACK);
            panel.add(label5);


            JButton button = new JButton("BACK");
            button.setBounds(800,500,120,30);
            button.setBackground(Color.BLACK);
            button.setForeground(Color.white);
            button.setFocusPainted(false);
            panel.add(button);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    setVisible(false);
                }
            });

            setUndecorated(true);
            setSize(1800,600);
            setLayout(null);
            setLocation(70,230);
            setVisible(true);

        }
        public static void main(String[] args) {
            new Employee_info();
        }
}
