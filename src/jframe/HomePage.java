/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import static java.awt.Color.WHITE;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.lang.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;



/**
 *
 * @author User
 */
public class HomePage extends JFrame implements ActionListener{
    JButton closeButton;
    JLabel label1;
    JRadioButton button1;
    JRadioButton button2;
    JRadioButton button3;
    JRadioButton button4;
    JRadioButton button5;
    JRadioButton button6;
    ArrayList<JRadioButton> radioButton = new ArrayList<>();
    
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    
    JMenuItem home;
    JMenuItem logout;
     
    ImageIcon image = new ImageIcon("articlebg1.jpg");
    JLabel homeLabel = new JLabel();
     
    ArrayList<JPanel> panelList = new ArrayList<>();
    ArrayList<JButton> buttonList = new ArrayList<>();
     
    JFrame feedbackFrame = new JFrame();
    JFrame frame = new JFrame();
     
    HomePage(){

    homeLabel.setIcon(image);
    homeLabel.setVisible(true);
    homeLabel.setIconTextGap(-105);    
    homeLabel.setHorizontalTextPosition(JLabel.CENTER);
    homeLabel.setVerticalTextPosition(JLabel.TOP);
    homeLabel.setBounds(0,0,900,600);
    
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
    
    label1 = new JLabel();
    label1.setText("WELCOME, Admin!");
    label1.setForeground(Color.WHITE);
    label1.setFont(new Font("MV Boli",Font.PLAIN, 40));
    label1.setBounds(210, 20, 400, 80);

    button1 = new JRadioButton("Edit Articles");
    button2 = new JRadioButton("Edit Latest News");
    button3 = new JRadioButton("Update Government Policies ");
    button4 = new JRadioButton("Renew Quizes");
    button5 = new JRadioButton("Check Feedbacks");
    button6 = new JRadioButton("Edit Feedback");
    
    button1.setForeground(Color.WHITE);
    button2.setForeground(Color.WHITE);
    button3.setForeground(Color.WHITE);
    button4.setForeground(Color.WHITE);
    button5.setForeground(Color.WHITE);
   
    radioButton.add(button1);
    radioButton.add(button2);
    radioButton.add(button3);
    radioButton.add(button4);
    radioButton.add(button5);
    radioButton.add(button6);
    
    ImageIcon transparentIcon = new ImageIcon(getTransparentImage());
    
    closeButton = new JButton("Log Out");
    closeButton.setBackground(Color.white);
    closeButton.setBounds(340,440,80,30);
    closeButton.setFocusable(false);
    closeButton.addActionListener(this);
   
    for(int i=0; i<radioButton.size(); i++){
        radioButton.get(i).setFont(new Font("MV Boli",Font.PLAIN, 25));
        radioButton.get(i).setBounds(260, 120+i*50, 400, 25);
        radioButton.get(i).setFocusable(false);
        radioButton.get(i).addActionListener(this);
        radioButton.get(i).setContentAreaFilled(false);
        radioButton.get(i).setForeground(Color.WHITE);
    }
    
    this.setTitle("Admin Home Page");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(null);   
    this.setLocationRelativeTo(null);
    this.setJMenuBar(menuBar);
    this.add(label1);
    this.add(button1);
    this.add(button2);
    this.add(button3);
    this.add(button4);
    this.add(button5);
    this.add(button6);
    this.add(closeButton);
    this.add(homeLabel);
    this.setVisible(true);
    }
 
    
    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==button1){
           new editArticlePage();
           this.dispose();
       }
       if(e.getSource()==button2){
           new editNewsPage();
           this.dispose();
       }
       if(e.getSource()==button3){
           new editGovernmentPoliciesUdpate();
           this.dispose();
       }
       if(e.getSource()==button4){
           new editQuiz();
           this.dispose();
       }
       if(e.getSource()==button5){
           new checkFeedbackPage();
           this.dispose();
       }
       if(e.getSource()==button6){
           new editFeedbackPage();
           this.dispose();
       }
       if(e.getSource()== home){
           new HomePage();
           this.dispose();
           feedbackFrame.dispose();
           frame.dispose();
        }
       if(e.getSource()== logout || e.getSource()==closeButton){
           new WelcomePage();
           this.dispose();
           feedbackFrame.dispose();
           frame.dispose();
        }   
}
    
     private static Image getTransparentImage() {
        int width = 16; // Set the desired width of the transparent icon
        int height = 16; // Set the desired height of the transparent icon

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();

        // Set the image to be fully transparent
        g2d.setComposite(AlphaComposite.Clear);
        g2d.fillRect(0, 0, width, height);
        g2d.setComposite(AlphaComposite.SrcOver);

        // Dispose of the graphics context
        g2d.dispose();

        return image;
    }
}

