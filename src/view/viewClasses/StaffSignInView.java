package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.TextFields;
import view.viewClasses.viewComponents.TextFieldComponent;

// JAVA CONTROLLER
import controller.AccountController;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;

// JAVA EVENT
import java.awt.event.ActionEvent;

// JAVA OTHERS
/*
import java.util.ArrayList;
import java.util.List;
*/

public class StaffSignInView extends View implements TextFields {
    private JLabel header;
    private JLabel instructions;

    private JPanel user_sign_in_page;
    private JButton sign_in_button;
    private JButton return_button;

    private TextFieldComponent name;
    private TextFieldComponent email;
    private TextFieldComponent ID;
    private TextFieldComponent phone_number;
    private TextFieldComponent password;

    private AccountController account_controller;

    // ------------------------------------------- CONSTRUCTOR -----------------------------------------------
    public StaffSignInView(ViewDisplay view_display) {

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
        Object source = ae.getSource();

        if (source == sign_in_button) {
            // RUN SIGN IN PROCESS; signIn() returns boolean if successful
            boolean is_successful = signIn();

            if (is_successful) {
                super.sendTransition("User Home Page");
            }
    }
        else if (source == return_button) {
            super.sendTransition("Login Page");
            this.clearFields();
        }

    }

    protected void setUpLabels() {
        this.header = new JLabel("USER SIGN IN PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        /* -------------------------------------------------- */
        /* ------------------ INSTRUCTIONS ------------------ */
        /* -------------------------------------------------- */
        this.instructions = new JLabel("Please fill up the form to apply for a ticket: ", SwingConstants.LEFT);
        this.instructions.setFont(new Font("Sans Serif", Font.ITALIC, 20));
        this.instructions.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.instructions.setBorder(BorderFactory.createEmptyBorder(15, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.sign_in_button = new JButton("Sign in");
        this.sign_in_button.addActionListener(this);

        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
    }

    public void setUpTextFields() {
        this.name = new TextFieldComponent("Name:", 15, TextFieldComponent.Type.NORMAL);
        this.name.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.name.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.name.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.name.attachActionListener(this);

        this.email = new TextFieldComponent("Email:", 15, TextFieldComponent.Type.NORMAL);
        this.email.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.email.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.email.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.email.attachActionListener(this);

        this.ID = new TextFieldComponent("ID:", 15, TextFieldComponent.Type.PASSWORD);
        this.ID.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.ID.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.ID.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.ID.attachActionListener(this);

        this.phone_number = new TextFieldComponent("Phone Number:", 15, TextFieldComponent.Type.PASSWORD);
        this.phone_number.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.phone_number.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.phone_number.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.phone_number.attachActionListener(this);

        this.password = new TextFieldComponent("Password:", 15, TextFieldComponent.Type.PASSWORD);
        this.password.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.password.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);
        this.password.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.password.attachActionListener(this);
    }

    protected void setUpPage() {
        this.user_sign_in_page = new JPanel();
        this.user_sign_in_page.setLayout(new BoxLayout(user_sign_in_page, BoxLayout.Y_AXIS));

        JPanel details_section = new JPanel();
        details_section.setLayout(new BoxLayout(details_section, BoxLayout.Y_AXIS));
        details_section.setBorder(BorderFactory.createEmptyBorder(0, 55, 30, 100));


        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        details_section.add(this.name.getHeader());
        details_section.add(this.name.getField());

        details_section.add(this.email.getHeader());
        details_section.add(this.email.getField());

        details_section.add(this.ID.getHeader());
        details_section.add(this.ID.getField());

        details_section.add(this.phone_number.getHeader());
        details_section.add(this.phone_number.getField());

        details_section.add(this.password.getHeader());
        details_section.add(this.password.getField());


        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        button_section.add(sign_in_button);
        button_section.add(return_button);

        this.user_sign_in_page.add(header);
        this.user_sign_in_page.add(instructions);
        this.user_sign_in_page.add(details_section);
        this.user_sign_in_page.add(button_section);

    }
        

    public void clearFields() {
        this.name.resetField();
        this.email.resetField();
        this.ID.resetField();
        this.phone_number.resetField();
        this.password.resetField();
    }
    // ----------------------------------------------------------------------------------------------------------------




    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getSignInPage() {
        return this.user_sign_in_page;
    }

    public boolean signIn() {
        // SET DEFAULT SUCCESS TO TRUE
        boolean is_successful = true;

        // GET INPUTS IN EACH FIELD
        try {
            String[] inputs = {
                this.name.getTextInField(),
                this.email.getTextInField(),
                this.ID.getTextInField(),
                this.phone_number.getTextInField(),
                this.password.getTextInField()
            };

            // FOR EACH INPUT, CHECK IF THERE IS AN EMPTY FIELD
            for (int i = 0; i < inputs.length; i++) {
                if (inputs[i] == "") {
                    throw new Exception("Error: Found empty text field.");
                }
            }

            account_controller.insertNewAccountStaff(inputs[0], inputs[1], inputs[2], inputs[3], inputs[4]);
        }
        catch (Exception e) {
            System.out.println(e.getStackTrace());
            JOptionPane.showMessageDialog(this.user_sign_in_page, "There was an error with signing in.", "Unable to Sign In", JOptionPane.ERROR_MESSAGE);
            is_successful = false;
        }
        finally {
            this.clearFields();// CLEAR USERNAME AND EMAIL AFTER LOGGING IN
        }

        return is_successful;
    }
}
