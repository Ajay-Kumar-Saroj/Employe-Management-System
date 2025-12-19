import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.EventListener;

public class ViewEmployee extends JFrame implements ActionListener {
JTable table;
Choice cemployeID;

JButton search,print,update,back;
public ViewEmployee(){

    table = new JTable();

    try{
        Conn c = new Conn();
        ResultSet rs = c.s.executeQuery("select *from employe");
        table.setModel(DbUtils.resultSetToTableModel(rs));// resultset ke andar data push krega
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);
    }catch (Exception e){
    e.printStackTrace();
    };


   getContentPane().setBackground(Color.white);
   setLayout(null);
    setSize(900,700);
JLabel searchbar = new JLabel("Search by Employe");

searchbar.setBounds(20,20,150,20);
add(searchbar);
 cemployeID = new Choice();
 cemployeID.setBounds(180,20,150,20);
 add(cemployeID);

 search = new JButton("Search");
 search.setBounds(20,70,80,20);
 search.addActionListener(this);
 add(search);

 print = new JButton("Print");
 print.setBounds(120,70,80,20);
 print.addActionListener(this);
 add(print);

 update = new JButton("Update");
 update.setBounds(220,70,80,20);
 update.addActionListener(this);
 add(update);

   back= new JButton("Back");
    back.setBounds(320,70,80,20);
    back.addActionListener(this);
    add(back);




 try{
     Conn c= new Conn();
     ResultSet rs = c.s.executeQuery("select *from employe");
     while(rs.next()){
         cemployeID.add(rs.getString("empid"));
     }

 }catch (Exception e)
 {
     e.printStackTrace();
 }

    setLocation(300,100);
    setVisible(true);
}
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==search)
        {
        String query = "select * from employe where empid = '"+cemployeID.getSelectedItem()+"'";//make query

        try{                                                //hit on db
            Conn c= new Conn();
            ResultSet rs = c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }
        catch (Exception e){
            e.printStackTrace();
        };

        }
        else if(ae.getSource()==print){

            try{
                table.print();
            }catch (Exception e){
                e.printStackTrace();
            };

        }
        else if(ae.getSource()==update){
        setVisible(false);
        new UpdateEmploye(cemployeID.getSelectedItem());
        }
        else {
            setVisible(false);
            new Home();
        }
    }
    public static void main(String[] args) {
        new ViewEmployee();
    }
}
