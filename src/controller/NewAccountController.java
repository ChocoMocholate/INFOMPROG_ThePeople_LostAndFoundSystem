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
import model.AccountModel;
import view.ViewDisplay;

public class NewAccountController {
    private static final AccountDataAccess access_point = new AccountDataAccess();

    public UserModel verifyLogin(ViewDisplay view_display, String email, int key) {
        access_point.verifyLogin(key, email);
        return null; // RETURN THE PROVIDED ACCOUNT
    }

    public StaffModel verifyLogin(ViewDisplay view_display, String email, String key) {
        access_point.verifyLogin(key, email);
        return null;  // RETURN THE PROVIDED ACCOUNT
    }

    // USER INSERTION
    public void insertNewAccountUser(String name, String email, String account_ID, String phone_number, String profession) 
    {
        UserModel new_user = new UserModel(profession, name, email, account_ID, phone_number);
        access_point.inputNewAccount(new_user, "system_user", null);
    }

    // STAFF INSERTION
    public void insertNewAccountStaff(String name, String email, String account_ID, String phone_number, String password) {
        StaffModel new_user = new StaffModel(name, email, account_ID, phone_number);
        access_point.inputNewAccount(new_user, "system_staff", password);
    }
    
}
