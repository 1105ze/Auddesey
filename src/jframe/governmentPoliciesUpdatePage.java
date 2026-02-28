/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author User
 */
public class governmentPoliciesUpdatePage extends JFrame implements ActionListener{
    
    JButton closeButton;
    
    governmentPoliciesUpdatePage(){
        try (BufferedReader reader = new BufferedReader(new FileReader("GovernmentPoliciesUpdate.txt"))) {
                
            ImageIcon image = new ImageIcon("background1.jpg");
            JLabel welcomeLabel = new JLabel();
            welcomeLabel.setIcon(image);
            welcomeLabel.setVisible(true);
            welcomeLabel.setIconTextGap(-105);    
            welcomeLabel.setHorizontalTextPosition(JLabel.CENTER);
            welcomeLabel.setVerticalTextPosition(JLabel.TOP);
            welcomeLabel.setBounds(0,0,800,600);
            
            
            JLabel titleLabel = new JLabel("Laws And Policies");  
            titleLabel.setForeground(Color.white);
            titleLabel.setFont(new Font("MV Boli",Font.PLAIN,40) );
            titleLabel.setBounds(230, 30, 900, 50);

            JTextArea wrapArea = new JTextArea();
            wrapArea.setLineWrap(true);
            wrapArea.setWrapStyleWord(true);
            wrapArea.setEditable(false);
            wrapArea.setBounds(10, 10, 200, 100);

            JScrollPane pane = new JScrollPane(wrapArea); 
            pane.setBounds(50,100,680,400);          

            // Add wrapArea to JScrollPane
            
            JScrollBar verticalScrollBar = pane.getVerticalScrollBar();
        
            closeButton = new JButton("Back");
            closeButton.setBackground(Color.white);
            closeButton.setBounds(330,520,100,20);
            closeButton.addActionListener(this);
            //closeButton.setPreferredSize(new Dimension(50,20));
            String line =" ";
            while ((line = reader.readLine()) != null){
            wrapArea.append(line);
            wrapArea.append("\n"); // Add a newline between lines
            } 

            // Use BorderLayout for better placement
            this.setTitle("Laws And Policies");
            this.setLayout(null);
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.add(titleLabel);
            this.setSize(800, 600);
            this.setLocationRelativeTo(null);
            this.add(closeButton);
            this.add(pane);
            this.add(welcomeLabel);
            this.setVisible(true);
            } catch (IOException e) {
            e.printStackTrace();
            }
      }
   
    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==closeButton){
           this.dispose();
           new guestHomePage();
       }
    }
    
}
