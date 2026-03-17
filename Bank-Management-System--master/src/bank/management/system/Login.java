package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {

    JTextField cardTextField;
    JPasswordField pinTextField;
    JButton signIn, clear, signUp;

    Login() {

        setTitle("ATM Login");
        setLayout(null);

        getContentPane().setBackground(new Color(210,230,255));

        JLabel title = new JLabel("WELCOME TO ATM");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(new Color(40,40,40));
        title.setBounds(180,40,400,40);
        add(title);

        JLabel label2 = new JLabel("Card No:");
        label2.setFont(new Font("Raleway", Font.BOLD, 18));
        label2.setBounds(120,150,150,30);
        add(label2);

        cardTextField = new JTextField();
        cardTextField.setBounds(300,150,200,30);
        add(cardTextField);

        JLabel label3 = new JLabel("PIN:");
        label3.setFont(new Font("Raleway", Font.BOLD, 18));
        label3.setBounds(120,220,150,30);
        add(label3);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300,220,200,30);
        add(pinTextField);

        signIn = new JButton("SIGN IN");
        signIn.setBounds(300,300,100,30);
        signIn.setBackground(new Color(30,144,255));
        signIn.setForeground(Color.WHITE);
        signIn.addActionListener(this);
        add(signIn);

        clear = new JButton("CLEAR");
        clear.setBounds(420,300,100,30);
        clear.setBackground(Color.GRAY);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        signUp = new JButton("SIGN UP");
        signUp.setBounds(300,350,220,30);
        signUp.setBackground(new Color(30,144,255));
        signUp.setForeground(Color.WHITE);
        signUp.addActionListener(this);
        add(signUp);

        setSize(700,500);
        setLocation(350,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==signIn){

            try{

                Conn conn = new Conn();

                String card = cardTextField.getText();
                String pin = pinTextField.getText();

                String query = "select * from login where card_number='"+card+"' and pin='"+pin+"'";

                ResultSet rs = conn.statement.executeQuery(query);

                if(rs.next()){
                    setVisible(false);
                    new main_Class(pin);
                }
                else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }

        else if(e.getSource()==clear){

            cardTextField.setText("");
            pinTextField.setText("");
        }

        else if(e.getSource()==signUp){

            setVisible(false);
            new Signup();
        }
    }

    public static void main(String[] args) {

        new Login();

    }
}