/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;

/**
 *
 * @author User
 */
public class feedbackPage extends JFrame implements ActionListener {
    JFrame feedbackFrame;
    
    JPanel feedbackPanel1 = new JPanel();
    JPanel feedbackPanel2 = new JPanel();
    JPanel feedbackPanel3 = new JPanel();
    JPanel feedbackPanel4 = new JPanel();
    JPanel feedbackPanel5 = new JPanel();
    JPanel feedbackPanel6 = new JPanel();  
    ArrayList<JPanel> feedbackPanel = new ArrayList<>();
    
    JPanel finalfeedbackPanel;
    
    JRadioButton feedback1Button;
    JRadioButton feedback2Button;
    JRadioButton feedback3Button;
    JRadioButton feedback4Button;
    JRadioButton feedback5Button;
    ButtonGroup buttonGroup;
    JButton submitButton;
    JButton cancelButton;
    
    JLabel question1Label = new JLabel();
    JLabel question2Label = new JLabel();
    JLabel question3Label = new JLabel();
    JLabel question4Label = new JLabel();
    JLabel question5Label = new JLabel();
    JLabel question6Label = new JLabel();
    ArrayList<JLabel> questionLabel = new ArrayList<>();
    
    ArrayList<JRadioButton> feedbackButton1 = new ArrayList<>();
    ArrayList<JRadioButton> feedbackButton2 = new ArrayList<>();
    ArrayList<JRadioButton> feedbackButton3 = new ArrayList<>();
    ArrayList<JRadioButton> feedbackButton4 = new ArrayList<>();
    ArrayList<JRadioButton> feedbackButton5 = new ArrayList<>();
    ArrayList<JRadioButton> feedbackButton6 = new ArrayList<>();
    ArrayList<ArrayList <JRadioButton>> feedbackButton = new ArrayList<>();
    
    static JTextField feedbackTextField1 = new JTextField();
    static JTextField feedbackTextField2 = new JTextField();
    static JTextField feedbackTextField3 = new JTextField();
    static JTextField feedbackTextField4 = new JTextField();
    static JTextField feedbackTextField5 = new JTextField();
    static JTextField feedbackTextField6 = new JTextField();
    ArrayList<JTextField> feedbackTextField = new ArrayList<>();
    
    static String[] feedback1 = new String[30];
    static String[] feedback2 = new String[30];
    static String[] feedback3 = new String[30];
    static String[] feedback4 = new String[30];
    static String[] feedback5 = new String[30];
    static String[] feedback6 = new String[30];
    ArrayList<String[]> feedback = new ArrayList<>();
    static int[] rate = new int[10];
    static int currentIndex=0; 
    
    feedbackPage(){
        feedbackFrame = new JFrame("Feedbacks");
        JLabel titleLabel = new JLabel("Feedbacks ");
        titleLabel.setFont(new Font("MV Boli",Font.PLAIN, 30));
        titleLabel.setForeground(new Color(0x00, 0x6b, 0x23));
        
        feedback.add(feedback1);
        feedback.add(feedback2);
        feedback.add(feedback3);
        feedback.add(feedback4);
        feedback.add(feedback5);
        feedback.add(feedback6);

        questionLabel.add(question1Label);
        questionLabel.add(question2Label);
        questionLabel.add(question3Label);
        questionLabel.add(question4Label);
        questionLabel.add(question5Label);
        questionLabel.add(question6Label);
        
        for(int i=0; i<questionLabel.size(); i++){
            if(editFeedbackPage.finalfeedbackquestion[i] == null){
                questionLabel.get(i).setText(editFeedbackPage.beginfeedbackquestion[i]);
                System.out.println("1");
            } else {
                questionLabel.get(i).setText(editFeedbackPage.finalfeedbackquestion[i]);
            }
            questionLabel.get(i).setFont(new Font("MV Boli",Font.PLAIN, 16));
            questionLabel.get(i).setForeground(Color.WHITE);
            questionLabel.get(i).setPreferredSize(new Dimension(650,50));
        }
        
        feedbackPanel.add(feedbackPanel1);
        feedbackPanel.add(feedbackPanel2);
        feedbackPanel.add(feedbackPanel3);
        feedbackPanel.add(feedbackPanel4);
        feedbackPanel.add(feedbackPanel5);
        feedbackPanel.add(feedbackPanel6);
        
        feedbackButton.add(feedbackButton1);
        feedbackButton.add(feedbackButton2);
        feedbackButton.add(feedbackButton3);
        feedbackButton.add(feedbackButton4);
        feedbackButton.add(feedbackButton5);
        feedbackButton.add(feedbackButton6);
        
        feedbackTextField.add(feedbackTextField1);
        feedbackTextField.add(feedbackTextField2);
        feedbackTextField.add(feedbackTextField3);
        feedbackTextField.add(feedbackTextField4);
        feedbackTextField.add(feedbackTextField5);
        feedbackTextField.add(feedbackTextField6);
        
        for(int i=0; i<feedbackPanel.size(); i++){   
            feedbackPanel.get(i).setPreferredSize(new Dimension(700,100));
            feedbackPanel.get(i).setLayout(new FlowLayout());
            feedbackPanel.get(i).add(questionLabel.get(i));
            feedbackPanel.get(i).setBackground(new Color(0x00, 0x6b, 0x23));
            
            if(editFeedbackPage.type[i] == null){
                radioButton(feedbackPanel1, feedbackButton1);
                radioButton(feedbackPanel2, feedbackButton2);
                textField(feedbackPanel3, feedbackTextField3);
                radioButton(feedbackPanel4, feedbackButton4);
                textField(feedbackPanel5, feedbackTextField5);
                radioButton(feedbackPanel6, feedbackButton6); 
            } else {
                if(editFeedbackPage.type[i].equals("CheckBox")){
                    radioButton(feedbackPanel.get(i), feedbackButton.get(i));
                } else if (editFeedbackPage.type[i].equals("TextField")){
                    textField(feedbackPanel.get(i), feedbackTextField.get(i));
                }
            }
        }

        finalfeedbackPanel = new JPanel();
        finalfeedbackPanel.setPreferredSize(new Dimension(680,700));
        finalfeedbackPanel.setLayout(new FlowLayout());
        finalfeedbackPanel.setBackground(new Color(0x00, 0x6b, 0x23));
        
        finalfeedbackPanel.add(feedbackPanel1);
        finalfeedbackPanel.add(feedbackPanel2);
        finalfeedbackPanel.add(feedbackPanel3);
        finalfeedbackPanel.add(feedbackPanel4);
        finalfeedbackPanel.add(feedbackPanel5);
        finalfeedbackPanel.add(feedbackPanel6);
        
        JScrollPane scrollPane = new JScrollPane(finalfeedbackPanel);
        scrollPane.setPreferredSize(new Dimension(700,450));
        
        submitButton = new JButton("Submit");
        submitButton.setPreferredSize(new Dimension(80,30));
        submitButton.setBackground(Color.white);
        submitButton.setFocusable(false);
        submitButton.addActionListener(this);
        
        cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(80,30));
        cancelButton.setBackground(Color.white);
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(this);
        
        feedbackFrame.setSize(800, 600);
        feedbackFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        feedbackFrame.setLayout(new FlowLayout());
        feedbackFrame.setResizable(false);
        feedbackFrame.setVisible(true);
        feedbackFrame.setLocationRelativeTo(null);
        feedbackFrame.add(titleLabel);
        feedbackFrame.add(scrollPane);
        feedbackFrame.add(cancelButton);
        feedbackFrame.add(submitButton);
        feedbackFrame.repaint();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==cancelButton){
             feedbackFrame.dispose();
             new guestHomePage();
         }
       
        if(e.getSource()==submitButton){
//            for(int i=0; i< feedbackPanel.size(); i++){
            if(editFeedbackPage.type[0] == null){
                if(feedbackTextField3.getText().isBlank() || feedbackTextField5.getText().isBlank()){
                    JOptionPane.showMessageDialog(null, "Feedback cannot be blank", "Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    feedbackFrame.dispose();
                    new guestHomePage();
                    for(int j=0; j<feedbackButton1.size(); j++){
                    if(feedbackButton1.get(j).isSelected()){
                       feedback1[currentIndex] = feedbackButton1.get(j).getText();
                    }
                    }
                    for(int j=0; j<feedbackButton2.size(); j++){
                    if(feedbackButton2.get(j).isSelected()){
                       feedback2[currentIndex] = feedbackButton2.get(j).getText();
                    }
                    }
                    for(int j=0; j<feedbackButton4.size(); j++){
                    if(feedbackButton4.get(j).isSelected()){
                       feedback4[currentIndex] = feedbackButton4.get(j).getText();
                    }
                    }
                    for(int j=0; j<feedbackButton6.size(); j++){
                    if(feedbackButton6.get(j).isSelected()){
                       feedback6[currentIndex] = feedbackButton6.get(j).getText();
                    }
                    }                    
                    feedback3[currentIndex] = feedbackTextField3.getText();
                    feedback5[currentIndex] = feedbackTextField5.getText();
                    currentIndex += 1;
                    
                    JOptionPane.showConfirmDialog(null, "Submit successfully!", "Feedbacks", JOptionPane.PLAIN_MESSAGE);
                    }
                    feedbackTextField1.setText("");
                    feedbackTextField2.setText("");
                    feedbackTextField3.setText("");
                    feedbackTextField4.setText("");
                    feedbackTextField5.setText("");
                    feedbackTextField6.setText("");
            }else{
                    for(int i=0; i<feedbackPanel.size(); i++){
                    if(editFeedbackPage.type[i].equals("CheckBox")){
                        for(int j=0; j<feedbackButton1.size(); j++){
                            if(feedbackButton.get(i).get(j).isSelected())
                            feedback.get(i)[currentIndex] = feedbackButton.get(i).get(j).getText();
                            System.out.println(feedback.get(i)[currentIndex]);
                        }
                    } else if (editFeedbackPage.type[i].equals("TextField")){
                        feedback.get(i)[currentIndex] = feedbackTextField.get(i).getText();
                    }
                    }
                    feedbackFrame.dispose();
                    new guestHomePage();
                }
            }      
//    }
    }
    public void radioButton(JPanel panel, ArrayList<JRadioButton> feedbackButton){ 
        feedback1Button = new JRadioButton("1");
        feedback2Button = new JRadioButton("2");
        feedback3Button = new JRadioButton("3");
        feedback4Button = new JRadioButton("4");
        feedback5Button = new JRadioButton("5");
        
        buttonGroup = new ButtonGroup();
        
        feedbackButton.add(feedback1Button);
        feedbackButton.add(feedback2Button);
        feedbackButton.add(feedback3Button);
        feedbackButton.add(feedback4Button);
        feedbackButton.add(feedback5Button);
        
        feedback1Button.setForeground(Color.white);
        feedback2Button.setForeground(Color.white);
        feedback3Button.setForeground(Color.white);
        feedback4Button.setForeground(Color.white);
        feedback5Button.setForeground(Color.white);
       
        for(int i=0; i<feedbackButton.size(); i++){
            feedbackButton.get(i).setPreferredSize(new Dimension(120,50));
            feedbackButton.get(i).setBackground(new Color(0x00, 0x6b, 0x23));
            feedbackButton.get(i).setFocusable(false);
            panel.add(feedbackButton.get(i));
            buttonGroup.add(feedbackButton.get(i));
        }
   }
   public void textField(JPanel panel, JTextField textfield){
       
       textfield.setPreferredSize(new Dimension(650,50));
       panel.add(textfield);
       
   }
}
