
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class PinChange extends JFrame implements ActionListener {
    
    JPasswordField pin,repin;
    JButton change,back;
    String pinnumber;
    PinChange(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setBounds(180,230, 700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System" , Font.BOLD,16));
        image.add(text);
        
        JLabel pintext = new JLabel("NEW PIN:");
        pintext.setBounds(130,280,300,25);
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System" , Font.BOLD,14));
        image.add(pintext);
        
        pin = new JPasswordField();
        pin.setFont(new Font("Raleway" , Font.BOLD,16));
        pin.setBounds(260,283,140, 22);
        image.add(pin);

        JLabel repintext = new JLabel("Re-Enter New PIN:");
        repintext.setBounds(130,320,300,25);
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System" , Font.BOLD,14));
        image.add(repintext);
        
        repin = new JPasswordField();
        repin.setFont(new Font("Raleway" , Font.BOLD,16));
        repin.setBounds(260,320,140,22);
        image.add(repin);
        
        change = new JButton("CHANGE");
        change.setBounds(290, 378,110,23);
        change.addActionListener(this);
        image.add(change);
        
        back = new JButton("BACK");
        back.setBounds(290,405,110,23);
        back.addActionListener(this);
        image.add(back);
        
        
        setSize(700,700);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);              
    }
    public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == change) {
        try {
            String npin = pin.getText();
            String rpin = repin.getText();

            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            if(npin.equals("")){
                JOptionPane.showMessageDialog(null, "Please enter new PIN");
                return;
            }if(rpin.equals("")){
                JOptionPane.showMessageDialog(null, "Please re-enter new PIN");
                return;
            }
            
            Conn conn = new Conn();
            String query1 = "update bank set pinnumber = '"+rpin+"' where pinnumber ='"+pinnumber+"'";
            String query2 = "update login set pinnumber = '"+rpin+"' where pinnumber='"+pinnumber+"'";
            String query3 = "update signupthree set pinnumber = '"+rpin+"' where pinnumber ='"+pinnumber+"'";

            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);
            JOptionPane.showMessageDialog(null, "PIN changed successfully");
            setVisible(false);
            new Transactions(rpin).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }
    } else {
        setVisible(false);
        new Transactions(pinnumber).setVisible(true);
    }
}

    public static void main(String[] args) {
    new PinChange("").setVisible(true);
    }
}
