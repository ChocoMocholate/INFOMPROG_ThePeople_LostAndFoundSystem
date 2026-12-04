package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;

// JAVA SWING
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;

// JAVA AWT
import java.awt.Component;
import java.awt.Font;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class UserHomeView extends View {
    private JLabel header;
    private JLabel instructions;

    private JPanel home_page;
    private JPanel button_section;
    private JButton user_ticket_list_button;
    private JButton announcement_list_button;
    private JButton logout_button;

    public UserHomeView(ViewDisplay view_display) {
        super(view_display, true);
    }


    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == logout_button) {
            super.sendTransition("Login Page");
        }
        else if (source == user_ticket_list_button) {
            super.sendTransition("User Ticket List Page");
        }
        else if (source == announcement_list_button) {
            super.sendTransition("Announcement List Page");
        }
    }

    protected void setUpLabels() {
        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        this.header = new JLabel("Welcome to the Lost and Found System!", SwingConstants.CENTER);
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 0));


        /* -------------------------------------------------- */
        /* ------------------ INSTRUCTIONS ------------------ */
        /* -------------------------------------------------- */
        this.instructions = new JLabel("Please choose one of the following options: ", SwingConstants.LEFT);
        this.instructions.setFont(new Font("Sans Serif", Font.ITALIC, 20));
        this.instructions.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.instructions.setBorder(BorderFactory.createEmptyBorder(15, 50, 0, 0));
    }
    
    protected void setUpButtons() {
        this.button_section = new JPanel();
        this.button_section.setLayout(new BoxLayout(button_section, BoxLayout.Y_AXIS));
        this.button_section.setBorder(BorderFactory.createEmptyBorder(25, 70, 0, 0));

        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.Y_AXIS));
        button_section.setBorder(BorderFactory.createEmptyBorder(25, 70, 0, 0));

        this.user_ticket_list_button = new JButton("View Your Ticket List");
        super.setButtonFunction(user_ticket_list_button);
        this.user_ticket_list_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.user_ticket_list_button.setHorizontalAlignment(SwingConstants.CENTER);


        this.announcement_list_button = new JButton("View Announcements");
        super.setButtonFunction(announcement_list_button);
        this.announcement_list_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.announcement_list_button.setHorizontalAlignment(SwingConstants.CENTER);


        this.logout_button = new JButton("Log Out");
        super.setButtonFunction(logout_button);
        this.logout_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.logout_button.setHorizontalAlignment(SwingConstants.CENTER);


        this.button_section.add(user_ticket_list_button);
        this.button_section.add(Box.createVerticalStrut(25));
        this.button_section.add(announcement_list_button);
        this.button_section.add(Box.createVerticalStrut(25));
        this.button_section.add(logout_button);
    }

    protected void setUpPage() {
        this.home_page = new JPanel();
        home_page.setLayout(new BoxLayout(home_page, BoxLayout.Y_AXIS));

        home_page.add(this.header);
        home_page.add(Box.createVerticalStrut(20));
        home_page.add(instructions);
        home_page.add(Box.createVerticalStrut(10));
        home_page.add(button_section);
    }





    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getHomePage() {
        return this.home_page;
    }
}
