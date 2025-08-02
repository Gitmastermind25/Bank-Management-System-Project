package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener{
    
    JRadioButton savingaccount, recurringaccount , currentaccount,fixedaccount;
    JCheckBox c1, c2, c3, c4, c5,c6, c7;
    JButton submit, cancel;
    String formno;
    SignupThree(String formno){
        this.formno = formno;
        setLayout(null);
        
        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 25));
        l1.setBounds(280,40,400,40);
        add(l1);
        
        JLabel type = new JLabel("Account Type:");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100,100,400,30);
        add(type);
        
        savingaccount = new JRadioButton("Saving Account");
        savingaccount.setFont(new Font("Raleway",Font.BOLD, 16));
        savingaccount.setBackground(Color.WHITE);
        savingaccount.setBounds(100,140,220,22);
        add(savingaccount);
        
        recurringaccount = new JRadioButton("Recurring Account");
        recurringaccount.setFont(new Font("Raleway",Font.BOLD, 16));
        recurringaccount.setBackground(Color.WHITE);
        recurringaccount.setBounds(400,140,220,22);
        add(recurringaccount);
        
        currentaccount = new JRadioButton("Current Account");
        currentaccount.setFont(new Font("Raleway",Font.BOLD, 16));
        currentaccount.setBackground(Color.WHITE);
        currentaccount.setBounds(100,180,220,22);
        add(currentaccount);
        
        fixedaccount = new JRadioButton("Fixed Deposit Account");
        fixedaccount.setFont(new Font("Raleway",Font.BOLD, 16));
        fixedaccount.setBackground(Color.WHITE);
        fixedaccount.setBounds(400,180,220,22);
        add(fixedaccount);
        
        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(savingaccount);
        groupaccount.add(recurringaccount);
        groupaccount.add(currentaccount);
        groupaccount.add(fixedaccount);
        
        JLabel card = new JLabel("Card Number:");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100,220,200,30);
        add(card);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-2638"); //dummy cardnumber
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330,220,300,30);
        add(number);
        
        JLabel carddetail = new JLabel("Your 16 Digit Card Number"); 
        carddetail.setFont(new Font("Raleway", Font.BOLD, 13));
        carddetail.setBounds(100,250,300,20);
        add(carddetail);
        
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100,280,200,30);
        add(pin);
        
        JLabel pnumber = new JLabel("XXXX"); 
        pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pnumber.setBounds(330,280,300,30);
        add(pnumber);
        
        JLabel pindetail = new JLabel("Your 4 Digit PIN Number"); 
        pindetail.setFont(new Font("Raleway", Font.BOLD, 13));
        pindetail.setBounds(100,310,300,20);
        add(pindetail);
        
        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100,340,200,30);
        add(services);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBounds(100, 380, 200, 30);
        add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway", Font.BOLD, 17));
        c2.setBounds(350, 380, 200, 30);
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBounds(100, 430, 200, 30);
        add(c3);
        
        c4 = new JCheckBox("Email & SMS Aletrs");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBounds(350, 430, 200, 30);
        add(c4);
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBounds(100, 480, 200, 30);
        add(c5);
        
        c6= new JCheckBox("E-Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBounds(350, 480, 200, 30);
        add(c6);
        
        c7= new JCheckBox("I hereby declares that the above entered details are correct to the best of my knowing.");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 16));
        c7.setBounds(100, 540, 685, 30);
        add(c7);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBounds(100, 580, 100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBounds(250, 580, 100, 30);
        submit.addActionListener(this);
        add(submit);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850, 700);
        setLocation(350,0);
        setVisible(true);
  
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == submit){
            String accountType = null;
            if(savingaccount.isSelected()){
                accountType = "Saving Account";                
            }else if(recurringaccount.isSelected()){
                accountType = "Recurring Account";
            }else if(currentaccount.isSelected()){
                accountType = "Current Account";
            }else if(fixedaccount.isSelected()){
                accountType = "Fixed Deposit Account";
            }
            
            Random random = new Random();
            String cardnumber =  ""+ Math.abs((random.nextLong() % 90000000L)+ 50409360000000L);
            
            String pinnumber =  ""+ Math.abs((random.nextLong() % 90000L) + 1000L);
            
            String facility = "";
            if(c1.isSelected()){
                facility = facility +" ATM Card";
            }else if(c2.isSelected()){
                facility = facility +" Internet Banking";
            }else if(c3.isSelected()){
                facility = facility +" Mobile Banking";
            }else if(c4.isSelected()){
                facility = facility +" Email & SMS Alert";
            }else if(c5.isSelected()){
                facility = facility +" Cheque Book";
            }else if(c6.isSelected()){
                facility = facility +" E-Statement";
            }
            try{
                if(accountType.equals("")){
                    JOptionPane.showMessageDialog(null, "Account Type is Required");
                }else {
                    Conn conn =  new Conn();
                    String query1 = "insert into signupthree values('"+formno+"','"+accountType+"','"+cardnumber+"', '"+pinnumber+"','"+facility+"')"; 
                    String query2 = "insert into login values('"+formno+"','"+cardnumber+"', '"+pinnumber+"')"; 
                    conn.s.execute(query1);
                    conn.s.execute(query2);
                    JOptionPane.showMessageDialog(null, "Card Number: "+ cardnumber + "\nPin: " + pinnumber);
                    
                    setVisible(false);
                    new Deposit(pinnumber).setVisible(true);
                }
            }catch(Exception e){
                System.out.println(e);
            }
        }else if(ae.getSource() == cancel){
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    public static void main(String args[]){
        new SignupThree("");
    
    }
}
