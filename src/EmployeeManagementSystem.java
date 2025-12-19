import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class EmployeeManagementSystem extends JFrame implements ActionListener {

     EmployeeManagementSystem() {
         getContentPane().setBackground(Color.white);
         setLayout(null);
         JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
         heading.setBounds(20,30,1400,60);
         heading.setFont(new Font("serif", Font.PLAIN,70));
         heading.setForeground(Color.red);
         add(heading);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1100,600, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);

        image.setBounds(70,100,1100,500);
         add(image);
JButton clickhere = new JButton("Click here to Continue");
clickhere.setBounds(400,400,300,70);

clickhere.setBackground(Color.black);
//clickhere.setForeground(Color.white);
         clickhere.addActionListener(this);
         image.add(clickhere);
        setSize(1250,650);
        setLocation(200,50);
        setVisible(true);
         while (true) {
             heading.setVisible(false);
             try {
                 Thread.sleep(500);
             } catch (Exception e) {}

             heading.setVisible(true);
             try {
                 Thread.sleep(500);
             } catch (Exception e) {}
         }
    }
    public void actionPerformed(ActionEvent ae){
         setVisible(false);
         new Login();
    }
    public static void main(String[] args) {

      new EmployeeManagementSystem();



        }
    }
