/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author User
 */
public class QuizPage extends JFrame implements ActionListener{

    JLabel question1;
    JLabel question2;
    JLabel question3;
    JLabel question4;
    ArrayList<JLabel> question = new ArrayList<>();
    
    //Variables for quiz
    JRadioButton answer1a;
    JRadioButton answer1b;
    JRadioButton answer1c;
    JRadioButton answer1d;
    ArrayList<JRadioButton> answer1 = new ArrayList<>();
    
    JRadioButton answer2a;
    JRadioButton answer2b;
    JRadioButton answer2c;
    JRadioButton answer2d;
    ArrayList<JRadioButton> answer2 = new ArrayList<>();
    
    JRadioButton answer3a;
    JRadioButton answer3b;
    JRadioButton answer3c;
    JRadioButton answer3d;
    ArrayList<JRadioButton> answer3 = new ArrayList<>();
    
    JRadioButton answer4a;
    JRadioButton answer4b;
    JRadioButton answer4c;
    JRadioButton answer4d;
    ArrayList<JRadioButton> answer4 = new ArrayList<>();

    ArrayList<ArrayList<JRadioButton>> answer = new ArrayList<>();
    
    String[] beginanswer1 = new String[4];
    String[] beginanswer2 = new String[4];
    String[] beginanswer3 = new String[4];
    String[] beginanswer4 = new String[4];
    
    JPanel question1Panel;
    JPanel question2Panel;
    JPanel question3Panel;
    JPanel question4Panel;
    ArrayList<JPanel> questionPanel = new ArrayList<>();
    
    ButtonGroup answer1group;
    ButtonGroup answer2group;
    ButtonGroup answer3group;
    ButtonGroup answer4group;
    
    JScrollPane scrollPane;
             
    JButton backButton;
    JButton submitButton; 
    int point=0;

    QuizPage(){   
    // Create an ImageIcon with the specified image file
    
    // Create a JLabel for the welcome message and set its properties
    JLabel quizpage= new JLabel();
    quizpage.setBackground(Color.WHITE);
    quizpage.setLayout(new FlowLayout());
    quizpage.setIconTextGap(-105);
    quizpage.setHorizontalTextPosition(JLabel.CENTER);
    quizpage.setVerticalTextPosition(JLabel.TOP);
    quizpage.setBounds(0, 0, 900,600 );
    
    // Setting up the labels and radio buttons for each question
    JLabel label = new JLabel("Welcome To The Quiz Section");
    label.setFont(new Font("MV Boli",Font.PLAIN,30) );
    label.setForeground(new Color(0x00, 0x6b, 0x23));
    label.setBounds(0,0,420,40);
    
    question1= new JLabel("<html> 1.Why is a systems approach needed for a climate change early warning system to be effective? ");
    question2= new JLabel("<html> 2.Which of the following below is the fastest ways to reduce environmental impact in terms of travel? ");
    question3= new JLabel("<html> 3.What is the specific target mentioned in SGD 13 that related to education, awareness, and human and institutional capacity on climate change? ");
    question4= new JLabel("<html> 4.Which of the following statements accurately describes the focus of Sustainable Development Goal 13 (SDG 13)? ");
      
    question.add(question1);
    question.add(question2);
    question.add(question3);
    question.add(question4);
    
    String[] quiz = new String[4];
    quiz[0] = "<html> 1.Why is a systems approach needed for a climate change early warning system to be effective? ";
    quiz[1] = "<html> 2.Which of the following below is the fastest ways to reduce environmental impact in terms of travel? ";
    quiz[2] = "<html> 3.What is the specific target mentioned in SGD 13 that related to education, awareness, and human and institutional capacity on climate change? ";
    quiz[3] = "<html> 4.Which of the following statements accurately describes the focus of Sustainable Development Goal 13 (SDG 13)? ";

    for(int i=0; i<editQuiz.finalquestion.length; i++){
        if(editQuiz.finalquestion[i] == null){
            question.get(i).setText(quiz[i]);
        } else {
           question.get(i).setText(editQuiz.finalquestion[i]);
        }
    }
      
    for(int i=0; i< question.size(); i++){
        question.get(i).setFont(new Font("Italic",Font.PLAIN,15) );
        question.get(i).setPreferredSize(new Dimension(550,35)); 
        question.get(i).setForeground(Color.white);
    }
      
    beginanswer1[0]= "It considers all relevant risk aspects, including community vulnerability.";
    beginanswer1[1]= "It makes the technical data that the systems uses clearer.";
    beginanswer1[2]= "It depends only on past climate records.";
    beginanswer1[3]= "It lessens the requirement for global cooperation.";
    
    answer1a = new JRadioButton();
    answer1b = new JRadioButton();
    answer1c = new JRadioButton();
    answer1d = new JRadioButton();
    
    answer1.add(answer1a);
    answer1.add(answer1b);
    answer1.add(answer1c);
    answer1.add(answer1d);
    
    for(int i=0; i<answer1.size(); i++){
        if(editQuiz.finalanswer1[i] == null){
        answer1.get(i).setText(beginanswer1[i]);
            
    } else {
        answer1.get(i).setText(editQuiz.finalanswer1[i]);
    }  
    }

    answer1a.setActionCommand("0");
    answer1b.setActionCommand("1");
    answer1c.setActionCommand("2");
    answer1d.setActionCommand("3");
    
    answer1group = new ButtonGroup();
      
    for(int i=0; i<answer1.size(); i++){
        answer1.get(i).setFont(new Font("Italic",Font.PLAIN,13) );
        answer1.get(i).setPreferredSize(new Dimension(550,35));
        answer1.get(i).setFocusable(false);
        answer1.get(i).addActionListener(this);
        answer1.get(i).setContentAreaFilled(false);
        answer1.get(i).setForeground(Color.white);
        answer1group.add(answer1.get(i));
    }
 
     // Creating panels for each question
    answer2a = new JRadioButton();
    answer2b = new JRadioButton();
    answer2c = new JRadioButton();
    answer2d = new JRadioButton();
    
    beginanswer2[0]= "Using private jet to travel. ";
    beginanswer2[1]= "Walking or biking instead of driving.";
    beginanswer2[2]= "Providing personal helicopter service. ";
    beginanswer2[3]= "Decreasing carpooling activities. ";
    
    answer2.add(answer2a);
    answer2.add(answer2b);
    answer2.add(answer2c);
    answer2.add(answer2d);  
    
    for(int i=0; i<answer2.size(); i++){
        if(editQuiz.finalanswer2[i] == null){
        answer2.get(i).setText(beginanswer2[i]);                
    } else {
        answer2.get(i).setText(editQuiz.finalanswer2[i]);
   System.out.println("123");
    }  
    }

    answer2a.setActionCommand("0");
    answer2b.setActionCommand("1");
    answer2c.setActionCommand("2");
    answer2d.setActionCommand("3");
   
    answer2group = new ButtonGroup();
     
    for(int i=0; i<answer2.size(); i++){
        answer2.get(i).setFont(new Font("Italic",Font.PLAIN,13) );
        answer2.get(i).setPreferredSize(new Dimension(550,35));
        answer2.get(i).setFocusable(false);
        answer2.get(i).addActionListener(this);
        answer2.get(i).setForeground(Color.white);
        answer2.get(i).setContentAreaFilled(false);
        answer2group.add(answer2.get(i));
    }
    
    answer3a = new JRadioButton("Target 13.1 ");
    answer3b = new JRadioButton("Target 13.2 ");
    answer3c = new JRadioButton("Target 13.3 ");
    answer3d = new JRadioButton("Target 13.4 ");
    
    beginanswer3[0]= "Target 13.1 ";
    beginanswer3[1]= "Target 13.2 ";
    beginanswer3[2]= "Target 13.3 ";
    beginanswer3[3]= "Target 13.4 ";
    
    answer3.add(answer3a);
    answer3.add(answer3b);
    answer3.add(answer3c);
    answer3.add(answer3d);
    
    answer3a.setActionCommand("0");
    answer3b.setActionCommand("1");
    answer3c.setActionCommand("2");
    answer3d.setActionCommand("3");
       
    for(int i=0; i<answer3.size(); i++){
        if(editQuiz.finalanswer3[i] == null){
        answer3.get(i).setText(beginanswer3[i]);                
    } else {
        answer3.get(i).setText(editQuiz.finalanswer3[i]);
    }  
    }
        
    answer3group = new ButtonGroup();
      
    for(int i=0; i<answer3.size(); i++){
        answer3.get(i).setFont(new Font("Italic",Font.PLAIN,13) );
        answer3.get(i).setPreferredSize(new Dimension(550,35));
        answer3.get(i).setFocusable(false);
        answer3.get(i).addActionListener(this);
        answer3.get(i).setForeground(Color.white);
        answer3.get(i).setContentAreaFilled(false);
        answer3group.add(answer3.get(i));          
    }
      
    answer4a = new JRadioButton();
    answer4b = new JRadioButton();
    answer4c = new JRadioButton();
    answer4d = new JRadioButton();
    
    beginanswer4[0]= "Eradicating poverty in all its forms. ";
    beginanswer4[1]= "Ensuring access to clean water and sanitation. ";
    beginanswer4[2]= "Promoting gender equality and empowering women. ";
    beginanswer4[3]= "Taking urgent action to combat climate change and its impacts";
    
    answer4.add(answer4a);
    answer4.add(answer4b);
    answer4.add(answer4c);
    answer4.add(answer4d);
    
    for(int i=0; i<answer4.size(); i++){
        if(editQuiz.finalanswer4[i] == null){
        answer4.get(i).setText(beginanswer4[i]);                
    } else {
        answer4.get(i).setText(editQuiz.finalanswer4[i]);
    }  
    }
        
    answer4a.setActionCommand("0");
    answer4b.setActionCommand("1");
    answer4c.setActionCommand("2");
    answer4d.setActionCommand("3");
      
    answer4group = new ButtonGroup();
      
    for(int i=0; i<answer4.size(); i++){
        answer4.get(i).setFont(new Font("Italic",Font.PLAIN,13) );
        answer4.get(i).setPreferredSize(new Dimension(550,35));
        answer4.get(i).setFocusable(false);
        answer4.get(i).addActionListener(this);
        answer4.get(i).setForeground(Color.white);
        answer4.get(i).setContentAreaFilled(false);
        answer4group.add(answer4.get(i));        
    }
      
    answer.add(answer1);
    answer.add(answer2);
    answer.add(answer3);
    answer.add(answer4);
    
    question1Panel = new JPanel(new GridLayout(5, 1));
    question2Panel = new JPanel(new GridLayout(5, 1));
    question3Panel = new JPanel(new GridLayout(5, 1));
    question4Panel = new JPanel(new GridLayout(5, 1));

    questionPanel.add(question1Panel);
    questionPanel.add(question2Panel);
    questionPanel.add(question3Panel);
    questionPanel.add(question4Panel);

    for(int i=0; i<questionPanel.size(); i++){
        questionPanel.get(i).setPreferredSize(new Dimension(750,200));
        questionPanel.get(i).setBackground(new Color(0x00, 0x6b, 0x23));
        questionPanel.get(i).setLayout(new FlowLayout());
        questionPanel.get(i).add(question.get(i));
        questionPanel.get(i).add(answer.get(i).get(0));
        questionPanel.get(i).add(answer.get(i).get(1));
        questionPanel.get(i).add(answer.get(i).get(2));
        questionPanel.get(i).add(answer.get(i).get(3));
    }

    backButton= new JButton("Back");
    backButton.setBackground(Color.WHITE);
    backButton.setFocusable(false);
    backButton.addActionListener(this);
      
    submitButton = new JButton("Submit");
    submitButton.setBackground(Color.WHITE);
    submitButton.setFocusable(false);
    submitButton.addActionListener(this);
      
    scrollPane = new JScrollPane();
    scrollPane.setPreferredSize(new Dimension(750,450));
    JPanel quizPanel = new JPanel();
    quizPanel.setLayout(new FlowLayout());
    quizPanel.setBackground(new Color(0x00, 0x6b, 0x23));
        
    quizPanel.add(question1Panel);
    quizPanel.add(question2Panel);
    quizPanel.add(question3Panel);
    quizPanel.add(question4Panel);
      
    quizPanel.setPreferredSize(new Dimension(580, 830));
    scrollPane.setViewportView(quizPanel);

    // Setting up the main frame
    this.setTitle("Quiz");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setLayout(new FlowLayout());
    this.setResizable(false);
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.add(quizpage);
    this.add(label);
    this.add(scrollPane); 
    this.add(backButton);
    this.add(submitButton);
    }
      
    @Override
    public void actionPerformed(ActionEvent e) {
         // Handling button clicks
        if(e.getSource()==submitButton){
            // Checking the selected answers and updating the points
            if (answer1a.isSelected()) {
            point += 1;
        } 
         if(answer2b.isSelected()){
             point +=1;
         }
         if(answer3c.isSelected()){
             point +=1;
         }
         if(answer4d.isSelected()){
             point +=1;
         }
         // Displaying the quiz results and resetting the quiz
          displayResults();
            this.dispose();
        }
        if(e.getSource()== backButton){
            // Going back to the home page
            new guestHomePage();
            this.dispose();
        }        
    }
    
    void displayResults() {
        // Displaying the quiz results in a JOptionPane
        String resultMessage = "You scored " + point + " out of 4!";
        // Resetting the quiz by creating a new instance of QuizPage
        JOptionPane.showMessageDialog(this, resultMessage, "Quiz Results", JOptionPane.INFORMATION_MESSAGE);
    
        ButtonModel selectedModel1 = answer1group.getSelection();
        ButtonModel selectedModel2 = answer2group.getSelection();
        ButtonModel selectedModel3 = answer3group.getSelection();
        ButtonModel selectedModel4 = answer4group.getSelection();
        JRadioButton selectedButton1 = new JRadioButton();
        JRadioButton selectedButton2 = new JRadioButton();
        JRadioButton selectedButton3 = new JRadioButton();
        JRadioButton selectedButton4 = new JRadioButton();
        
        if (selectedModel1 != null) {
            selectedButton1 = answer1.get(Integer.parseInt(selectedModel1.getActionCommand()));
        }
        if (selectedModel2 != null) {
            selectedButton2 = answer2.get(Integer.parseInt(selectedModel2.getActionCommand()));
        }
        if (selectedModel3 != null) {
            selectedButton3 = answer3.get(Integer.parseInt(selectedModel3.getActionCommand()));
        }
        if (selectedModel4 != null) {
            selectedButton4 = answer4.get(Integer.parseInt(selectedModel4.getActionCommand()));
        }
        answerQuizPage(selectedButton1,selectedButton2,selectedButton3,selectedButton4, answer1a, answer2b, answer3c, answer4d);
    }
       
    public void answerQuizPage(JRadioButton button1,JRadioButton button2,JRadioButton button3,JRadioButton button4, JRadioButton correctanswer1,JRadioButton correctanswer2,JRadioButton correctanswer3,JRadioButton correctanswer4){
    JFrame frame = new JFrame();

    JLabel label = new JLabel("Quiz Answers");
    label.setFont(new Font("MV Boli",Font.PLAIN,30) );
    label.setBounds(0,0,420,40);
    label.setForeground(new Color(0x00, 0x6b, 0x23));
        
    correctanswer1.setFont(new Font("ARIAL",Font.BOLD,14));
    correctanswer2.setFont(new Font("ARIAL",Font.BOLD,14));
    correctanswer3.setFont(new Font("ARIAL",Font.BOLD,14));
    correctanswer4.setFont(new Font("ARIAL",Font.BOLD,14));
    
    button1.setSelected(true);
    button2.setSelected(true);
    button3.setSelected(true);
    button4.setSelected(true);
    
    answer1a.setForeground(Color.red);

    for(int i=0; i<answer.size(); i++){
       answer.get(i).get(0).setEnabled(false);
       answer.get(i).get(1).setEnabled(false);
       answer.get(i).get(2).setEnabled(false);
       answer.get(i).get(3).setEnabled(false);
    }
    
    if(button1.getText() == answer1a.getText()){
        button1.setForeground(Color.GREEN);
    } else {
        button1.setForeground(Color.red);
        question1Panel.repaint();
        question1Panel.revalidate();
    }
    
    if(button2.getText() == answer2b.getText()){
        button2.setBackground(Color.GREEN);
    } else {
        button2.setBackground(Color.red);
    }
        
    if(button3.getText() == answer3c.getText()){
        button3.setBackground(Color.GREEN);
    } else {
        button3.setBackground(Color.red);
    }
            
    if(button4.getText() == answer4d.getText()){
        button4.setBackground(Color.GREEN);
    } else {
        button4.setBackground(Color.red);
    }
 
    backButton = new JButton("Done");
    backButton.setBackground(Color.WHITE);
    backButton.setFocusable(false);
    backButton.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e) {
            frame.dispose();
            new guestHomePage();
        }  
    });
  
    frame.setTitle("Quiz Answers");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(800,600);
    frame.setLayout(new FlowLayout());
    frame.setResizable(false);
    frame.setVisible(true);
    frame.setLocationRelativeTo(null);
    frame.add(label);
    frame.add(scrollPane);
    frame.add(backButton);

    }
}
