/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

/**
 *
 * @author User
 */
public class shareInfo extends JFrame implements ActionListener{

    JTextArea commentTextArea;
    JTextArea commentsDisplayArea;

    JButton commentButton;
    JButton doneButton;
    shareInfo() throws IOException {
        try {
            
        BufferedReader reader = new BufferedReader(new FileReader("commentPage.txt"));
             // Create a panel for displaying comments
        JLabel commentsLabel = new JLabel("Comments:");
        commentsLabel.setForeground(Color.WHITE);
        commentsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 30));
                
        commentsDisplayArea = new JTextArea();
        commentsDisplayArea.setPreferredSize(new Dimension(730,1000));
        commentsDisplayArea.setEditable(false);
        commentsDisplayArea.setLineWrap(true);
        commentsDisplayArea.setWrapStyleWord(true);
        commentsDisplayArea.setOpaque(true);
        String line;
        while((line = reader.readLine())!= null){
            commentsDisplayArea.append(line +"\n");
        }
        
        JScrollPane scrollpane = new JScrollPane(commentsDisplayArea);
        scrollpane.setPreferredSize(new Dimension(750,350));
        
        JPanel readPanel = new JPanel(new FlowLayout(FlowLayout.LEADING));
        readPanel.setBackground(new Color(0, 100, 0));
        readPanel.setPreferredSize(new Dimension(750,400));
        readPanel.add(commentsLabel);
        readPanel.add(scrollpane );
        
        JLabel commentLabel = new JLabel("Write Here:");
        commentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        commentLabel.setForeground(Color.WHITE);

        commentTextArea = new JTextArea();
        commentTextArea.setPreferredSize(new Dimension(750,50));
        
        JPanel writePanel = new JPanel(new FlowLayout(FlowLayout.LEADING));
        writePanel.setBackground(new Color(0, 100, 0));
        writePanel.setPreferredSize(new Dimension(750,200));
        writePanel.add(commentLabel);   
        writePanel.add(new JScrollPane(commentTextArea));

        // Create a sub-panel for the buttons (Comment and Done)
        commentButton = new JButton("Comment");
        commentButton.setBackground(Color.white);
        commentButton.setPreferredSize(new Dimension(90,30)); 
        commentButton.addActionListener(this);
        
        doneButton = new JButton("Done");
        doneButton.setBackground(Color.white);
        doneButton.setPreferredSize(new Dimension(90,30));
        doneButton.addActionListener(this);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(new Color(0, 100, 0));
        buttonPanel.setPreferredSize(new Dimension(750,50));
        buttonPanel.add(commentButton);
        buttonPanel.add(doneButton);

        writePanel.add(buttonPanel, BorderLayout.SOUTH);
        this.setTitle("Comment Page");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setBackground(new Color(0, 100, 0)); 
        this.setLayout(new FlowLayout());
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0, 100, 0));
        this.add(readPanel);
        this.add(writePanel);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(shareInfo.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==commentButton){
           String comment = commentTextArea.getText();
                if (!comment.isEmpty()) {
                    commentsDisplayArea.append(WelcomePage.loginName + " : "+ comment + "\n");
                    commentTextArea.setText("");  
        }
    }
        if(e.getSource()==doneButton){
            this.dispose();
            new guestHomePage();
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("commentPage.txt"));
                    writer.append(commentsDisplayArea.getText());
                    writer.close();
                } catch (IOException ex) {
                  Logger.getLogger(editArticlePage.class.getName()).log(Level.SEVERE, null, ex);
                }
        }
        
    }
}
                


