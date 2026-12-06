package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.ComboBox;

// JAVA SWING
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.Box;
import javax.swing.BoxLayout;

// JAVA AWT
import java.awt.Component;
import java.awt.Font;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class StaffTicketView extends View implements ComboBox {
    private JLabel header;
    private JLabel ticket;
    private JLabel ticket_type;
    private JLabel ticket_color;
    private JLabel ticket_size;
    private JLabel ticket_height;
    private JLabel ticket_shape;
    private JLabel ticket_description;

    private JButton return_button;
    private JButton confirm_button;

    // STAFF ONLY
    private String[] box_options = {" UNDER INSPECTION ", " UNSUCCESSFUL ", " FOR RETRIEVAL ", " COMPLETE "};
    private JComboBox<String> status_update_box = new JComboBox<String>(box_options);
    

    private JPanel ticket_page;

    public StaffTicketView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT
        setUpLabels();
        setUpButtons();
        setUpComboBox();
        setUpPage();
    }

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            // TODO: ANOTHER IF THAT CHECKS IF ACCOUNT IS STAFF OR USER
            super.sendTransition("Ticket List Page");
        }

        // TODO: ADD CONFIRM FUNCTIONALITY
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    protected void setUpLabels() {
        // TODO: WHEN SETTING UP LABELS, CALL TICKET CONTROLLER
        this.header = new JLabel("TICKET VIEW PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 50));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        this.ticket = new JLabel("Item: N/A");
        this.ticket.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_type = new JLabel("Item Type: N/A");
        this.ticket_type.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_type.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_type.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_color = new JLabel("Item Color: N/A");
        this.ticket_color.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_color.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_color.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_size = new JLabel("Item Size: N/A");
        this.ticket_size.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_size.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_size.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_height = new JLabel("Item Height: N/A");
        this.ticket_height.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_height.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_height.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_shape = new JLabel("Ticket Shape: N/A");
        this.ticket_shape.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_shape.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_shape.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_description = new JLabel("Ticket Description: N/A");
        this.ticket_description.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_description.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_description.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);

        this.confirm_button = new JButton("CONFIRM");
        this.return_button.addActionListener(this);
    }

    public void setUpComboBox() {
        this.status_update_box.setSelectedIndex(0);
        this.status_update_box.addActionListener(this);
    }

    protected void setUpPage() {
        this.ticket_page = new JPanel();
        this.ticket_page.setLayout(new BoxLayout(ticket_page, BoxLayout.Y_AXIS));

        this.ticket_page.add(this.header);
        this.ticket_page.add(Box.createVerticalStrut(40));
        this.ticket_page.add(this.ticket);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_type);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_color);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_size);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_height);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_shape);
        this.ticket_page.add(Box.createVerticalStrut(20));
        this.ticket_page.add(this.ticket_description);
        this.ticket_page.add(Box.createVerticalStrut(20));

        // -------------------------------------------------
        // TODO: ONLY RUN IF ACCOUNT RUNNING PROGRAM IS STAFF
        this.ticket_page.add(this.status_update_box);
        // -------------------------------------------------
        this.ticket_page.add(this.return_button);
    }


    // ----------------------------------------- REQUEST SPECIFIC FUNCTIONS --------------------------------------------
    public JPanel getTicketRequestPage() {
        return this.ticket_page;
    }
}
