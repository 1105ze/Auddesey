/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.event.HyperlinkEvent;
import javax.swing.event.HyperlinkListener;

/**
 *
 * @author User
 */
public class articlePage extends JFrame implements ActionListener{
    JFrame articleFrame;
    
    JButton improveEducationButton;
    JButton awarenessRaisingButton;
    JButton changeMitigationButton;
    JButton adaptationButton;
    JButton impactReductionButton;
    JButton back;
    JButton homeButton;
    JLabel bgLabel;
    JLabel articlepage= new JLabel();
 
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu moreMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem aboutUs;
    JMenuItem logout;
    
    JTextArea textArea;
    
    File articleFile1 = new File("Article1.txt");
    File articleFile2 = new File("Article2.txt");
    File articleFile3 = new File("Article3.txt");
    File articleFile4 = new File("Article4.txt");
    File articleFile5 = new File("Article5.txt");
    ArrayList<File> articleFile = new ArrayList<>();
    
    String[] title =new String[5];
    
    articlePage(){

    home = new JMenuItem("Home");
    home.addActionListener(this);
    home.setFont(new Font("MV Boli",Font.PLAIN, 15));

    logout = new JMenuItem("Log Out");
    logout.addActionListener(this);
    logout.setFont(new Font("MV Boli",Font.PLAIN, 15));
    
    homeMenu= new JMenu("Home");
    homeMenu.add(home);
    homeMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
    
    logoutMenu = new JMenu("Log Out");
    logoutMenu.add(logout);
    logoutMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));

    menuBar.setLayout(new FlowLayout());
    menuBar.add(homeMenu);
    menuBar.add(logoutMenu);
    
    articleFile.add(articleFile1);
    articleFile.add(articleFile2);
    articleFile.add(articleFile3);
    articleFile.add(articleFile4);
    articleFile.add(articleFile5);
    
    title[0]="(1) Improve Education";
    title[1]="(2) Awareness-Raising and Early Warnings";
    title[2]="(3) Capacity for Climate Change Mitigation";
    title[3]="(4) Adaptation";
    title[4]="(5) Impact Reduction";
    
    ImageIcon image2 = new ImageIcon("background.jpg");
    articlepage.setIcon(image2);
    articlepage.setVisible(true);
    articlepage.setIconTextGap(-105);    
    articlepage.setHorizontalTextPosition(JLabel.CENTER);
    articlepage.setVerticalTextPosition(JLabel.TOP);
    articlepage.setBounds(0,-50,800,600);
    
    ImageIcon a = new ImageIcon("edu-2.png");
    improveEducationButton = new JButton("Improve Education");
    improveEducationButton.setFocusable(false);
    improveEducationButton.setFont(new Font( "MV Boli", Font.BOLD,18));
    improveEducationButton.setBounds(125, 40, 480,70);
    improveEducationButton.addActionListener(this);
    improveEducationButton.setBackground(new Color(0xD6, 0xF5, 0xD6));
    improveEducationButton.setIcon(a);
        
    ImageIcon b = new ImageIcon("early-warning.png");
    awarenessRaisingButton = new JButton("Awareness-raising and Early Warnings");
    awarenessRaisingButton.setFocusable(false);
    awarenessRaisingButton.setFont(new Font( "MV Boli", Font.BOLD,18));
    awarenessRaisingButton.setBounds(125, 130, 480, 70);
    awarenessRaisingButton.addActionListener(this);
    awarenessRaisingButton.setBackground(Color.white);
    awarenessRaisingButton.setIcon(b);
        
    ImageIcon c = new ImageIcon("Climate-Change.png");
    changeMitigationButton = new JButton("<html>Human and Institutional Capacity <br> on Climate Change Mitigation </html>");
    changeMitigationButton.setFocusable(false);
    changeMitigationButton.setFont(new Font( "MV Boli", Font.BOLD,18));
    changeMitigationButton.setBounds(125, 220, 480, 70);
    changeMitigationButton.addActionListener(this);
    changeMitigationButton.setBackground(new Color(0xD6, 0xF5, 0xD6));
    changeMitigationButton.setIcon(c);
        
    ImageIcon d = new ImageIcon("Adaptability.png");
    adaptationButton = new JButton("Adaptation");
    adaptationButton.setFocusable(false);
    adaptationButton.setFont(new Font( "MV Boli", Font.BOLD,18));
    adaptationButton.setBounds(125, 310, 480, 70);
    adaptationButton.addActionListener(this);
    adaptationButton.setBackground(Color.white);
    adaptationButton.setIcon(d);
        
    ImageIcon e= new ImageIcon("enviro-impro.png");
    impactReductionButton = new JButton("Impact Reduction");
    impactReductionButton.setFocusable(false);
    impactReductionButton.setFont(new Font( "MV Boli", Font.BOLD,18));
    impactReductionButton.setBounds(125,400 , 480, 70);
    impactReductionButton.addActionListener(this);
    impactReductionButton.setBackground(new Color(0xD6, 0xF5, 0xD6));
    impactReductionButton.setIcon(e);
    
    // Creating a home button with an icon
    back = new JButton("Back");
    back.setBounds(320,485 , 100, 20);
    back.setBackground(Color.WHITE);
    back.setFocusable(false);
    back.addActionListener(this);

    // Creating a background label with an icon
    ImageIcon bgimage = new ImageIcon("cc-bg-arc-1.png");
    bgLabel = new JLabel();
    bgLabel.setIcon(bgimage);
    bgLabel.setIconTextGap(-105);
    bgLabel.setHorizontalTextPosition(JLabel.CENTER);
    bgLabel.setVerticalTextPosition(JLabel.TOP);
    bgLabel.setBounds(0, 0, 900,550 );
  
     // Setting up the main frame
    this.setTitle("Article Page");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(null);
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.setJMenuBar(menuBar);
     
    // Adding components to the frame
    this.add(improveEducationButton);
    this.add(awarenessRaisingButton);
    this.add(changeMitigationButton);
    this.add(adaptationButton);
    this.add(back);
    this.add(impactReductionButton);
    this.add(bgLabel);
    this.add(articlepage);  
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         // Handling button clicks
        if(e.getSource()== back){
            this.dispose();
            new guestHomePage();
        }
        if (e.getSource() == improveEducationButton){
            article(0);
            this.dispose();
        }
        if (e.getSource() == awarenessRaisingButton){
            article(1);
            this.dispose();
        }
        if (e.getSource() == changeMitigationButton){
            article(2);
            this.dispose();
        }
        if (e.getSource() == adaptationButton){
           article(3);
            this.dispose();   
        }
        if (e.getSource() == impactReductionButton){
           article(4);
            this.dispose();   
        }
        if (e.getSource() == homeButton){
           new guestHomePage();
            this.dispose();   
        }
        if(e.getSource()==home){
           new guestHomePage();
           this.dispose();
        }
        if(e.getSource()==logout){
           new WelcomePage();
           this.dispose();
        }
    }
    
    public void article(int x){
        try {  
           
        articleFrame = new JFrame();
        
        ImageIcon image = new ImageIcon("background1.jpg");
        JLabel article1page = new JLabel();
        article1page.setIcon(image);
        article1page.setVisible(true);
        article1page.setBounds(0,0,800,600);

        
            BufferedReader reader = new BufferedReader(new FileReader(articleFile.get(x)));
            
            textArea = new JTextArea();
            textArea.setPreferredSize(new Dimension(580,800));
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);
            textArea.setEditable(false);
            
            String line ="";
            try {
                while((line = reader.readLine())!=null){
                    textArea.append(line);
                    textArea.append("\n"); 
                }
            } catch (IOException ex) {
                Logger.getLogger(articlePage.class.getName()).log(Level.SEVERE, null, ex);
            }
                    
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(650,380));
        
        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(80,30));
        backButton.setFocusable(false);
        backButton.addActionListener( new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                articleFrame.dispose();
                new articlePage();
            }
            
        });
        backButton.setBackground(Color.white);
        JPanel backButtonPanel = new JPanel();
        backButtonPanel.setPreferredSize(new Dimension(800,50));
        backButtonPanel.setBackground(new Color(0x00, 0x6B, 0x23));
        backButtonPanel.setLayout(new FlowLayout());
        backButtonPanel.add(backButton);
        
        JPanel panel1 = new JPanel();
        panel1.setPreferredSize(new Dimension(800,600));
        JLabel label1 = new JLabel();
        if(editArticlePage.setTitle[x] == null){
        label1.setText(title[x]);
        } 
        else if(editArticlePage.setTitle[x].equals("")){
        label1.setText("");
        }
        else{
        label1.setText(editArticlePage.setTitle[x]);
        }
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("MV Boli",Font.PLAIN, 22));
        label1.setPreferredSize(new Dimension(500,100));
        panel1.add(label1);
        panel1.add(scrollPane);
        panel1.add(backButtonPanel);
        panel1.setBackground(new Color(0x00, 0x6B, 0x23));       
      
        //Initialize and setting up Article components
        articleFrame.setTitle("Article");
        articleFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        articleFrame.setSize(800,600);
        articleFrame.setResizable(false);
        articleFrame.setLayout(new FlowLayout());
        articleFrame.setVisible(true);
        articleFrame.setLocationRelativeTo(null);
        // Adding components to Article frame
        articleFrame.add(panel1);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(articlePage.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        
    }
//    @Override
        //ActionListener to handle button action
//    public void actionPerformed(ActionEvent e) {
//        
//         if (e.getSource() == back){
//
//            this.dispose();
//         }
//    }   
    
}
    

