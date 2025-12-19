import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class Login extends JFrame implements  ActionListener {
JTextField tusername, tpassword;
    Login()
    {
        getContentPane().setBackground(Color.white);
        setLayout(null);
        JLabel username = new JLabel("username");
        username.setBounds(40,20,100,30);
        add(username);

         tusername = new JTextField();
        tusername.setBounds(150,20,150,30);
        add(tusername);

        JLabel password = new JLabel("password");
        password.setBounds(40,70,100,30);
        add(password);

        tpassword = new JTextField();
        tpassword.setBounds(150,70,150,30);
        add(tpassword);

         JButton login = new JButton("Login");
         login.setBounds(150,140,150,30);
         login.addActionListener(this);
         add(login);

         ImageIcon l2 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
         Image l3 = l2.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
         ImageIcon i4 = new ImageIcon(l3);
         JLabel image = new JLabel(i4);
         image.setBounds(350,0,200,200);
         add(image);

        setSize(600,300);
        setLocation(450,200);
        setVisible(true);
    }
public void actionPerformed(ActionEvent ae)
{


    try{
        String username = tusername.getText();
        String password = tpassword.getText();
        Conn c= new Conn();
        String query = "Select * from login where username = '"+username+"' and password = '"+password+"' ";
       ResultSet rs = c.s.executeQuery(query);
       if (rs.next()){
           setVisible(false);
          new Home();
       }
       else {
           JOptionPane.showMessageDialog(null,"Invalid username or password ");
           setVisible(false);
       }
        //s = c.createStatement();
    }catch (Exception e){
        e.printStackTrace();
    }
}


    public static void main(String[] args) {
        new Login();
    }
}
