package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.Box;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class LoginView extends View {
    private JPanel login_page;
    private JTextField email_field;
    private JPasswordField password_field;
    private JButton login_button;
    private JButton staff_login_button;

    // ------------------------------------------- VIEW-BASED FUNCTIONS -----------------------------------------------
    public LoginView(ViewDisplay view_display) {

        // INITIALIZATION
        super(view_display);
        this.login_page = new JPanel();
        this.login_page.setLayout(new BoxLayout(login_page, BoxLayout.Y_AXIS));


        
        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        JLabel header = new JLabel("LOGIN PAGE");
        header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));



        /* -------------------------------------------------- */
        /* ------------------ EMAIL SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel email_section = new JPanel();
        email_section.setLayout(new BoxLayout(email_section, BoxLayout.Y_AXIS));
        email_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        // 1. Header
        JLabel email_header = new JLabel("Email:");
        email_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        email_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 2. Field
        this.email_field = new JTextField(15);
        this.email_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.email_field.addActionListener(this);

        // 3. Final Assignment
        email_section.add(email_header);
        email_section.add(email_field);



        /* -------------------------------------------------- */
        /* ---------------- PASSWORD SECTION ---------------- */
        /* -------------------------------------------------- */
        JPanel password_section = new JPanel();
        password_section.setLayout(new BoxLayout(password_section, BoxLayout.Y_AXIS));
        password_section.setBorder(BorderFactory.createEmptyBorder(10, 35, 240, 100));

        // 1. Header
        JLabel password_header = new JLabel("Password:");
        password_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        password_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 2. Field
        this.password_field = new JPasswordField(15);
        this.password_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.password_field.addActionListener(this);

        // 3. Final Assignment
        password_section.add(password_header);
        password_section.add(password_field);



        /* -------------------------------------------------- */
        /* ------------------ LOGIN BUTTON ------------------ */
        /* -------------------------------------------------- */
        this.login_button = new JButton("LOGIN");
        this.login_button.addActionListener(this);

        this.staff_login_button = new JButton("STAFF LOGIN");
        this.staff_login_button.addActionListener(this);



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
    // ----------------------------------------------------------------------------------------------------------------


    // ----------------------------------------- LOGIN SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getLoginPage() {
        return this.login_page;
    }

    public void clearFields() {
        this.email_field.setText("");
        this.password_field.setText("");
    }
}
