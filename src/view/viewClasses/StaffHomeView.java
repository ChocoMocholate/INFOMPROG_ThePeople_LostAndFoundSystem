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

public class StaffHomeView extends View {
    private JLabel header;
    private JLabel instructions;

    private JPanel home_page;
    private JButton staff_ticket_list_button;
    // private JButton schedule_list_button;
    private JButton item_list_button;
    private JButton logout_button;

    public StaffHomeView(ViewDisplay view_display) {
        super(view_display, true);
    }



    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == logout_button) {
            super.sendTransition("Login Page");
        }
        else if (source == staff_ticket_list_button) {
            super.sendTransition("Ticket List Page");
        }
        else if (source == item_list_button) {
            super.sendTransition("Item List Page");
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
        this.staff_ticket_list_button = new JButton("Tickets List");
        this.staff_ticket_list_button.addActionListener(this);
        this.staff_ticket_list_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.staff_ticket_list_button.setHorizontalAlignment(SwingConstants.CENTER);

        /* 
        this.schedule_list_button = new JButton("Schedules List");
        this.schedule_list_button.addActionListener(this);
        this.schedule_list_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.schedule_list_button.setHorizontalAlignment(SwingConstants.CENTER);
        */


        this.item_list_button = new JButton("Item list");
        this.item_list_button.addActionListener(this);
        this.item_list_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_list_button.setHorizontalAlignment(SwingConstants.CENTER);


        this.logout_button = new JButton("Log Out");
        this.logout_button.addActionListener(this);
        this.logout_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.logout_button.setHorizontalAlignment(SwingConstants.CENTER);
    }

    protected void setUpPage() {
        this.home_page = new JPanel();
        this.home_page.setLayout(new BoxLayout(home_page, BoxLayout.Y_AXIS));

        /* -------------------------------------------------- */
        /* ----------------- BUTTON SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.Y_AXIS));
        button_section.setBorder(BorderFactory.createEmptyBorder(25, 70, 0, 0));

        button_section.add(staff_ticket_list_button);
        button_section.add(Box.createVerticalStrut(25));
        // button_section.add(schedule_list_button);
        // button_section.add(Box.createVerticalStrut(25));
        button_section.add(item_list_button);
        button_section.add(Box.createVerticalStrut(25));
        button_section.add(logout_button);



        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        home_page.add(header);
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
