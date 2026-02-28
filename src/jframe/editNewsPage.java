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
public class editNewsPage extends JFrame implements ActionListener{
    JButton backButton;
    JButton saveButton;
    JButton closeButton;
    
    ArrayList<JButton> buttonList = new ArrayList<>();
    JButton editNewsButton1;
    JButton editNewsButton2;
    JButton editNewsButton3;
    JButton editNewsButton4;
    
    JTextField newsTitle;
    
    JLabel titleLabel;
    JLabel contentLabel;
    
    JPanel titlePanel;
    JPanel newsPanel;
    JPanel contentPanel;
    
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    
    ArrayList<File> fileList = new ArrayList<>();
    
    static String title1;
    static String title2;
    static String title3;
    static String title4;
    
    static String[] title = new String[4];
    
editNewsPage(){
    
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
     
    JLabel titleLabel = new JLabel("Edit Latest News");  
    titleLabel.setFont(new Font("MV Boli",Font.PLAIN,40) );
    titleLabel.setBounds(250, 50, 500, 50);
    
    title[0]= title1;
    title[1]= title2;
    title[2]= title3;
    title[3]= title4;
    
    editNewsButton1 = new JButton(); 
    if(title1 == null){
        editNewsButton1.setText(NewsPage.newsTitle1);
    }else{
        editNewsButton1.setText(title1);
    }
    
    if(title2 == null){
        editNewsButton2 = new JButton(NewsPage.newsTitle2);
    } else {
       editNewsButton2 = new JButton(title2);
    }
        
    if(title3 == null){
        editNewsButton3 = new JButton(NewsPage.newsTitle3);    
    } else{
      editNewsButton3 = new JButton(title3);  
    }
    
    if(title4 == null){
        editNewsButton4 = new JButton(NewsPage.newsTitle4);
    } else{
        editNewsButton4 = new JButton(title4);
    }
    
    buttonList.add(editNewsButton1);
    buttonList.add(editNewsButton2);
    buttonList.add(editNewsButton3);
    buttonList.add(editNewsButton4);
      
    for(int i=0; i<buttonList.size(); i++){
        buttonList.get(i).setFont(new Font("Mv Boli",Font.PLAIN,18));
        buttonList.get(i).setFocusable(false);
        buttonList.get(i).addActionListener(this);
    }
    
    newsPanel = new JPanel();
    newsPanel.setLayout(new GridLayout(4,0,10,15));
    newsPanel.setPreferredSize(new Dimension(600,350)); 
    for(int i=0; i<buttonList.size(); i++){
        newsPanel.add(buttonList.get(i));
    }
    File newsfile1 = new File("News1.txt");
    File newsfile2 = new File("News2.txt");
    File newsfile3 = new File("News3.txt");
    File newsfile4 = new File("News4.txt");
    
    fileList.add(newsfile1);
    fileList.add(newsfile2);
    fileList.add(newsfile3);
    fileList.add(newsfile4);
    
    closeButton = new JButton("Back");
    closeButton.setPreferredSize(new Dimension(80,30));
    closeButton.setFocusable(false);
    closeButton.addActionListener(this);
    
    this.setTitle("News");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setLayout(new FlowLayout(FlowLayout.CENTER,100,10));
    this.setResizable(false);
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.add(titleLabel);
    this.add(newsPanel);
    this.add(closeButton);
    this.setJMenuBar(menuBar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        for(int i=0; i<buttonList.size(); i++){
            if(e.getSource()== buttonList.get(i)){
                editNews(i);
            }
        }

        if(e.getSource()== home || e.getSource()==closeButton){
            this.dispose();
            new HomePage();
        }
        
        if(e.getSource()== logout){
            this.dispose();
            new WelcomePage();
        }     
    }

    void editNews(int x){
            try (BufferedReader reader = new BufferedReader(new FileReader(fileList.get(x)))) {
            JFrame frame = new JFrame();

            titleLabel = new JLabel("Title");
            titleLabel.setFont(new Font("MV Boli", Font.PLAIN,30));
            titleLabel.setPreferredSize(new Dimension(120,100));
            titleLabel.setOpaque(true);
            
            contentLabel = new JLabel("Content");
            contentLabel.setPreferredSize(new Dimension(125,50));
            contentLabel.setFont(new Font("MV Boli", Font.PLAIN,30));
            
            newsTitle = new JTextField(buttonList.get(x).getText());
            newsTitle.setPreferredSize(new Dimension(510,50));   
            
            JTextArea wrapArea = new JTextArea(23,50);
            wrapArea.setPreferredSize(new Dimension(500,800));
            wrapArea.setLineWrap(true);
            wrapArea.setWrapStyleWord(true);

            JScrollPane pane = new JScrollPane(wrapArea); // Add wrapArea to JScrollPane
            
            titlePanel = new JPanel();
            titlePanel.setLayout(new FlowLayout());
            titlePanel.setBounds(30,0,700,100);
            titlePanel.add(titleLabel);
            titlePanel.add(newsTitle);

            contentPanel = new JPanel();
            contentPanel.setLayout(new FlowLayout());
            contentPanel.setBounds(30, 100, 700, 400);
            contentPanel.add(contentLabel);
            contentPanel.add(pane);
            
            backButton = new JButton("Back");
            backButton.setBounds(300, 500, 80, 30);
            backButton.setBackground(Color.WHITE);
            backButton.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                  if(e.getSource()==backButton){
                      frame.dispose();
                  }
                }    
            });
            
            saveButton = new JButton("Save");
            saveButton.setFocusable(false);
            saveButton.setBounds(400, 500, 80, 30);
            saveButton.setBackground(Color.WHITE);
            saveButton.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setCurrentDirectory(new File("."));
                   
                    int response = fileChooser.showSaveDialog(null);
                    if(response == JFileChooser.APPROVE_OPTION){
                        File file;
                        PrintWriter fileOut = null;
                       
                        file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                        try {
                           fileOut = new PrintWriter(file);
                           fileOut.println(wrapArea.getText());
                        } catch (FileNotFoundException ex) {
                           Logger.getLogger(editNewsPage.class.getName()).log(Level.SEVERE, null, ex);
                        }finally{
                           fileOut.close();    
                        }
                    }
                    if(e.getSource()== saveButton){
                        title[x] = newsTitle.getText();
                        title1 = title[0];
                        title2 = title[1];
                        title3 = title[2];
                        title4 = title[3];
                        buttonList.get(x).setText(title[x]);    
                    }
                }              
            });
            
            String line;
            while ((line = reader.readLine()) != null){
            wrapArea.append(line);
            wrapArea.append("\n"); // Add a newline between lines
            } 
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null); // Use BorderLayout for better placement
            frame.add(saveButton);
            frame.add(backButton);
            frame.add(titlePanel);
            frame.add(contentPanel);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            } catch (IOException e) {
            e.printStackTrace();
            } 
    }
    
}