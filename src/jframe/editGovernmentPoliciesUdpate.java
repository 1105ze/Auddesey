/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class editGovernmentPoliciesUdpate extends JFrame implements ActionListener{
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    
    JButton backButton;
    JButton saveButton;
    JTextArea wrapArea = new JTextArea(40, 50);
    
    editGovernmentPoliciesUdpate(){
        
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
        try (BufferedReader reader = new BufferedReader(new FileReader("GovernmentPoliciesUpdate.txt"))) {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            JLabel contentLabel = new JLabel("Laws & Policies");
            contentLabel.setFont(new Font("MV Boli",Font.PLAIN, 40));
            contentLabel.setBounds(270, 20, 600, 50);
        
            wrapArea.setFont(new Font("MV Boli", Font.PLAIN,12));
            wrapArea.setLineWrap(true);
            wrapArea.setWrapStyleWord(true);

            JScrollPane pane = new JScrollPane(wrapArea); // Add wrapArea to JScrollPane
            pane.setBounds(80, 85, 650, 350);
            
            backButton = new JButton("Back");
            backButton.setBounds(310, 450, 80, 30);
            backButton.setFocusable(false);
            backButton.setBackground(Color.white);
            backButton.addActionListener(this);
            
            saveButton = new JButton("Save");
            saveButton.setFocusable(false);
            saveButton.setBounds(420, 450, 80, 30);
            saveButton.setFocusable(false);
            saveButton.setBackground(Color.white);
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
                }
            });  
            String line = " ";
            do {
            wrapArea.append(line);
            wrapArea.append("\n"); // Add a newline between lines
            } while ((line = reader.readLine()) != null);

            this.setLayout(null); // Use BorderLayout for better placement
            this.setSize(800, 600);
            this.setLocationRelativeTo(null);
            this.setResizable(false);
            this.setVisible(true);
            this.add(contentLabel);
            this.add(pane);
            this.add(saveButton);
            this.add(backButton);
            this.setJMenuBar(menuBar);
            } catch (IOException e) {
            e.printStackTrace();     
    }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==backButton){
            this.dispose();
            new HomePage();
        }
        if(e.getSource() == saveButton){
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
        }
        if(e.getSource()==home){
            this.dispose();
            new HomePage();
        }
        if(e.getSource()==logout){
            this.dispose();
            new WelcomePage();
        }
    }
}
