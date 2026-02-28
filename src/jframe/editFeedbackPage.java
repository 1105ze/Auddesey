/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;


/**
 *
 * @author User
 */
public class editFeedbackPage extends JFrame implements ActionListener{
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    JLabel titleLabel =  new JLabel("Edit Feedback");
    
    JTextField feedback1question;
    JTextField feedback2question;
    JTextField feedback3question;
    JTextField feedback4question;
    JTextField feedback5question;
    JTextField feedback6question;
    ArrayList<JTextField> feedbackquestion = new ArrayList<>();
    
    static String[] beginfeedbackquestion = {"1.How would you rate the simplicity and ease of use of the climate application?",
                                             "2.How would you rate the overall user experience of the climate application?",
                                             "<html>3.What specific features or improvements would you like to see implemented<br>in future updates?</html>",
                                             "<html>4.How satisfied are you with the accuracy of the climate data provided by<br>the application?</html>",
                                             "5.Is there any specific information you find lacking or would like to see included?",
                                             "<html>6.How often do you currently use the climate application,and what aspects<br>of it do you find most helpful in your daily routine?</html>"                               
                                            };
    static String[] finalfeedbackquestion = new String[6];
    
    static String finalfeedbackquestion1;
    static String finalfeedbackquestion2;
    static String finalfeedbackquestion3;
    static String finalfeedbackquestion4;
    static String finalfeedbackquestion5;
    static String finalfeedbackquestion6;
    
    JPanel feedback1Panel = new JPanel();
    JPanel feedback2Panel = new JPanel();
    JPanel feedback3Panel = new JPanel();
    JPanel feedback4Panel = new JPanel();
    JPanel feedback5Panel = new JPanel();
    JPanel feedback6Panel = new JPanel();
    ArrayList<JPanel> feedbackPanel = new ArrayList<>();
    
    JPanel finalPanel = new JPanel();
    
    String[] option = {"CheckBox","TextField"};
    JComboBox comboBox1 = new JComboBox(option);
    JComboBox comboBox2 = new JComboBox(option);
    JComboBox comboBox3 = new JComboBox(option);
    JComboBox comboBox4 = new JComboBox(option);
    JComboBox comboBox5 = new JComboBox(option);
    JComboBox comboBox6 = new JComboBox(option);
    ArrayList<JComboBox> comboBox = new ArrayList<>();
    
    JButton backButton;
    JButton addButton;
    
    static String[] type = new String[6];
    
    editFeedbackPage(){
        
    home = new JMenuItem("Home");
    home.addActionListener(this);
    home.setFont(new Font("MV Boli",Font.PLAIN, 16));

    logout = new JMenuItem("Log Out");
    logout.addActionListener(this);
    logout.setFont(new Font("MV Boli",Font.PLAIN, 17));
    
    homeMenu= new JMenu("Home");
    homeMenu.add(home);
    homeMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
    
    logoutMenu = new JMenu("Log Out");
    logoutMenu.add(logout);
    logoutMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));

    menuBar.setLayout(new FlowLayout());
    menuBar.add(homeMenu);
    menuBar.add(logoutMenu);
        
    titleLabel.setFont(new Font("MV Boli",Font.PLAIN,30));
    titleLabel.setPreferredSize(new Dimension(225,50));
    
    addButton = new JButton("Add");
    addButton.setPreferredSize(new Dimension(80,30));
    addButton.setFocusable(false);
    addButton.setBackground(Color.white);
    addButton.addActionListener(this);
    
    backButton = new JButton("Back");
    backButton.setPreferredSize(new Dimension(80,30));
    backButton.setFocusable(false);
    backButton.setBackground(Color.white);
    backButton.addActionListener(this);
    
    feedback1question = new JTextField();
    feedback2question = new JTextField();
    feedback3question = new JTextField();
    feedback4question = new JTextField();
    feedback5question = new JTextField();
    feedback6question = new JTextField();

    feedbackquestion.add(feedback1question);
    feedbackquestion.add(feedback2question);
    feedbackquestion.add(feedback3question);
    feedbackquestion.add(feedback4question);
    feedbackquestion.add(feedback5question);
    feedbackquestion.add(feedback6question);
    
    for(int i=0; i<feedbackquestion.size(); i++){
        if(finalfeedbackquestion[i] == null){
            feedbackquestion.get(i).setText(beginfeedbackquestion[i]);
        }else{
            feedbackquestion.get(i).setText(finalfeedbackquestion[i]);
        }
//        feedbackquestion.get(i)
    }
    
    finalfeedbackquestion[0]=finalfeedbackquestion1;
    finalfeedbackquestion[1]=finalfeedbackquestion2;
    finalfeedbackquestion[2]=finalfeedbackquestion3;
    finalfeedbackquestion[3]=finalfeedbackquestion4;
    finalfeedbackquestion[4]=finalfeedbackquestion5;
    finalfeedbackquestion[5]=finalfeedbackquestion6;
    
    feedbackPanel.add(feedback1Panel);
    feedbackPanel.add(feedback2Panel);
    feedbackPanel.add(feedback3Panel);
    feedbackPanel.add(feedback4Panel);
    feedbackPanel.add(feedback5Panel);
    feedbackPanel.add(feedback6Panel);
    
    comboBox.add(comboBox1);
    comboBox.add(comboBox2);
    comboBox.add(comboBox3);
    comboBox.add(comboBox4);
    comboBox.add(comboBox5);
    comboBox.add(comboBox6);
    
    
    for(int i=0; i<feedbackquestion.size(); i++){
        feedbackquestion.get(i).setPreferredSize(new Dimension(550,60));
        feedbackPanel.get(i).setLayout(new FlowLayout());
        feedbackPanel.get(i).add(feedbackquestion.get(i));
        feedbackPanel.get(i).add(comboBox.get(i)); 
        comboBox.get(i).addActionListener(this);
        if(type[i]==null){
            comboBox.get(0).setSelectedItem(option[0]);
            comboBox.get(1).setSelectedItem(option[0]);
            comboBox.get(2).setSelectedItem(option[1]);
            comboBox.get(3).setSelectedItem(option[0]);
            comboBox.get(4).setSelectedItem(option[1]);
            comboBox.get(5).setSelectedItem(option[0]);
        }else if(type[i].equals("CheckBox")){
            comboBox.get(i).setSelectedItem(option[0]);
        }else if(type[i].equals("TextField")){
            comboBox.get(i).setSelectedItem(option[1]);
        }   
    }
    
    finalPanel = new JPanel();
    finalPanel.setPreferredSize(new Dimension(680,500));
    finalPanel.setLayout(new FlowLayout());
    for(int i=0; i<feedbackPanel.size(); i++){
        finalPanel.add(feedbackPanel.get(i));
    }
    
    JScrollPane scrollPane = new JScrollPane(finalPanel);
    scrollPane.setPreferredSize(new Dimension(700,400));
    this.setTitle("Edit Feedback");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(new FlowLayout(FlowLayout.CENTER,10,0));   
    this.setLocationRelativeTo(null);
    this.setVisible(true);
    this.setJMenuBar(menuBar);
    this.add(titleLabel);
    this.add(scrollPane);
    this.add(backButton);
    this.add(addButton);  
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==backButton || e.getSource()==home){
           new HomePage();
           this.dispose();
        }
        if(e.getSource()==addButton){
            for(int i=0; i<feedbackquestion.size(); i++){
                finalfeedbackquestion[i] = feedbackquestion.get(i).getText();
                type[i] = (String)comboBox.get(i).getSelectedItem();
            }
            finalfeedbackquestion1 = finalfeedbackquestion[0];
            finalfeedbackquestion2 = finalfeedbackquestion[1];
            finalfeedbackquestion3 = finalfeedbackquestion[2];
            finalfeedbackquestion4 = finalfeedbackquestion[3];
            finalfeedbackquestion5 = finalfeedbackquestion[4];
            finalfeedbackquestion6 = finalfeedbackquestion[5];
            
            this.dispose();
            new HomePage();
        }
        if(e.getSource()==logout){
            new WelcomePage();
            this.dispose();
        }
    
    }
}




