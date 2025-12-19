import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

public class UpdateEmploye extends JFrame implements ActionListener {

    JButton Add, Remove;

    JTextField tfeduation, fName, tsalary,taddress,tPhone,tEmail,tDesignation,DOB;
   // JDateChooser dcdob;
    //JComboBox tEducation;
    JLabel iempID;
    String empid;
    JLabel nname, lbdob,Adhar,ltAdhar,empID,Dob,Email,Designation,Education,salary,address,ltName,FName,Phone;
    UpdateEmploye(String  empid){
        this.empid= empid;
        getContentPane().setBackground(Color.white);
        setLayout(null);

//        Random ran = new Random();
//        int number = ran.nextInt(999999);





            getContentPane().setBackground(Color.white);
            setLayout(null);

            JLabel heading = new JLabel("Update Employee Details");
            heading.setBounds(320,30,500,50);
            heading.setFont(new Font("SAN ",Font.BOLD,25));
            add(heading);

             nname= new JLabel("Name");
            nname.setBounds(50,150,150,30);
            add(nname);

             ltName = new JLabel();
            ltName.setBounds(200,150,150,30);
            add(ltName);

             FName= new JLabel("Father's Name");
            FName.setBounds(400,150,150,30);
            add(FName);

            fName = new JTextField();
            fName.setBounds(600,150,150,30);
            add(fName);




           Dob= new JLabel("Date Of Birth");
            Dob.setBounds(50,200,150,30);
            add(Dob);

        DOB = new JTextField();
        DOB.setBounds(200,200,150,30);
        add(DOB);

             lbdob = new JLabel();
            lbdob.setBounds(200, 200, 150,30);
            add(lbdob);

           salary= new JLabel("salary");
            salary.setBounds(400,200,150,30);
            add(salary);

            tsalary = new JTextField();
            tsalary.setBounds(600,200,150,30);
            add(tsalary);

             address= new JLabel("Address");
            address.setBounds(50,250,150,30);
            add(address);

            taddress = new JTextField();
            taddress.setBounds(200,250,150,30);
            add(taddress);

             Phone= new JLabel("Phone");
            Phone.setBounds(400,250,150,30);
            add(Phone);

            tPhone = new JTextField();
            tPhone.setBounds(600,250,150,30);
            add(tPhone);

             Email= new JLabel("Email");
            Email.setBounds(50,300,150,30);
            add(Email);

            tEmail = new JTextField();
            tEmail.setBounds(200,300,150,30);
            add(tEmail);

             Education= new JLabel("Highest Education");
            Education.setBounds(400,300,150,30);
            // Education.setFont(new Font("serif", Font.PLAIN,17));
            add(Education);

            tfeduation = new JTextField();
            tfeduation.setBounds(600,300,150,30);
            add(tfeduation);

           Adhar= new JLabel("Adhar");
            Adhar.setBounds(50,350,150,30);
            add(Adhar);

             ltAdhar = new JLabel();
            ltAdhar.setBounds(200,350,150,30);
            add(ltAdhar);


        tDesignation = new JTextField();
        tDesignation.setBounds(600,350,150,30);
        add(tDesignation);

           Designation= new JLabel("Designation");
            Designation.setBounds(400,350,150,30);
            add(Designation);



             empID = new JLabel("Employee ID");
            empID.setBounds(50,400,150,30);
            //empID.setFont(new Font("serif",Font.PLAIN,17));
            add(empID);

            iempID = new JLabel();
            iempID.setBounds(200,400,150,30);
            //iempID.setFont(new Font("serif",Font.PLAIN,17));
            add(iempID);

        try{
            Conn c= new Conn();
            String query = "select * from employe where empid = '"+empid+"'";
            //String query = "update employee set fname = '"+FName+"', salary = '"+salary+"', address = '"+address+"', phone = '"+Phone+"', email =  '"+Email+"', education = '"+Education+"', designation = '"+Designation+"' where empId = '"+empid+"'";
            ResultSet rs= c.s.executeQuery(query);
//            System.out.println("Designation from DB: " + rs.getString("designation")); // debug
//            tDesignation.setText(rs.getString("designation"));
            while(rs.next()){
                ltName.setText(rs.getString("nname"));
               // lblname.setText(rs.getString("name"));
                fName.setText(rs.getString("fname"));
                DOB.setText(rs.getString("dob"));
                taddress.setText(rs.getString("address"));
                tsalary.setText(rs.getString("salary"));
                tPhone.setText(rs.getString("phone"));
                tEmail.setText(rs.getString("email"));
                tfeduation.setText(rs.getString("education"));
                ltAdhar.setText(rs.getString("adhar"));
                //iempID.setText(rs.getString("designations"));
               // tDesignation.setText(rs.getString("empid"));
                iempID.setText(rs.getString("empid"));          // ✅ Employee ID
                tDesignation.setText(rs.getString("designations")); // ✅ Designation

            }
        }catch (Exception e)
        {
            e.printStackTrace();
        };



            Add = new JButton("Update Employee");
            Add.setBounds(250,550,150,40);
            Add.addActionListener(this);
            //image.add(add);
            //Add.setFont(new Font("serif", Font.PLAIN, 17));
            Add.setBackground(Color.BLACK);
            //Add.setForeground(Color.WHITE);
            add(Add);

            Remove = new JButton("Back");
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

               // String nname = tName.getText();
                String fname = fName.getText();
                //String dob =  ((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
                String salary = tsalary.getText();
                String address = taddress.getText();
                String email = tEmail.getText();
                String phone = tPhone.getText();
                //String eduaction = (String) tEducation.getSelectedItem();
                String eduaction = tfeduation.getText();
                //String adhar = tAdhar.getText();
                String designations = tDesignation.getText();
               // String empid = iempID.getText();

                try{
                    Conn conn = new Conn();
                    //String query = "update employee set fname = '"+FName+"', salary = '"+salary+"', address = '"+address+"', phone = '"+Phone+"', email =  '"+Email+"', education = '"+Education+"', designation = '"+Designation+"' where empId = '"+empid+"'";
                    //String query = "insert into employe values('"+nname+"', '"+fname+"','"+Dob+"','"+salary+"','"+address+"','"+email+"','"+phone+"','"+eduaction+"',' "+adhar+"', ' "+designations+"', ' "+empid+"' )";

                    String query = "UPDATE employe SET " +
                            "fname = '"+fname+"', " +
                            "salary = '"+salary+"', " +
                            "address = '"+address+"', " +
                            "phone = '"+phone+"', " +
                            "email = '"+email+"', " +
                            "education = '"+eduaction+"', " +
                            "designations = '"+designations+"' " +
                            "WHERE empid = '"+empid+"'";

                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Details updated successfully");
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
        new UpdateEmploye("");
    }
}
