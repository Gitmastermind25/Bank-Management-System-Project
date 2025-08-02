package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener{
    
    // Declaring form fields, buttons, radio buttons, and combo boxes
    JTextField panTextField,aadharTextField;
    JButton next;
    JRadioButton syes,sno,eyes ,eno ;
    JComboBox Religion, Category, Occupation,Income, Education;
    String formno;
    
    // Constructor to initialize the SignupTwo form
    SignupTwo(String formno){
        this.formno = formno;  // Storing the form number from SignupOne 
        setLayout(null);       // Using no layout manager
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        // Page header
        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,28 ));
        additionalDetails.setBounds(290,60,400,30);
        add(additionalDetails);
        
        // Religion label and dropdown
        JLabel religion = new JLabel("Religion:");
        religion.setFont(new Font("Raleway",Font.BOLD,20));
        religion.setBounds(100,120,100,30);
        add(religion);
        
        String valReligion[] ={"Hindu", "Muslim","Sikh","Christian","Other"};
        Religion = new JComboBox(valReligion);
        Religion.setBounds(300,123,400,30);
        Religion.setBackground(Color.WHITE);
        add(Religion);
        
        // Category label and dropdown
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway",Font.BOLD,20));
        category.setBounds(100,170,200,30);
        add(category);
        
        String valcategory[] ={"General","OBC","SC","ST","Other"};
        Category = new JComboBox(valcategory);
        Category.setBounds(300,173,400,30);
        Category.setBackground(Color.WHITE);
        add(Category);
        
        // Income label and dropdown
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Raleway",Font.BOLD,20));
        income.setBounds(100,220,200,30);
        add(income);
        
        String incomecategory[] ={"Null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
        Income = new JComboBox(incomecategory);
        Income.setBounds(300,223,400,30);
        Income.setBackground(Color.WHITE);
        add(Income);
        
        // Educational qualification label
        JLabel education = new JLabel("Educational");
        education.setFont(new Font("Raleway",Font.BOLD,18));
        education.setBounds(100,260,200,30);
        add(education);
       
        JLabel qualification = new JLabel("Qualifications:");
        qualification.setFont(new Font("Raleway",Font.BOLD,18));
        qualification.setBounds(99,285,200,28);
        add(qualification);
        
        String educationValues[] ={"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
        Education = new JComboBox(educationValues);
        Education.setBounds(300,275,400,30);
        Education.setBackground(Color.WHITE);
        add(Education);
        
        // Occupation label and dropdown
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway",Font.BOLD,20));
        occupation.setBounds(100,335,200,30);
        add(occupation);
        
        String occupationValues[] ={"Salaried","Self-Employed","Bussiness","Student","Retired","others"};
        Occupation = new JComboBox(occupationValues);
        Occupation.setBounds(300,335,400,30);
        Occupation.setBackground(Color.WHITE);
        add(Occupation);
        
        // PAN number label and text field
        JLabel pannumber = new JLabel("PAN NUMBER:");
        pannumber.setFont(new Font("Raleway",Font.BOLD,19));
        pannumber.setBounds(100,400,200,30);
        add(pannumber);
        
        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        panTextField.setBounds(300,400,400,30);
        add(panTextField);
        
        // Aadhar number label and text field
        JLabel aadharnumber= new JLabel("Aadhar Number:");
        aadharnumber.setFont(new Font("Raleway",Font.BOLD,19));
        aadharnumber.setBounds(100,440,200,30);
        add(aadharnumber);
        
        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway",Font.BOLD, 14));
        aadharTextField.setBounds(300,440,400,30);
        add(aadharTextField);
        
        // Senior citizen label and radio buttons
        JLabel seniorcitizen= new JLabel("Senior Citizen:");
        seniorcitizen.setFont(new Font("Raleway",Font.BOLD,20));
        seniorcitizen.setBounds(100,480,200,30);
        add(seniorcitizen);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300,480,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(450,480,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup senior = new ButtonGroup();
        senior.add(syes);
        senior.add(sno);
       
        JLabel existingaccount = new JLabel("Existing Account:");
        existingaccount.setFont(new Font("Raleway",Font.BOLD,20 ));
        existingaccount.setBounds(100,520,200,30);
        add(existingaccount);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300,520,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450,520,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup existinggroup = new ButtonGroup();
        existinggroup.add(eyes);
        existinggroup.add(eno);
       
        // Next button to proceed further
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620,570,80,30);
        next.addActionListener(this); // Adding action listener to the button
        add(next);
        
        // Setting background and frame properties
        getContentPane().setBackground(Color.WHITE);
        setSize(800,680);
        setLocation(350,10);
        setVisible(true);
    }
    // Action performed when 'Next' button is clicked
    public void actionPerformed(ActionEvent ae){
        String sreligion = (String) Religion.getSelectedItem();
        String scategory = (String) Category.getSelectedItem();
        String sincome = (String) Income.getSelectedItem();
        String seducation = (String) Education.getSelectedItem();
        String soccupation = (String) Occupation.getSelectedItem();
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen = "Yes";     
        }else if(sno.isSelected()){
            seniorcitizen = "No";     
        }
        String exisitingaccount =null;
        if(eyes.isSelected()){
            exisitingaccount ="Yes";
        }else if(eno.isSelected()){
            exisitingaccount ="No";
        }
        String span = panTextField.getText();
        String saadhar = aadharTextField.getText();
       
        
        try{
            // Inserting the collected data into the database (signuptwo table)
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"' ,'"+sreligion+"', '"+scategory+"', '"+sincome+"' , '"+seducation+"', '"+soccupation+"','"+span+"' , '"+saadhar+"','"+seniorcitizen+"','"+exisitingaccount+"')";
            c.s.executeUpdate(query);    
            
            // Signup3 page call can be added here
            setVisible(false);
            new SignupThree(formno).setVisible(true);
        }catch(Exception e){
            System.out.println(e); // Print exception if any occurs
        }
    }
    // Main method to run the SignupTwo frame independently for testing
    public static void main(String args[]){  
        new SignupTwo("");
     }
     
}

