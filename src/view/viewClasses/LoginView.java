package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.TextFields;
import view.viewClasses.viewComponents.TextFieldComponent;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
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
    private JButton login_button;
    private JButton staff_login_button;

    private TextFieldComponent email;
    private TextFieldComponent password;

    // ------------------------------------------- CONSTRUCTOR -----------------------------------------------
    public LoginView(ViewDisplay view_display) {

        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT CALLING
        setUpLabels();
        setUpButtons();
        setUpTextFields();
        setUpPage();
        
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        // LOGIN_BUTTON -> HOME_PAGE
        if (ae.getSource() == login_button) {
            super.sendTransition("User Home Page");
            this.clearFields(); // CLEAR USERNAME AND EMAIL AFTER LOGGING IN
        }

        if (ae.getSource() == staff_login_button) {
            super.sendTransition("Staff Home Page");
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
        this.login_button = new JButton("LOGIN");
        this.login_button.addActionListener(this);

        this.staff_login_button = new JButton("STAFF LOGIN");
        this.staff_login_button.addActionListener(this);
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


        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        login_page.add(header);
        login_page.add(Box.createVerticalStrut(30));
        login_page.add(email_section);
        login_page.add(password_section);
        login_page.add(login_button);
        login_page.add(staff_login_button);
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
