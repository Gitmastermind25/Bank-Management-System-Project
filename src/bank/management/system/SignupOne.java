package bank.management.system;

import java.awt.*;                            // For GUI components
import javax.swing.*;                         // For Swing components like JFrame, JButton, etc.
import java.util.*;                           // For Random number generation
import com.toedter.calendar.JDateChooser;     // For date picker
import java.awt.event.*;                      // For handling events like button clicks

public class SignupOne extends JFrame implements ActionListener{
    // Variables for form number, text fields, buttons, radio buttons, and date chooser
    long random;
    JTextField nameTextField, fnameTextField, emailTextField,addressTextField,cityTextField, stateTextField,pinTextField;
    JButton next;
    JRadioButton male, female, other, married, unmarried;
    JDateChooser dateChooser;
    
    
    SignupOne(){
        // Setting layout to null for absolute positioning
        setLayout(null);
        
        // Generating a random 4-digit application form number
        Random ran = new Random();
        random = Math.abs((ran.nextLong()% 9000L)+ 1000L);
        
        // Label for the application form number
        JLabel formno = new JLabel("APPLICATION FROM NO. "+random);
        formno.setFont(new Font("Raleway",Font.BOLD,38 ));
        formno.setBounds(140,10,600,40);
        add(formno);
        
        // Label for page title
        JLabel personalDetails = new JLabel("Page 1: Personal Details ");
        personalDetails.setFont(new Font("Raleway",Font.BOLD,22 ));
        personalDetails.setBounds(290,70,400,30);
        add(personalDetails);
        
        // Label and text field for name
        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway",Font.BOLD,20));
        name.setBounds(100,120,100,30);
        add(name);
        
        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        nameTextField.setBounds(300,120,400,30);
        add(nameTextField);
        
        // Label and text field for father's name
        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        fname.setBounds(100,170,200,30);
        add(fname);
        
        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        fnameTextField.setBounds(300,170,400,30);
        add(fnameTextField);
        
        // Label and date chooser for date of birth
        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,220,200,30);
        add(dob);
        
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,220,400,30);
        dateChooser.setForeground(Color.BLACK);
        add(dateChooser);
        
        // Label and radio buttons for gender
        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,260,200,30);
        add(gender);
        
        male = new JRadioButton("Male");
        male.setBounds(300,260,60,30);
        male.setBackground(Color.WHITE);
        add(male);
        
        female = new JRadioButton("Female");
        female.setBounds(450,260,120,30);
        female.setBackground(Color.WHITE);
        add(female);
        
        // Grouping gender radio buttons
        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        
        JLabel email = new JLabel("Email Address:");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,300,200,30);
        add(email);
        
        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        emailTextField.setBounds(300,300,400,30);
        add(emailTextField);
        
        
        JLabel martial = new JLabel("Martial Status:");
        martial.setFont(new Font("Raleway",Font.BOLD,20));
        martial.setBounds(100,340,200,30);
        add(martial);
        
        married = new JRadioButton("Married");
        married.setBounds(300,340,100,30);
        married.setBackground(Color.WHITE);
        add(married);
        
        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450,340,100,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);
        
        other = new JRadioButton("Other");
        other.setBounds(630,340,100,30);
        other.setBackground(Color.WHITE);
        add(other);
        
        ButtonGroup maritalgroup = new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);
        
        JLabel address = new JLabel("Address:");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,400,200,30);
        add(address);
        
        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        addressTextField.setBounds(300,400,400,30);
        add(addressTextField);
        
        
        JLabel city = new JLabel("City:");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,440,200,30);
        add(city);
        
        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        cityTextField.setBounds(300,440,400,30);
        add(cityTextField);
        
        
        JLabel state = new JLabel("State:");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,480,200,30);
        add(state);
        
        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        stateTextField.setBounds(300,480,400,30);
        add(stateTextField);
        
        
        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,520,200,30);
        add(pincode);
        
        pinTextField = new JTextField();
        pinTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        pinTextField.setBounds(300,520,400,30);
        add(pinTextField);
        
        // Next button to proceed to the next signup page
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620,570,80,30);
        next.addActionListener(this);
        add(next);
        
        // Set background color and window size/location
        getContentPane().setBackground(Color.WHITE);
        setSize(800,680);
        setLocation(350,10);
        setVisible(true);
    }
    // Action performed when 'Next' button is clicked
    public void actionPerformed(ActionEvent ae){
        // Retrieving form field values
        String formno = "" + random;// if u put "" and concatenate with any no than that no will be converted into string // Converting long to string
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";     
        }else if(female.isSelected()){
            gender = "Female";     
        }
        String email = emailTextField.getText();
        String marital =null;
        if(married.isSelected()){
            marital = "Married";
        }else if(unmarried.isSelected()){
            marital = "Unmarried";
        }else if(other.isShowing()){
            marital = "Other";
        }
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pin = pinTextField.getText();
        
        
        try{
            // Validating name field
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"Name is Required");
            } else{
                // Creating database connection and inserting form data into signup table
                Conn c = new Conn();
                String query = "insert into signup values('"+formno+"' ,'"+name+"', '"+fname+"', '"+dob+"' , '"+gender+"', '"+email+"','"+marital+"' , '"+address+"', '"+city+"', '"+state+"' , '"+pin+"')";
                c.s.executeUpdate(query);
                
                // Hiding current frame and opening SignupTwo
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }         
        }catch(Exception e){
            System.out.println(e);
        }
    }
    // Main method to run the application
    public static void main(String args[]){
        new SignupOne();
    }
    
}
