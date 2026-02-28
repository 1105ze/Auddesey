/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.event.*;
/**
 *
 * @author User
 */
public class editQuiz extends JFrame implements ActionListener {
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    
    JPanel framePanel = new JPanel();
    
    JButton backButton = new JButton("Back");
    
    JPanel question1Panel;
    JPanel question2Panel;
    JPanel question3Panel;
    JPanel question4Panel;
    public ArrayList<JPanel> panelList = new ArrayList<>();
    
    JButton modifyButton1;
    JButton modifyButton2;
    JButton modifyButton3;
    JButton modifyButton4;
    
    ArrayList<JButton> modifyButton = new ArrayList<>();

    //create question TextField 
    JTextField ques1 = new JTextField();
    JTextField ques2 = new JTextField();
    JTextField ques3 = new JTextField();
    JTextField ques4= new JTextField();
    
    // create question ArrayList
    ArrayList<JTextField> ques = new ArrayList<>(); 
    
    // create answer TextField
    JTextField ans1a= new JTextField();
    JTextField ans1b= new JTextField();
    JTextField ans1c= new JTextField();
    JTextField ans1d= new JTextField();
    
    JTextField ans2a= new JTextField();
    JTextField ans2b= new JTextField();
    JTextField ans2c= new JTextField();
    JTextField ans2d= new JTextField();
    
    JTextField ans3a= new JTextField();
    JTextField ans3b= new JTextField();
    JTextField ans3c= new JTextField();
    JTextField ans3d= new JTextField();
    
    JTextField ans4a= new JTextField();
    JTextField ans4b= new JTextField();
    JTextField ans4c= new JTextField();
    JTextField ans4d= new JTextField();
    
    // create answer ArrayList
    ArrayList<ArrayList<JTextField>> ans = new ArrayList<>();
    ArrayList<JTextField> ans1 = new ArrayList<>();
    ArrayList<JTextField> ans2 = new ArrayList<>();
    ArrayList<JTextField> ans3 = new ArrayList<>();
    ArrayList<JTextField> ans4 = new ArrayList<>();
    
    // create modify question TextField
    JTextField setques1;
    JTextField setques2;
    JTextField setques3;
    JTextField setques4;
    
    // create modify question ArrayList
    ArrayList<JTextField> setques = new ArrayList<>();
    
    //create modify answer TextField
    JTextField setans1a= new JTextField();
    JTextField setans1b= new JTextField();
    JTextField setans1c= new JTextField();
    JTextField setans1d= new JTextField();
    
    JTextField setans2a= new JTextField();
    JTextField setans2b= new JTextField();
    JTextField setans2c= new JTextField();
    JTextField setans2d= new JTextField();
    
    JTextField setans3a= new JTextField();
    JTextField setans3b= new JTextField();
    JTextField setans3c= new JTextField();
    JTextField setans3d= new JTextField();
    
    JTextField setans4a= new JTextField();
    JTextField setans4b= new JTextField();
    JTextField setans4c= new JTextField();
    JTextField setans4d= new JTextField();
    
    // create modify answer ArrayList
    ArrayList<ArrayList<JTextField>> setans = new ArrayList<>();
    ArrayList<JTextField> setans1 = new ArrayList<>();
    ArrayList<JTextField> setans2 = new ArrayList<>();
    ArrayList<JTextField> setans3 = new ArrayList<>();
    ArrayList<JTextField> setans4 = new ArrayList<>();
    
    // create a String to store the text from modify answer TextField
    static String finalanswer1a;
    static String finalanswer1b;
    static String finalanswer1c;
    static String finalanswer1d;
    static String finalanswer2a;
    static String finalanswer2b;
    static String finalanswer2c;
    static String finalanswer2d;
    static String finalanswer3a;
    static String finalanswer3b;
    static String finalanswer3c;
    static String finalanswer3d;
    static String finalanswer4a;
    static String finalanswer4b;
    static String finalanswer4c;
    static String finalanswer4d;
    
    // create a String Array to store String answer
    ArrayList<String[]> finalanswer = new ArrayList<>();
    static String[] finalanswer1 = new String[4];
    static String[] finalanswer2 = new String[4];
    static String[] finalanswer3 = new String[4];
    static String[] finalanswer4 = new String[4];
    
    String beginanswer1a = "It considers all relevant risk aspects, including community vulnerability.";
    String beginanswer1b = "It makes the technical data that the system uses clearer.";
    String beginanswer1c = "It depends only on past climate records.";
    String beginanswer1d = "It lessens the requirement for global cooperation.";
    ArrayList<String> beginanswer1 = new ArrayList<>(); 
    
    String beginanswer2a = "Using private jet to travel.";
    String beginanswer2b = "Walking or biking instead of driving.";
    String beginanswer2c = "Providing personal helicopter service.";
    String beginanswer2d = "Decreasing carpooling activities.";
    ArrayList<String> beginanswer2 = new ArrayList<>();
    
    String beginanswer3a = "Target 13.1";
    String beginanswer3b = "Target 13.2";
    String beginanswer3c = "Target 13.3";
    String beginanswer3d = "Target 13.4";
    ArrayList<String> beginanswer3 = new ArrayList<>();
    
    String beginanswer4a = "Eradicating poverty in all its forms. ";
    String beginanswer4b = "Ensuring access to clean water and sanitation. ";
    String beginanswer4c = "Promoting gender equality and empowering women. ";
    String beginanswer4d = "Taking urgent action to combat climate change and its impacts";
    ArrayList<String> beginanswer4 = new ArrayList<>();    
    static ArrayList<ArrayList<String>> beginanswer = new ArrayList<>();
    
    String beginquestion1 = "1.Why is a systems approach needed for a climate change early warning system to be effective?";
    String beginquestion2 = "2.Which of the following below is the fastest ways to reduce environmental impact in terms of travel?";
    String beginquestion3 = "3.What is the specific target mentioned in SGD 13 that related to education, awareness, and human and institutional capacity on climate change? ";
    String beginquestion4 = "4.Which of the following statements accurately describes the focus of Sustainable Development Goal 13 (SDG 13)?";
    static ArrayList<String> beginquestion = new ArrayList<>();
    
    // create a String to store the text from modify question TextField
    static String finalquestion1;
    static String finalquestion2;
    static String finalquestion3;
    static String finalquestion4;
    
    // create a String Array to store String question
    static String[] finalquestion = new String[4];
        
    editQuiz(){
    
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
    
    JLabel label1 = new JLabel("1.");
    JLabel label2 = new JLabel("2.");
    JLabel label3 = new JLabel("3.");
    JLabel label4 = new JLabel("4.");
    
    label1.setFont(new Font("Italic",Font.PLAIN, 20));
    label2.setFont(new Font("Italic",Font.PLAIN, 20));
    label3.setFont(new Font("Italic",Font.PLAIN, 20));
    label4.setFont(new Font("Italic",Font.PLAIN, 20));
  
    modifyButton1 = new JButton("Modify");
    modifyButton2 = new JButton("Modify");
    modifyButton3 = new JButton("Modify");
    modifyButton4 = new JButton("Modify");
    
    modifyButton.add(modifyButton1);
    modifyButton.add(modifyButton2);
    modifyButton.add(modifyButton3);
    modifyButton.add(modifyButton4);
    
    for(int i=0; i<modifyButton.size(); i++){
    modifyButton.get(i).setPreferredSize(new Dimension(100,30));
    modifyButton.get(i).setFocusable(false);
    modifyButton.get(i).addActionListener(this);  
    modifyButton.get(i).setFont(new Font("Italic",Font.PLAIN, 13));
    modifyButton.get(i).setBackground(Color.white);
    }
    
    backButton.setPreferredSize(new Dimension(100,30));
    backButton.setFocusable(false);
    backButton.addActionListener(this);
    backButton.setFont(new Font("Italic",Font.PLAIN, 13));
    backButton.setBackground(Color.white);
    
    question1Panel = new JPanel();  
    question2Panel = new JPanel();
    question3Panel = new JPanel();  
    question4Panel = new JPanel();

    panelList.add(question1Panel);
    panelList.add(question2Panel);
    panelList.add(question3Panel);
    panelList.add(question4Panel);
    
    for(int i=0; i<panelList.size(); i++){
        panelList.get(i).setPreferredSize(new Dimension(800,230));
        panelList.get(i).setLayout(new FlowLayout(FlowLayout.CENTER,20,10));
    }
    
    ques.add(ques1);
    ques.add(ques2);
    ques.add(ques3);
    ques.add(ques4);
    
    ans1.add(ans1a);
    ans1.add(ans1b);
    ans1.add(ans1c);
    ans1.add(ans1d);
    ans2.add(ans2a);
    ans2.add(ans2b);
    ans2.add(ans2c);
    ans2.add(ans2d);
    ans3.add(ans3a);
    ans3.add(ans3b);
    ans3.add(ans3c);
    ans3.add(ans3d);
    ans4.add(ans4a);
    ans4.add(ans4b);
    ans4.add(ans4c);
    ans4.add(ans4d);
    
    ans.add(ans1);
    ans.add(ans2);
    ans.add(ans3);
    ans.add(ans4);

    finalanswer1[0] = finalanswer1a;
    finalanswer1[1] = finalanswer1b;
    finalanswer1[2] = finalanswer1c;
    finalanswer1[3] = finalanswer1d;
    finalanswer2[0] = finalanswer2a;
    finalanswer2[1] = finalanswer2b;
    finalanswer2[2] = finalanswer2c;
    finalanswer2[3] = finalanswer2d;
    finalanswer3[0] = finalanswer3a;
    finalanswer3[1] = finalanswer3b;
    finalanswer3[2] = finalanswer3c;
    finalanswer3[3] = finalanswer3d;
    finalanswer4[0] = finalanswer4a;
    finalanswer4[1] = finalanswer4b;
    finalanswer4[2] = finalanswer4c;
    finalanswer4[3] = finalanswer4d;
    
    finalanswer.add(finalanswer1);
    finalanswer.add(finalanswer2);
    finalanswer.add(finalanswer3);
    finalanswer.add(finalanswer4);
 
    finalquestion[0]=finalquestion1;
    finalquestion[1]=finalquestion2;
    finalquestion[2]=finalquestion3;
    finalquestion[3]=finalquestion4;
    
    beginanswer1.add(beginanswer1a);
    beginanswer1.add(beginanswer1b);
    beginanswer1.add(beginanswer1c);
    beginanswer1.add(beginanswer1d);

    beginanswer2.add(beginanswer2a);
    beginanswer2.add(beginanswer2b);
    beginanswer2.add(beginanswer2c);
    beginanswer2.add(beginanswer2d);

    beginanswer3.add(beginanswer3a);
    beginanswer3.add(beginanswer3b);
    beginanswer3.add(beginanswer3c);
    beginanswer3.add(beginanswer3d);

    beginanswer4.add(beginanswer4a);
    beginanswer4.add(beginanswer4b);
    beginanswer4.add(beginanswer4c);
    beginanswer4.add(beginanswer4d); 
    
    beginanswer.add(beginanswer1);
    beginanswer.add(beginanswer2);
    beginanswer.add(beginanswer3);
    beginanswer.add(beginanswer4);
    
    beginquestion.add(beginquestion1);
    beginquestion.add(beginquestion2);
    beginquestion.add(beginquestion3);
    beginquestion.add(beginquestion4);
    
    // set text
    for(int i=0; i<4; i++){
      if(finalquestion[i] == null){
        ques.get(i).setText(beginquestion.get(i));
    } else {
        ques.get(i).setText(finalquestion[i]);
    }
    }

    for(int i=0; i<ques.size(); i++){
        ques.get(i).setPreferredSize(new Dimension(720,50));
        ques.get(i).setEditable(false);
    }
    
    for(int i=0; i<ans.size(); i++){
        ans.get(i).get(0).setPreferredSize(new Dimension(350,50));
        ans.get(i).get(1).setPreferredSize(new Dimension(350,50));
        ans.get(i).get(2).setPreferredSize(new Dimension(350,50));
        ans.get(i).get(3).setPreferredSize(new Dimension(350,50));
      
        ans.get(i).get(0).setEditable(false);
        ans.get(i).get(1).setEditable(false);
        ans.get(i).get(2).setEditable(false);
        ans.get(i).get(3).setEditable(false);
    }

    for(int i=0; i<beginanswer1.size(); i++){
        if(finalanswer1[i]==null){
          ans1.get(i).setText(beginanswer1.get(i));
        } else{
            ans1.get(i).setText(finalanswer1[i]);
        }
    }
    
    for(int i=0; i<beginanswer2.size(); i++){
        if(finalanswer2[i]==null){
          ans2.get(i).setText(beginanswer2.get(i));
        } else{
          ans2.get(i).setText(finalanswer2[i]);
        }
    }
    
    
    for(int i=0; i<beginanswer3.size(); i++){
        if(finalanswer3[i]==null){
          ans3.get(i).setText(beginanswer3.get(i));
        } else{
          ans3.get(i).setText(finalanswer3[i]);
        } 
    }
    
    for(int i=0; i<beginanswer4.size(); i++){
        if(finalanswer4[i]==null){
          ans4.get(i).setText(beginanswer4.get(i));
        } else{
          ans4.get(i).setText(finalanswer4[i]);
        }  
    }
    
    question1Panel.add(label1);
    question2Panel.add(label2);
    question3Panel.add(label3);
    question4Panel.add(label4);

    for(int i=0; i<ques.size(); i++){
        panelList.get(i).add(ques.get(i)); 
    }
    for(int i=0; i<ans.size(); i++){
        panelList.get(i).add(ans.get(i).get(0));
        panelList.get(i).add(ans.get(i).get(1));
        panelList.get(i).add(ans.get(i).get(2));
        panelList.get(i).add(ans.get(i).get(3));     
    }
    
    for(int i=0; i<ques.size(); i++){
        panelList.get(i).add(modifyButton.get(i)); 
    }
    framePanel.setPreferredSize(new Dimension(760,1100));
    framePanel.setLayout(new FlowLayout());
    
    for(JPanel panel : panelList){
        framePanel.add(panel);
    }
    framePanel.add(backButton);
    
    JScrollPane scrollPane = new JScrollPane(framePanel);
    scrollPane.setPreferredSize(new Dimension(780,600));
    
    this.setTitle("Quiz");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(new FlowLayout());
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.setJMenuBar(menuBar);
    this.add(scrollPane);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    for(int i=0; i<modifyButton.size(); i++){
        if(e.getSource()== modifyButton.get(i)){
            editQuizPage(i);
            this.dispose();
        }
    }
        if(e.getSource()==home || e.getSource()==backButton){
            this.dispose();
            new HomePage();
        }
        
        if(e.getSource()==logout){
            this.dispose();
            new WelcomePage();
        }
    }
    
    void editQuizPage(int x){
    JFrame frame = new JFrame();
    JPanel ansPanel = new JPanel(); 
    ansPanel.setLayout(new FlowLayout(FlowLayout.CENTER,20,20));
    ansPanel.setPreferredSize(new Dimension(600,400));
    
    JButton setButton = new JButton("Set");
    setButton.setFocusable(false);
    setButton.setPreferredSize(new Dimension(100,50));
    
    JButton cancelButton = new JButton("Cancel");
    cancelButton.setFocusable(false);
    cancelButton.setPreferredSize(new Dimension(100,50));
    cancelButton.addActionListener(new ActionListener (){
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()==cancelButton){
                frame.dispose();
                new editQuiz();
            }
        }     
    });
    
    setques1 = new JTextField();
    setques2 = new JTextField();
    setques3 = new JTextField();
    setques4 = new JTextField();
    
    setques.add(setques1);
    setques.add(setques2);
    setques.add(setques3);
    setques.add(setques4);
    
    for(int i=0; i<setques.size(); i++){
    setques.get(i).setPreferredSize(new Dimension(600,50));
    setques.get(i).setText(ques.get(i).getText());   
    }

    JButton buttonA = new JButton("A");
    buttonA.setPreferredSize(new Dimension(50,50));
    JButton buttonB = new JButton("B");
    buttonB.setPreferredSize(new Dimension(50,50));
    JButton buttonC = new JButton("C");
    buttonC.setPreferredSize(new Dimension(50,50));
    JButton buttonD = new JButton("D");
    buttonD.setPreferredSize(new Dimension(50,50));
    
    setans1.add(setans1a);
    setans1.add(setans1b);
    setans1.add(setans1c);
    setans1.add(setans1d);
    setans2.add(setans2a);
    setans2.add(setans2b);
    setans2.add(setans2c);
    setans2.add(setans2d);
    setans3.add(setans3a);
    setans3.add(setans3b);
    setans3.add(setans3c);
    setans3.add(setans3d);
    setans4.add(setans4a);
    setans4.add(setans4b);
    setans4.add(setans4c);
    setans4.add(setans4d);
    
    setans.add(ans1);
    setans.add(ans2);
    setans.add(ans3);
    setans.add(ans4);

    for(int i=0; i<setans.size(); i++){
        setans.get(i).get(0).setPreferredSize(new Dimension(500,50));
        setans.get(i).get(1).setPreferredSize(new Dimension(500,50));
        setans.get(i).get(2).setPreferredSize(new Dimension(500,50));
        setans.get(i).get(3).setPreferredSize(new Dimension(500,50));
        
        setans.get(i).get(0).setText(ans.get(i).get(0).getText());
        setans.get(i).get(1).setText(ans.get(i).get(1).getText());
        setans.get(i).get(2).setText(ans.get(i).get(2).getText());
        setans.get(i).get(3).setText(ans.get(i).get(3).getText());
        
        setans.get(i).get(0).setEditable(true);
        setans.get(i).get(1).setEditable(true);
        setans.get(i).get(2).setEditable(true);
        setans.get(i).get(3).setEditable(true);
    }

    ansPanel.add(buttonA);
    ansPanel.add(setans.get(x).get(0));
    ansPanel.add(buttonB);
    ansPanel.add(setans.get(x).get(1));
    ansPanel.add(buttonC);
    ansPanel.add(setans.get(x).get(2));
    ansPanel.add(buttonD);
    ansPanel.add(setans.get(x).get(3));
    ansPanel.add(cancelButton);
    ansPanel.add(setButton);
    
    frame.setTitle("Quiz");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(700,500);
    frame.setResizable(false);
    frame.setLayout(new FlowLayout());
    frame.setVisible(true);
    frame.setLocationRelativeTo(null);
    frame.add(setques.get(x));
    frame.add(ansPanel);
    
    setButton.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e) {
            
        ans.get(x).get(0).setText(setans.get(x).get(0).getText());
        ans.get(x).get(1).setText(setans.get(x).get(1).getText());
        ans.get(x).get(2).setText(setans.get(x).get(2).getText());
        ans.get(x).get(3).setText(setans.get(x).get(3).getText());
                
        finalquestion[x] = setques.get(x).getText();
        finalquestion1 = finalquestion[0];
        finalquestion2 = finalquestion[1];
        finalquestion3 = finalquestion[2];
        finalquestion4 = finalquestion[3];
         
        if(x==0){
            for(int i=0; i<finalanswer.size(); i++){
            finalanswer1[i]= setans.get(x).get(i).getText();           
            }
        finalanswer1a = finalanswer1[0];
        finalanswer1b = finalanswer1[1];
        finalanswer1c = finalanswer1[2];
        finalanswer1d = finalanswer1[3];  
        }
           
        if(x==1){
            for(int i=0; i<finalanswer.size(); i++){
            finalanswer2[i]= setans.get(x).get(i).getText();  
            }
        finalanswer2a = finalanswer2[0];
        finalanswer2b = finalanswer2[1];
        finalanswer2c = finalanswer2[2];
        finalanswer2d = finalanswer2[3];
        }

        if(x==2){
            for(int i=0; i<finalanswer.size(); i++){
            finalanswer3[i]= setans.get(x).get(i).getText();           
            }
        finalanswer3a = finalanswer3[0];
        finalanswer3b = finalanswer3[1];
        finalanswer3c = finalanswer3[2];
        finalanswer3d = finalanswer3[3];
        }            

        if(x==3){
            for(int i=0; i<finalanswer.size(); i++){
            finalanswer4[i]= setans.get(x).get(i).getText();           
            }
        finalanswer4a = finalanswer4[0];
        finalanswer4b = finalanswer4[1];
        finalanswer4c = finalanswer4[2];
        finalanswer4d = finalanswer4[3];
        }  
        
        frame.dispose();
        new editQuiz();
        }     
    });
    }
}
