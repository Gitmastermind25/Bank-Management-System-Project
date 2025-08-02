package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener{
    JButton deposit, withdrawl, ministatement,pinchange,fastcash, balanceenquiry,exit;
    String pinnumber;

    Transactions(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text = new JLabel("Please Select your Transaction");
        text.setBounds(145,230, 700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System" , Font.BOLD,16));
        image.add(text);
        
        deposit = new JButton("Deposit");
        deposit.setBounds(130,325,130,23);
        deposit.addActionListener(this);
        deposit.setFont(new Font("System" , Font.BOLD,12));
        image.add(deposit);
        
        withdrawl = new JButton("Cash Withdrawl");
        withdrawl.setBounds(265,325,130,23);
        withdrawl.addActionListener(this);
        withdrawl.setFont(new Font("System" , Font.BOLD,12));
        image.add(withdrawl);
        
        fastcash = new JButton("Fast Cash");
        fastcash.setBounds(130,350,130,23);
        fastcash.addActionListener(this);
        fastcash.setFont(new Font("System" , Font.BOLD,12));
        image.add(fastcash);
        
        ministatement = new JButton("Ministatement");
        ministatement.setBounds(265,350,130,23);
        ministatement.addActionListener(this);
        ministatement.setFont(new Font("System" , Font.BOLD,12));
        image.add(ministatement);
        
        pinchange = new JButton("Pinchange");
        pinchange.setBounds(130,375,130,23);
        pinchange.addActionListener(this);
        pinchange.setFont(new Font("System" , Font.BOLD,12));
        image.add(pinchange);
        
        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setBounds(265,375,130,23);
        balanceenquiry.addActionListener(this);
        balanceenquiry.setFont(new Font("System" , Font.BOLD,12));
        image.add(balanceenquiry);
        
        exit = new JButton("Exit");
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
            System.exit(0);
        }else if (ae.getSource() == deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource() == withdrawl){
            setVisible(false);
            new Withdrawl(pinnumber).setVisible(true);
        }else if(ae.getSource() == fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        }else if(ae.getSource() == pinchange){
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
        }
        
    }
    
    public static void main(String args[]){
        new Transactions("");
    }
    
}
