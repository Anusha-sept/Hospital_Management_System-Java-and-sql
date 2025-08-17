package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class patient_discharge extends JFrame {

    patient_discharge(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel label1 = new JLabel("CHECK-OUT");
        label1.setBounds(320,20,150,20);
        label1.setFont(new Font("Tahoma", Font.BOLD, 24));
        label1.setForeground(Color.BLACK);
        panel.add(label1);

        JLabel label2 = new JLabel("Customer ID");
        label2.setBounds(30,80,150,20);
        label2.setFont(new Font("Tahoma", Font.BOLD, 16));
        label2.setForeground(Color.BLACK);
        panel.add(label2);

        Choice choice = new Choice();
        choice.setBounds(320,80,150,20);
        choice.setBackground(Color.black);
        choice.setForeground(Color.white);
        panel.add(choice);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from Patient_Info");
                    while(resultSet.next()){
                        choice.add(resultSet.getString("number"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }



        JLabel label3 = new JLabel("Room Number");
        label3.setBounds(30,130,150,20);
        label3.setFont(new Font("Tahoma", Font.BOLD, 16));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel RNo = new JLabel();
        RNo.setBounds(320,130,150,20);
        RNo.setFont(new Font("Tahoma", Font.BOLD, 16));
        RNo.setForeground(Color.BLACK);
        panel.add(RNo);

        JLabel label4 = new JLabel("In Time");
        label4.setBounds(30,180,150,20);
        label4.setFont(new Font("Tahoma", Font.BOLD, 16));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JLabel INTime = new JLabel();
        INTime.setBounds(320,180,250,20);
        INTime.setFont(new Font("Tahoma", Font.BOLD, 16));
        INTime.setForeground(Color.BLACK);
        panel.add(INTime);

        JLabel label5 = new JLabel("Out Time");
        label5.setBounds(30,230,200,20);
        label5.setFont(new Font("Tahoma", Font.BOLD, 16));
        label5.setForeground(Color.BLACK);
        panel.add(label5);

        Date date = new Date();

        JLabel OUTTime = new JLabel(""+date);
        OUTTime.setBounds(320,230,300,20);
        OUTTime.setFont(new Font("Tahoma", Font.BOLD, 16));
        OUTTime.setForeground(Color.BLACK);
        panel.add(OUTTime);

        JButton discharge = new JButton("Discharge");
        discharge.setBounds(30,300,120,30);
        discharge.setBackground(Color.black);
        discharge.setForeground(Color.white);
        discharge.setFocusPainted(false);
        panel.add(discharge);
        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();
                try{
                    c.statement.executeUpdate("delete from Patient_Info where number ='"+choice.getSelectedItem()+"'");
                    c.statement.executeUpdate("update room set Availability = 'Available' where room_no='"+RNo.getText()+"'");
                    JOptionPane.showMessageDialog(null,"Discharged Successfully");
                    setVisible(false);

                }catch (Exception E){
                    E.printStackTrace();
                }

            }
        });

        JButton Check = new JButton("Check");
        Check.setBounds(165,300,120,30);
        Check.setBackground(Color.black);
        Check.setForeground(Color.white);
        Check.setFocusPainted(false);
        panel.add(Check);
        Check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();
                try{
                    ResultSet resultSet = c.statement.executeQuery("select * from Patient_Info where number='"+choice.getSelectedItem()+"'");
                    while (resultSet.next()){
                        RNo.setText(resultSet.getString("Room_Number"));
                        INTime.setText(resultSet.getString("Time"));
                    }
            }catch (Exception E){
                E.printStackTrace();
                }
            }
        });


        JButton Back = new JButton("Back");
        Back.setBounds(300,300,120,30);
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
        setSize(800,400);
        setLayout(null);
        setLocation(565,300);
        setVisible(true);
    }
    public static void main(String[] args) {
        new patient_discharge();
    }
}
