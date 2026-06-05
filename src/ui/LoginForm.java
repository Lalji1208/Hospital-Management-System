package ui;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private JButton btnLogin;
    private JButton btnExit;

    public LoginForm() {

        setTitle("Hospital Management System - Login");
        setSize(450,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,2,10,10));

        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnLogin = new JButton("Login");
        btnExit = new JButton("Exit");

        panel.add(btnLogin);
        panel.add(btnExit);

        add(panel);

        btnLogin.addActionListener(e -> login());

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void login() {

        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());

        if(username.equals("admin")
                && password.equals("admin123")) {

            JOptionPane.showMessageDialog(this,
                    "Login Successful");

            dispose();

            new Dashboard();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password");
        }
    }
}