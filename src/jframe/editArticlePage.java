/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

/**
 *
 * @author User
 */
public class editArticlePage extends JFrame implements ActionListener {
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
     
    ArrayList<JLabel> titleList = new ArrayList<>();
    JLabel title1 = new JLabel();
    JLabel title2 = new JLabel();
    JLabel title3 = new JLabel();
    JLabel title4 = new JLabel();
    JLabel title5 = new JLabel();
      
    ArrayList<JButton> modifyButtonList = new ArrayList<>();
    ArrayList<JButton> deleteButtonList = new ArrayList<>();
    ArrayList<File> fileList = new ArrayList<>();
   
    JButton ModifyButton1 = new JButton();
    JButton DeleteButton1 = new JButton();
    JButton ModifyButton2 = new JButton();
    JButton DeleteButton2 = new JButton();
    JButton ModifyButton3 = new JButton();
    JButton DeleteButton3 = new JButton();
    JButton ModifyButton4 = new JButton();
    JButton DeleteButton4 = new JButton();
    JButton ModifyButton5 = new JButton();
    JButton DeleteButton5 = new JButton();
    JButton backButton = new JButton();
 
    JPanel titlePanel = new JPanel();
    JPanel buttonPanel = new JPanel();
    JTextField setTitleText = new JTextField("");
    JTextField modifyTitleText = new JTextField();
   
    static String setTitle1;
    static String setTitle2;
    static String setTitle3;
    static String setTitle4;
    static String setTitle5;
   
    static String[] setTitle = new String[7];
    
    public editArticlePage(){
     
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
    
    setTitle[0]= setTitle1;
    setTitle[1]= setTitle2;
    setTitle[2]= setTitle3;
    setTitle[3]= setTitle4;
    setTitle[4]= setTitle5;

    //set title
    if(setTitle[0] == null){
        title1.setText("(1) Improve Education");
    } 
    else if(setTitle[0].equals("")){
        title1.setText("");
    }
    else{
        title1.setText(setTitle1);
    }
    
    if(setTitle[1] == null){
        title2.setText("(2) Awareness-Raising And Early Warning");
    } 
    else if(setTitle[1].equals("")){
        title2.setText(" ");
    }
    else{
        title2.setText(setTitle2);
    }
    
    if(setTitle[2] == null){
        title3.setText("<html>(3) Human and Institutional Capacity On<br>Climate Change Migatation</html>");
    } 
    else if(setTitle[2].equals("")){
        title3.setText(" ");
    }
    else{
        title3.setText(setTitle3);
    }
    
    if(setTitle[3] == null){
        title4.setText("(4) Adaptation");
    } 
    else if(setTitle[3].equals("")){
        title4.setText(" ");
    }
    else{
        title4.setText(setTitle4);
    }
     
    if(setTitle[4] == null){
        title5.setText("(5) Impact Reduction");
    } 
    else if(setTitle[4].equals("")){
       title5.setText(" ");
    }
    else{
        title5.setText(setTitle5);
    }
    
    //add title to titleList
    titleList.add(title1);
    titleList.add(title2);
    titleList.add(title3);
    titleList.add(title4);
    titleList.add(title5);
    
    for(int i=0; i<titleList.size(); i++){
        titleList.get(i).setFont(new Font("MV Boli",Font.PLAIN,20));
    }
    
    //add modify button to modifyButtonList
    modifyButtonList.add(ModifyButton1);
    modifyButtonList.add(ModifyButton2);
    modifyButtonList.add(ModifyButton3);
    modifyButtonList.add(ModifyButton4);
    modifyButtonList.add(ModifyButton5);
    
    //add delete button to deleteButtonList
    deleteButtonList.add(DeleteButton1);
    deleteButtonList.add(DeleteButton2);
    deleteButtonList.add(DeleteButton3);
    deleteButtonList.add(DeleteButton4);
    deleteButtonList.add(DeleteButton5);
    
    File file1 = new File("Article1.txt");
    File file2 = new File("Article2.txt");
    File file3 = new File("Article3.txt");
    File file4 = new File("Article4.txt");
    File file5 = new File("Article5.txt");
    
    fileList.add(file1);
    fileList.add(file2);
    fileList.add(file3);
    fileList.add(file4);
    fileList.add(file5);
    
    ImageIcon changepic = new ImageIcon("changepic.png");
    Image changepic1 = changepic.getImage().getScaledInstance(40, 35, Image.SCALE_SMOOTH);
    //ImageIcon changepic2 = new ImageIcon(changepic1);
    
    ImageIcon deletepic = new ImageIcon("deleteicon.jpg");
    Image deletepic1 = deletepic.getImage().getScaledInstance(40, 35, Image.SCALE_SMOOTH);
    
    ImageIcon backgroundimg = new ImageIcon("background.PNG");
    JLabel homeLabel = new JLabel();
    homeLabel.setIcon(backgroundimg);
    homeLabel.setBounds(0,0,800,600);
    //set button details
    for(JButton button : modifyButtonList){
        button.setFocusable(false);
        button.addActionListener(this);
    }
    for(JButton button : deleteButtonList){
        button.setFocusable(false);
        button.addActionListener(this);
    }
   
    for(int i=0; i<modifyButtonList.size(); i++){
        modifyButtonList.get(i).setPreferredSize(new Dimension(80,30));
        modifyButtonList.get(i).setIcon(new ImageIcon(changepic1));
        modifyButtonList.get(i).setBackground(Color.white);
    }
    for(int i=0; i<deleteButtonList.size(); i++){
        deleteButtonList.get(i).setPreferredSize(new Dimension(80,30));
        deleteButtonList.get(i).setIcon(new ImageIcon(deletepic1));
        deleteButtonList.get(i).setBackground(Color.white);
    } 
    
    backButton=new JButton("Back");
    backButton.setFocusable(false);
    backButton.setBounds(350, 450, 80, 30);
    backButton.setBackground(Color.white);
    backButton.addActionListener(this);
 
    titlePanel.setBounds(100, 30, 500, 400);
    titlePanel.setLayout(new GridLayout(5,0));
    for(int i=0; i<titleList.size(); i++){
        titlePanel.add(titleList.get(i)); 
    }
    
    buttonPanel.setBounds(600, 30, 150, 400);
    buttonPanel.setLayout(new GridLayout(5,2,10,40));
    for(int i=0; i<titleList.size(); i++){
       buttonPanel.add(modifyButtonList.get(i));
       buttonPanel.add(deleteButtonList.get(i));
    }
    
    // set frame details
    this.setTitle("Edit Page");
    this.setSize(800, 600);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setResizable(false);
    this.setLayout(null);
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.add(titlePanel);
    this.add(buttonPanel);
    this.add(backButton);
    this.setJMenuBar(menuBar);
    this.add(homeLabel);
    }

    // add ActionListener
    @Override
    public void actionPerformed(ActionEvent e) {     
        for(int i=0; i<deleteButtonList.size(); i++){
            if(e.getSource()== deleteButtonList.get(i)){
            delete(i);
            }
        }

        for(int i=0; i<modifyButtonList.size(); i++){
            if(e.getSource() == modifyButtonList.get(i)){
            modify(i);  
            }
        }
        
        if(e.getSource() == backButton){
           new HomePage();
           this.dispose();
        }
        
        if (e.getSource() == home) {
        new HomePage();
        this.dispose();
        }
        
        if (e.getSource() == logout) {
        new WelcomePage();
        this.dispose();
        }
    }

    public void modify(int x){
        JFrame frame = new JFrame();
                
        JLabel titleLabel = new JLabel("Title");
        titleLabel.setFont(new Font("MV Boli",Font.PLAIN,20));
        titleLabel.setPreferredSize(new Dimension(100,50));
        
        JLabel contentLabel = new JLabel("Content");
        contentLabel.setPreferredSize(new Dimension(100,50));
        contentLabel.setFont(new Font("MV Boli",Font.PLAIN,20));
        
        JButton SaveButton = new JButton("Save");
        SaveButton.setPreferredSize(new Dimension(80,30));
        SaveButton.setBackground(Color.white);
        SaveButton.setFocusable(false);
        
        JButton CancelButton = new JButton("Cancel");
        CancelButton.setPreferredSize(new Dimension(80,30));
        CancelButton.setBackground(Color.white);
        CancelButton.setFocusable(false);
        
        modifyTitleText = new JTextField(titleList.get(x).getText());
        modifyTitleText.setPreferredSize(new Dimension(615,50));
        
        JTextArea setTextArea = new JTextArea(24,60);
        setTextArea.setPreferredSize(new Dimension(600,800));
        setTextArea.setLineWrap(true);
        setTextArea.setWrapStyleWord(true);
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileList.get(x)));
            String line;
                while((line = reader.readLine()) != null){
                setTextArea.append(line + "\n"); 
                }
        } catch (FileNotFoundException ex) {
           Logger.getLogger(editArticlePage.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
           Logger.getLogger(editArticlePage.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        JScrollPane pane = new JScrollPane(setTextArea);
       
        JPanel setTitlePanel = new JPanel();
        setTitlePanel.setPreferredSize(new Dimension(800,80));
        setTitlePanel.setLayout(new FlowLayout());
        setTitlePanel.add(titleLabel);
        setTitlePanel.add(modifyTitleText);
        
        JPanel setTextPanel = new JPanel();
        setTextPanel.setLayout(new FlowLayout());
        setTextPanel.add(contentLabel);
        setTextPanel.add(pane);
        
        frame.setTitle("Article Page");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.add(setTitlePanel);
        frame.add(setTextPanel);
        frame.add(CancelButton);
        frame.add(SaveButton);
           
        CancelButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()== CancelButton){
            frame.dispose();
            }
        }
        });    
      
        SaveButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()== SaveButton){
            frame.dispose();
                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter(fileList.get(x)));
                    writer.append( setTextArea.getText());
                    writer.close();
                } catch (IOException ex) {
                  Logger.getLogger(editArticlePage.class.getName()).log(Level.SEVERE, null, ex);
                }
                setTitle[x] = modifyTitleText.getText(); 
                setTitle1 = setTitle[0];
                setTitle2 = setTitle[1];
                setTitle3 = setTitle[2];
                setTitle4 = setTitle[3];
                setTitle5 = setTitle[4];
                
                titleList.get(x).setText(setTitle[x]);
                titleList.get(x).setVisible(true);
                editArticlePage.this.repaint();
                editArticlePage.this.revalidate();   
            }
        }    
        });
    }
 
    public void delete(int x){
        int answer = JOptionPane.showConfirmDialog(null, "Are you sure want to delete?", null, JOptionPane.YES_NO_OPTION);
            if(answer == JOptionPane.YES_OPTION){ 
            try {
                  BufferedWriter writer = new BufferedWriter(new FileWriter(fileList.get(x)));
                  writer.append("");
                  writer.close();
            } catch (IOException ex) {
                  Logger.getLogger(editArticlePage.class.getName()).log(Level.SEVERE, null, ex);
            }
                buttonPanel.remove(modifyButtonList.get(x));
                buttonPanel.remove(deleteButtonList.get(x));
                titlePanel.remove(titleList.get(x));
                setTitle[x] ="";
                setTitle1 = setTitle[0];
                setTitle2 = setTitle[1];
                setTitle3 = setTitle[2];
                setTitle4 = setTitle[3];
                setTitle5 = setTitle[4];
                this.repaint();
            }
    } 
}
