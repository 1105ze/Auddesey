/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class NewsPage extends JFrame implements ActionListener{
    ImageIcon image = new ImageIcon("earth-day.png");
    JLabel label = new JLabel();
    JLabel newspage = new JLabel();
    JLabel news1Label = new JLabel();
    JLabel news2Label = new JLabel();
    JLabel news3Label = new JLabel();
    JLabel news4Label = new JLabel();
        
    JButton closeButton;
    JButton newsButton1;
    JButton newsButton2;
    JButton newsButton3;
    JButton newsButton4;
    ArrayList<JButton> newsButton = new ArrayList<>();
    
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    
    File newsFile1 = new File("News1.txt");
    File newsFile2 = new File("News2.txt");
    File newsFile3 = new File("News3.txt");
    File newsFile4 = new File("News4.txt");
    ArrayList<File> newsFile = new ArrayList<>();
    
    static String[] newsTitle = new String[10];
    static String newsTitle1="News 1-Global Focus Intensifies on Achieving SDG 13";
    static String newsTitle2="<html>News 2-WHO Warns of Rising Malaria <br> Cases Due to Climate Change </html>";
    static String newsTitle3="<html>News 3-Dubai Climate Conference <br> Addresses Urgent Global Climate </html> "; 
    static String newsTitle4="News 4-COP28 in Dubai";
    
NewsPage(){
    ImageIcon image2= new ImageIcon("background.jpg");
    newspage.setIcon(image2);
    newspage.setVisible(true);
    newspage.setIconTextGap(-105);    
    newspage.setHorizontalTextPosition(JLabel.CENTER);
    newspage.setVerticalTextPosition(JLabel.TOP);
    newspage.setBounds(0,-50,800,600);
    
    label.setIcon(image);
       
    homeMenu= new JMenu("Home");
    homeMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));

    logoutMenu = new JMenu("Log Out");
    logoutMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
     
    home = new JMenuItem("Home");
    home.addActionListener(this);
    home.setFont(new Font("MV Boli",Font.PLAIN, 15));
    homeMenu.add(home);
    
    logout = new JMenuItem("Log Out");
    logout.addActionListener(this);
    logout.setFont(new Font("MV Boli",Font.PLAIN, 15));
    logoutMenu.add(logout);
    
    menuBar.setLayout(new FlowLayout());
    menuBar.add(homeMenu);
    menuBar.add(logoutMenu);

    JLabel titleLabel = new JLabel("<html>“Earth provides enough to satisfy every man's need, <br> but not every man's greed.”- Mahatma Gandhi </html>");  
    titleLabel.setFont(new Font("Tempus sans TIC",Font.ITALIC,20) );
    titleLabel.setForeground(Color.WHITE);
    titleLabel.setBounds(125, 380, 480, 90);
      
    newsFile.add(newsFile1);
    newsFile.add(newsFile2);
    newsFile.add(newsFile3);
    newsFile.add(newsFile4);
    
    newsTitle[0]=newsTitle1;
    newsTitle[1]=newsTitle2;
    newsTitle[2]=newsTitle3; 
    newsTitle[3]=newsTitle4;
    
    ImageIcon icon6 = new ImageIcon();
    closeButton = new JButton("Back");
    closeButton.setFocusable(false);
    closeButton.setBackground(Color.WHITE);
    closeButton.setBounds(320, 480, 100, 20);
    closeButton.addActionListener(this);

    newsButton1 = new JButton("News 1");
    newsButton2 = new JButton("News 2");
    newsButton3 = new JButton("News 3");
    newsButton4 = new JButton("News 4");
    
    newsButton.add(newsButton1);
    newsButton.add(newsButton2);
    newsButton.add(newsButton3);
    newsButton.add(newsButton4);
    
    for(int i=0; i<newsButton.size(); i++){
        ImageIcon icon = new ImageIcon("earth-day.png");
        newsButton.get(i).setBounds(125, 40+i*90, 480, 70);
        newsButton.get(i).setFont(new Font("Mv Boli",Font.BOLD,30));
        newsButton.get(i).setFocusable(false);
        newsButton.get(i).addActionListener(this);
        newsButton.get(i).setFocusable(false);
        newsButton.get(i).setIcon(icon); 
        this.add(newsButton.get(i));
    }
    newsButton1.setBackground(new Color(0xD6, 0xF5, 0xD6));
    newsButton2.setBackground(Color.WHITE);
    newsButton3.setBackground(new Color(0xD6, 0xF5, 0xD6));
    newsButton4.setBackground(Color.WHITE);

    this.setTitle("Latest News");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setLayout(null);
    this.setResizable(false);
    this.setVisible(true);
    this.setJMenuBar(menuBar);
    this.add(titleLabel);
    this.add(closeButton);
    this.add(newspage);
    this.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()== closeButton){
            this.dispose();
            new guestHomePage();
        }
        for(int i=0; i<newsButton.size(); i++){
            if(e.getSource()==newsButton.get(i)){
                news(i);
                this.dispose();
            }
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
    
    public void news(int x){
        try (BufferedReader reader = new BufferedReader(new FileReader(newsFile.get(x)))) {
            JFrame frame = new JFrame();
            ImageIcon image = new ImageIcon("articlebg1.jpg");
            news1Label.setIcon(image);
            news1Label.setVisible(true);
            news1Label.setBounds(0,0,800,600);               
            
            JLabel titleLabel = new JLabel();  
            if(editNewsPage.title[x] == null){
                titleLabel.setText(newsTitle[x]);
            } else{
                titleLabel.setText(editNewsPage.title[x]);
            }
            titleLabel.setForeground(Color.white);
            titleLabel.setFont(new Font("MV Boli",Font.PLAIN,20) );
            titleLabel.setBounds(180, 18, 600, 60);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextArea wrapArea = new JTextArea();
            wrapArea.setLineWrap(true);
            wrapArea.setWrapStyleWord(true);
            wrapArea.setEditable(false);
            wrapArea.setBounds(10, 10, 200, 100);
            
            // Add wrapArea to JScrollPane
            JScrollPane pane = new JScrollPane(wrapArea);
            pane.setBounds(50,100,680,400);
        
            JButton closeButton = new JButton("Back");
            closeButton.setBounds(330,520,100,20);
            closeButton.setBackground(Color.WHITE);    
            closeButton.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                    new NewsPage();
                    frame.dispose();
                }  
            });         
            closeButton.setPreferredSize(new Dimension(50,30));
            
            String line ="";
            while ((line = reader.readLine()) != null){
            wrapArea.append(line);
            wrapArea.append("\n"); // Add a newline between lines
            }

            frame.setLayout(null); // Use BorderLayout for better placement
            frame.add(titleLabel);
            frame.setTitle("News 1");
            frame.add(pane); 
            frame.add(closeButton);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.add(news1Label);
            
        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
}

