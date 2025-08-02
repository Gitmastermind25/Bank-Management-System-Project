package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
public class FastCash extends JFrame implements ActionListener{
    JButton hundred, fivehundred, onethousand,twothousand,fivethousand, tenthousand,exit;
    String pinnumber;

    FastCash(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text = new JLabel("Select Withdrawl Amount");
        text.setBounds(145,230, 700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System" , Font.BOLD,16));
        image.add(text);
        
        hundred = new JButton("Rs 100");
        hundred.setBounds(130,325,130,23);
        hundred.addActionListener(this);
        hundred.setFont(new Font("System" , Font.BOLD,12));
        image.add(hundred);
        
        fivehundred = new JButton("Rs 500");
        fivehundred.setBounds(265,325,130,23);
        fivehundred.addActionListener(this);
        fivehundred.setFont(new Font("System" , Font.BOLD,12));
        image.add(fivehundred);
        
        onethousand= new JButton("Rs 1000");
        onethousand.setBounds(130,350,130,23);
        onethousand.addActionListener(this);
        onethousand.setFont(new Font("System" , Font.BOLD,12));
        image.add(onethousand);
        
        twothousand = new JButton("Rs 2000");
        twothousand.setBounds(265,350,130,23);
        twothousand.addActionListener(this);
        twothousand.setFont(new Font("System" , Font.BOLD,12));
        image.add(twothousand);
        
        fivethousand = new JButton("Rs 5000");
        fivethousand.setBounds(130,375,130,23);
        fivethousand.addActionListener(this);
        fivethousand.setFont(new Font("System" , Font.BOLD,12));
        image.add(fivethousand);
        
        tenthousand = new JButton("Rs 10,000");
        tenthousand.setBounds(265,375,130,23);
        tenthousand.addActionListener(this);
        tenthousand.setFont(new Font("System" , Font.BOLD,12));
        image.add(tenthousand);
        
        exit = new JButton("Back");
        exit.setBounds(130,400,130,23);
        exit.addActionListener(this);
        exit.setFont(new Font("System" , Font.BOLD,12));
        image.add(exit);

        
        setSize(700,700);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
        
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == exit){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else{
            String amount = ((JButton)ae.getSource()).getText().substring(3);
            Conn c = new Conn();
            try{
                ResultSet rs = c.s.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
                int balance = 0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance +=Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -=Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != exit && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }
                
                Date date = new Date();
                String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs"+amount +" Deposited Sucessfully");
                
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
    
    public static void main(String args[]){
        new FastCash("");
    }
    
}
