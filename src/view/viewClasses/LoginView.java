package view.viewClasses;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JTextField;

import view.ViewDisplay;

import javax.swing.JPasswordField;
import javax.swing.Box;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class LoginView extends View {
    private JPanel login_page;
    private JButton login_button;

    public LoginView(ViewDisplay view_display) {
        super(view_display);
        this.login_page = new JPanel();
        login_page.setLayout(new BoxLayout(login_page, BoxLayout.Y_AXIS));


        
        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        JLabel header = new JLabel("LOGIN PAGE");
        header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));



        /* -------------------------------------------------- */
        /* ---------------- USERNAME SECTION ---------------- */
        /* -------------------------------------------------- */
        JPanel username_section = new JPanel();
        username_section.setLayout(new BoxLayout(username_section, BoxLayout.Y_AXIS));
        username_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        // 1. Header
        JLabel username_header = new JLabel("Username:");
        username_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        username_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 2. Field
        JTextField username_field = new JTextField(15);
        username_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        username_field.addActionListener(this);

        // 3. Final Assignment
        username_section.add(username_header);
        username_section.add(username_field);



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
        JPasswordField password_field = new JPasswordField(15);
        password_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        password_field.addActionListener(this);

        // 3. Final Assignment
        password_section.add(password_header);
        password_section.add(password_field);



        /* -------------------------------------------------- */
        /* ------------------ LOGIN BUTTON ------------------ */
        /* -------------------------------------------------- */
        this.login_button = new JButton("LOGIN");
        this.login_button.addActionListener(this);



        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        login_page.add(header);
        login_page.add(Box.createVerticalStrut(30));
        login_page.add(username_section);
        login_page.add(password_section);
        login_page.add(login_button);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login_button) {
            super.sendTransition("Home Page");
        }
    }



    public JPanel getLoginPage() {
        return this.login_page;
    }

    public JButton getLoginButton() {
        return this.login_button;
    }
}
