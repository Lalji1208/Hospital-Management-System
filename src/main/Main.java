package main;

import database.DatabaseConnection;
import ui.LoginForm;

public class Main {

    public static void main(String[] args) {

    	DatabaseConnection.getConnection();
        new LoginForm();

    }
}