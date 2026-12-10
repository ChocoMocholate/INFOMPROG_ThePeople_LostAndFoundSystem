package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.TextFields;
import view.viewClasses.viewComponents.TextFieldComponent;

// JAVA CONTROLLER
import controller.AccountController;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class LoginView extends View implements TextFields {

    private JLabel header;

    private JPanel login_page;
    private JButton user_login_button;
    private JButton staff_login_button;

    private JButton user_sign_in_button;
    private JButton staff_sign_in_button;

    private TextFieldComponent email;
    private TextFieldComponent password;

    private AccountController account_controller;

    // ------------------------------------------- CONSTRUCTOR -----------------------------------------------
    public LoginView(ViewDisplay view_display) {

        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT CALLING
        setUpLabels();
        setUpButtons();
        setUpTextFields();
        setUpPage();

        this.account_controller = view_display.getAccountController();
        
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        // LOGIN_BUTTON -> HOME_PAGE
        Object source = ae.getSource();

        if (source == user_login_button) {
            // GET TEXT FROM THE EMAIL FIELD
            String input_email = this.email.getTextInField();
            // GET KEY FROM THE PASSWORD FIELD
            int input_key = Integer.parseInt(this.password.getTextInField());

            // CALL ACCOUNT CONTROLLER TO VERIFY LOGIN AND PASS INTO USER OF VIEW DISPLAY
            view_display.setUser(account_controller.verifyLogin(input_email, input_key));

            // IF SUCCESSFUL, MOVE TO HOME PAGE
            if (view_display.getAccount() != null) {
                super.sendTransition("User Home Page");
                this.clearFields(); // CLEAR USERNAME AND EMAIL AFTER LOGGING IN
            }
            else {
                JOptionPane.showMessageDialog(this.login_page, "There was an error with logging in.", "Unable to Log In", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (source == staff_login_button) {
            // GET TEXT FROM THE EMAIL FIELD
            String input_email = this.email.getTextInField();
            // GET KEY FROM THE PASSWORD FIELD
            String input_key = this.password.getTextInField();
            
            // CALL ACCOUNT CONTROLLER TO VERIFY LOGIN AND PASS INTO USER OF VIEW DISPLAY
            view_display.setUser(account_controller.verifyLogin(view_display, input_email, input_key));
           
            if (view_display.getAccount() != null) {
                super.sendTransition("Staff Home Page");
                this.clearFields();// CLEAR USERNAME AND EMAIL AFTER LOGGING IN
            }
        }
        else if (source == user_sign_in_button) { // SIGN IN PAGE OF USER
            super.sendTransition("User Sign In Page");
            this.clearFields();// CLEAR USERNAME AND EMAIL AFTER LOGGING IN
        }
        else if (source == staff_sign_in_button) { // SIGN IN PAGE OF STAFF
            super.sendTransition("Staff Sign In Page");
            this.clearFields();// CLEAR USERNAME AND EMAIL AFTER LOGGING IN
        }

        // TASK: Have login_button check first if email_verified and key_verified
    }

    protected void setUpLabels() {
        this.header = new JLabel("LOGIN PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));
    }

    protected void setUpButtons() {
        this.user_login_button = new JButton("USER LOGIN");
        this.user_login_button.addActionListener(this);

        this.staff_login_button = new JButton("STAFF LOGIN");
        this.staff_login_button.addActionListener(this);

        this.user_sign_in_button = new JButton("USER SIGN IN");
        this.user_sign_in_button.addActionListener(this);

        this.staff_sign_in_button = new JButton("STAFF SING IN");
        this.staff_sign_in_button.addActionListener(this);
    }

    public void setUpTextFields() {
        this.email = new TextFieldComponent("Email:", 15, TextFieldComponent.Type.NORMAL);
        this.email.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.email.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.email.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.email.attachActionListener(this);

        this.password = new TextFieldComponent("Password:", 15, TextFieldComponent.Type.PASSWORD);
        this.password.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.password.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.password.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.password.attachActionListener(this);
    }

    protected void setUpPage() {
        this.login_page = new JPanel();
        this.login_page.setLayout(new BoxLayout(login_page, BoxLayout.Y_AXIS));

        /* -------------------------------------------------- */
        /* ------------------ EMAIL SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel email_section = new JPanel();
        email_section.setLayout(new BoxLayout(email_section, BoxLayout.Y_AXIS));
        email_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        email_section.add(this.email.getHeader());
        email_section.add(this.email.getField());


        /* -------------------------------------------------- */
        /* ---------------- PASSWORD SECTION ---------------- */
        /* -------------------------------------------------- */
        JPanel password_section = new JPanel();
        password_section.setLayout(new BoxLayout(password_section, BoxLayout.Y_AXIS));
        password_section.setBorder(BorderFactory.createEmptyBorder(10, 35, 240, 100));

        password_section.add(this.password.getHeader());
        password_section.add(this.password.getField());

        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        button_section.add(user_login_button);
        button_section.add(staff_login_button);
        button_section.add(user_sign_in_button);
        button_section.add(staff_sign_in_button);

        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        login_page.add(header);
        login_page.add(Box.createVerticalStrut(30));
        login_page.add(email_section);
        login_page.add(password_section);
        login_page.add(button_section);
    }

    public void clearFields() {
        this.email.resetField();
        this.password.resetField();
    }
    // ----------------------------------------------------------------------------------------------------------------




    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getLoginPage() {
        return this.login_page;
    }
}
