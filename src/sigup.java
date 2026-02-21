

import  javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class sigup extends JFrame{
    JTextField l2t,l3t,l4t;


    public sigup(){
        setTitle("marks");
        setSize(500,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //setLayout(null);
        setLocationRelativeTo(null);

        JPanel mainpanel = new JPanel();
        mainpanel.setLayout(new BorderLayout());
        mainpanel.setBackground(Color.GRAY);
        mainpanel.setBorder(new EmptyBorder(20,20,20,20));
        add(mainpanel);

        JLabel l1 = new JLabel("This is the sign up page",JLabel.CENTER);
        l1.setForeground(new Color(50,50,120));
        l1.setBorder(new EmptyBorder(10,0,20,0));

        //l1.setLocation(100, 10);
        //l1.setSize(250, 20);
        l1.setFont(new Font("Arial", Font.BOLD, 15));
        //l1.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainpanel.add(l1,BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new TitledBorder(
                new LineBorder(Color.GRAY, 2),
                "Enter Details",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                Color.DARK_GRAY));

        mainpanel.add(formPanel, BorderLayout.CENTER);


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Student ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);

        gbc.gridx = 1;
        l2t = new JTextField(15);
        l2t.setBorder(new LineBorder(Color.GRAY, 1, true));
        formPanel.add(l2t, gbc);

        // Student Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Student Name:"), gbc);


        gbc.gridx = 1;
        l3t = new JTextField(15);
        l3t.setBorder(new LineBorder(Color.GRAY, 1, true));
        formPanel.add(l3t, gbc);

        //student email
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Student Email:"),gbc);

        gbc.gridx = 1;
        l4t =  new JTextField(15);
        l4t.setBorder(new LineBorder(Color.GRAY,1,true));
        formPanel.add(l4t,gbc);



        // Save Button
        JButton saveBtn = new JButton("Save");
        saveBtn.setFont(new Font("Arial", Font.BOLD, 16));
        saveBtn.setBackground(new Color(70, 130, 180));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setBorder(new LineBorder(new Color(100, 90, 140), 2, true));


        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(saveBtn, gbc);

        saveBtn.addActionListener(e->{
            user();
        });




        /*JLabel l2 = new JLabel("Student ID");
        l2.setLocation(50, 60);
        l2.setSize(100, 20);
        l2.setFont(new Font("Arial", Font.BOLD, 15));
        l2.setAlignmentX(Component.LEFT_ALIGNMENT);

        add(l2);


        l2t = new JTextField();
        l2t.setLocation(200,60);
        l2t.setSize(200,20);

        add(l2t);

        JLabel l3 = new JLabel("Student Name");
        l3.setLocation(50,100);
        l3.setSize(150,20);
        l3.setFont(new Font("Arial",Font.BOLD,15));
        l3.setAlignmentX(Component.LEFT_ALIGNMENT);

        add(l3);

        l3t = new JTextField();
        l3t.setLocation(200,100);
        l3t.setSize(200,20);
        l3t.setFont(new Font("Arial",Font.BOLD,15));

        add(l3t);
/*
        JButton l4 = new JButton("Save");
        l4.setLocation(250,200);
        l4.setAlignmentX(Component.CENTER_ALIGNMENT);
        l4.setFont(new Font("Arial",Font.BOLD,20));
        l4.setBackground(Color.GRAY);
        l4.setSize(180,30);

        add(l4);

        l4.addActionListener(event->{
            user();

        });

         */








    }

    private void user(){
        String Id = new String(l2t.getText().trim());
        String Name = l3t.getText().trim();
        String Email = l4t.getText().trim();

        if(l2t.getText().trim().isEmpty() || l3t.getText().trim().isEmpty() ||l4t.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"All fields must be filled");
            return;

        }

        try{
            Connection con = DBConnection.getConnection();

            if(con == null){
                JOptionPane.showMessageDialog(this,"Database is failed");
                return;

            }
            String sql = "INSERT INTO j_user(Id,Name,Email) VALUES (?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1,Id);
            pst.setString(2,Name);
            pst.setString(3,Email);

            pst.executeUpdate();

            con.close();

            JOptionPane.showMessageDialog(this,"Saved successfully");




        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,ex.getMessage());

        }
    }

}
