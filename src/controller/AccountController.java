package controller;
import javax.swing.*;
import java.awt.Font;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.SQLException;

// IMPROT MODEL AND VIEW
import model.AccountModel;
import model.UserModel;
import model.StaffModel;

import model.AccountDataAccess;
import view.ViewDisplay;
import view.viewClasses.LoginView;

public class AccountController {
    private final LoginView theView;
    private final AccountDataAccess accountDataAccess;
    private final ViewDisplay viewDisplay;

    public AccountController(LoginView theView, AccountDataAccess accountDataAccess, ViewDisplay viewDisplay){
        this.theView = theView;
        this.accountDataAccess = accountDataAccess;
        this.viewDisplay = viewDisplay;

        this.theView.addLoginListener(new LoginActionListener());
        // this.theView.addTicketHandler(new TicketListener());

    }

    class LoginActionListener implements ActionListener{
        @Override 

        public void actionPerformed(ActionEvent e){
            String email = theView.getEmailInput();
            String password = new String(theView.getPasswordInput());

            // Check if either field is empty before querying the database
            if (email.isEmpty() || password.isEmpty()) {
                theView.displayError("Email or Password Field Empty.");
                return; // Stop execution here so we don't waste a database call
            }


            try {
                boolean isVerified = accountDataAccess.verifyLogin(password, email);

                if (isVerified){
                    theView.clearFields();
                    viewDisplay.detectTransition("Home Page");
                } else {
                    System.out.println("Incorrect Email or Password Entered."); // Error message
                }

            }

            catch(SQLException | ClassNotFoundException ex){
                ex.printStackTrace();
                System.out.println("Database connection error.");
            }
        }

    }

}
