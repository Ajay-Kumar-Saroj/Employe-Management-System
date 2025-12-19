import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import com.toedter.calendar.JCalendar;
import com.toedter.calendar.JDateChooser;
public class AddEmployee extends JFrame implements ActionListener {
Random ran = new Random();
int number = ran.nextInt(999999);

JTextField tName, fName, tsalary,taddress,tPhone,tEmail,tAdhar,tDesignation;
        JDateChooser dcdob;
    JComboBox tEducation;
    JLabel iempID;
    JButton Add, Remove;
    AddEmployee(){

        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("SAN ",Font.BOLD,25));
        add(heading);

        JLabel Name= new JLabel("Name");
        Name.setBounds(50,150,150,30);
        add(Name);

         tName = new JTextField();
        tName.setBounds(200,150,150,30);
        add(tName);

        JLabel FName= new JLabel("Father's Name");
        FName.setBounds(400,150,150,30);
        add(FName);

         fName = new JTextField();
        fName.setBounds(600,150,150,30);
        add(fName);

        JLabel Dob= new JLabel("Date of Birth");
        Dob.setBounds(50,200,150,30);
        add(Dob);

//         DOB = new JTextField();
//        DOB.setBounds(200,150,150,30);
//        add(DOB);

         dcdob = new JDateChooser();
        dcdob.setBounds(200, 200, 150,30);
            add(dcdob);

        JLabel salary= new JLabel("salary");
        salary.setBounds(400,200,150,30);
        add(salary);

         tsalary = new JTextField();
        tsalary.setBounds(600,200,150,30);
        add(tsalary);

        JLabel address= new JLabel("Address");
        address.setBounds(50,250,150,30);
        add(address);

         taddress = new JTextField();
        taddress.setBounds(200,250,150,30);
        add(taddress);

        JLabel Phone= new JLabel("Phone");
        Phone.setBounds(400,250,150,30);
        add(Phone);

         tPhone = new JTextField();
        tPhone.setBounds(600,250,150,30);
        add(tPhone);

        JLabel Email= new JLabel("Email");
        Email.setBounds(50,300,150,30);
        add(Email);

         tEmail = new JTextField();
        tEmail.setBounds(200,300,150,30);
        add(tEmail);

        JLabel Education= new JLabel("Highest Education");
        Education.setBounds(400,300,150,30);
       // Education.setFont(new Font("serif", Font.PLAIN,17));
        add(Education);
    String courses [] = {" ","Btech","MSC","BSC","MBA","Mtech","Commerce","NoN" };
         tEducation = new JComboBox(courses);
        tEducation.setBounds(600,300,150,30);
        add(tEducation);

        JLabel Adhar= new JLabel("Adhar");
        Adhar.setBounds(50,350,150,30);
        add(Adhar);

         tAdhar = new JTextField();
        tAdhar.setBounds(200,350,150,30);
        add(tAdhar);

        JLabel Designation= new JLabel("Designation");
        Designation.setBounds(400,350,150,30);
        add(Designation);

         tDesignation = new JTextField();
        tDesignation.setBounds(600,350,150,30);
        add(tDesignation);

        JLabel empID = new JLabel("Employee ID");
        empID.setBounds(50,400,150,30);
        //empID.setFont(new Font("serif",Font.PLAIN,17));
        add(empID);

         iempID = new JLabel(""+number);
        iempID.setBounds(200,400,150,30);
        //iempID.setFont(new Font("serif",Font.PLAIN,17));
        add(iempID);

        Add = new JButton("Add Employee");
        Add.setBounds(250,550,150,40);
       Add.addActionListener(this);
        //image.add(add);
        //Add.setFont(new Font("serif", Font.PLAIN, 17));
        Add.setBackground(Color.BLACK);
        //Add.setForeground(Color.WHITE);
        add(Add);

         Remove = new JButton("Remove");
        Remove.setBounds(450,550,150,40);
        Remove.addActionListener(this);
        Remove.setBackground(Color.BLACK);
        add(Remove);

        setSize(900,700);
        setLocation(300,50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == Add)
        {

        String nname = tName.getText();
        String fname = fName.getText();
        String dob =  ((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
        String salary = tsalary.getText();
        String address = taddress.getText();
        String email = tEmail.getText();
        String phone = tPhone.getText();
        String eduaction = (String) tEducation.getSelectedItem();
        String adhar = tAdhar.getText();
        String designations = tDesignation.getText();
        String empid = iempID.getText();

        try{
            Conn conn = new Conn();
            String query = "insert into employe values('"+nname+"', '"+fname+"','"+dob+"','"+salary+"','"+address+"','"+email+"','"+phone+"','"+eduaction+"',' "+adhar+"', ' "+designations+"', ' "+empid+"' )";
            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Details added successfully");
            setVisible(false);
            new Home();
        }catch (Exception e)
        {
            e.printStackTrace();

        }

        }
        else{
            //JOptionPane.showMessageDialog(null,"Details added mp successfully");
            setVisible(false);
            new Home();
        }
    }
    public static void main(String[] args) {
       new AddEmployee();

    }
}
