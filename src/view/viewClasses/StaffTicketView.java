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

// JAVA MODELS
import model.TicketModel;
import model.Building;
import model.Classroom;
import model.ItemType;
import model.LocationModel;
import model.PublicSpace;
// JAVA CONTROLLER
import controller.TicketController;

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
    private JLabel ticket_building;
    private JLabel ticket_area;
    private JLabel ticket_user;
    private JLabel ticket_status;

    private JButton return_button;
    private JButton confirm_button;
    private JButton reset_button;

    // STAFF ONLY
    private String[] box_options = {" UNRESOLVED ", " RESOLVED "};
    private JComboBox<String> status_update_box = new JComboBox<String>(box_options);
    
    private JPanel ticket_page;

    private TicketController ticket_controller;

    public StaffTicketView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT
        setUpLabels();
        setUpButtons();
        setUpComboBox();
        setUpPage();

        this.ticket_controller = view_display.getTicketController();
    }

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Ticket List Page");
        }

        else if (source == confirm_button) {
            updateStatus();
        }

        else if (source == reset_button) {
            reset();
        }
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    protected void setUpLabels() {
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

        this.ticket_building = new JLabel("Ticket Building: N/A");
        this.ticket_building.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_building.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_building.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_area = new JLabel("Ticket Area: N/A");
        this.ticket_area.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_area.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_area.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_user = new JLabel("Ticket User: N/A");
        this.ticket_user.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_user.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_user.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_status = new JLabel("Ticket Status: N/A");
        this.ticket_status.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_status.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_status.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpLabels(String ticket, String ticket_type, 
        String ticket_color, String ticket_height, String ticket_size, 
        String ticket_shape, String ticket_description, String ticket_building,
        String ticket_area, String ticket_user, String ticket_status
    ) {
        this.header = new JLabel("TICKET VIEW PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 50));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        this.ticket = new JLabel("Item: " + ticket);
        this.ticket.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_type = new JLabel("Item Type: " + ticket_type);
        this.ticket_type.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_type.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_type.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_color = new JLabel("Item Color: " + ticket_color);
        this.ticket_color.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_color.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_color.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_size = new JLabel("Item Size: " + ticket_size);
        this.ticket_size.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_size.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_size.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_height = new JLabel("Item Height: " + ticket_height);
        this.ticket_height.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_height.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_height.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_shape = new JLabel("Ticket Shape: " + ticket_shape);
        this.ticket_shape.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_shape.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_shape.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_description = new JLabel("Ticket Description: " + ticket_description);
        this.ticket_description.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_description.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_description.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_building = new JLabel("Ticket Building: " + ticket_building);
        this.ticket_building.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_building.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_building.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_area = new JLabel("Ticket Area: " + ticket_area);
        this.ticket_area.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_area.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_area.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_user = new JLabel("Ticket User: " + ticket_user);
        this.ticket_user.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_user.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_user.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.ticket_status = new JLabel("Ticket Status: " + ticket_status);
        this.ticket_status.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.ticket_status.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.ticket_status.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);

        this.confirm_button = new JButton("CONFIRM");
        this.return_button.addActionListener(this);

        this.reset_button = new JButton("Reset Contents");
        this.reset_button.addActionListener(this);
    }

    public void setUpComboBox() {
        this.status_update_box.setSelectedIndex(0);
        this.status_update_box.addActionListener(this);
        this.status_update_box.setAlignmentX(Component.LEFT_ALIGNMENT);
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

        this.ticket_page.add(this.status_update_box);
        this.ticket_page.add(this.return_button);
        this.ticket_page.add(this.reset_button);
        this.ticket_page.add(this.confirm_button);
    }


    // ----------------------------------------- OVERRIDDEN SPECIFIC FUNCTIONS --------------------------------------------
    @Override 
    public void reset() {
        TicketModel current_ticket = view_display.getTicketList().get(view_display.getCurrentIndex());

        // REMOVE CONTENTS OF PAGE
        this.ticket_page.removeAll();

        String ticket = current_ticket.getTicketID();
        String ticket_type = convertItemTypeToString(current_ticket.getItemType());
        String ticket_color = current_ticket.getItemColor();
        String ticket_size = current_ticket.getItemSize();
        String ticket_height = current_ticket.getItemHeight();
        String ticket_shape = current_ticket.getItemShape();
        String ticket_description = current_ticket.getItemDescription();
        String ticket_user = current_ticket.getUserID();
        String ticket_resolved = Boolean.toString(current_ticket.getStatus());

        LocationModel location = current_ticket.getLocation();
        String area = "N/A";

        String ticket_building = convertBuildingToString(location.buildingName());
        if (location instanceof PublicSpace) {
            PublicSpace specific_area = (PublicSpace)location;
            area = specific_area.getSpaceName();
        }
        else if (location instanceof Classroom) {
            Classroom specific_area = (Classroom)location;
            area = specific_area.getRoomNumber();
        }
        

        setUpLabels(ticket, ticket_type, ticket_color, ticket_size, 
            ticket_height, ticket_shape, ticket_description,
            ticket_building, area, ticket_user, ticket_resolved
        );
        setUpButtons();
        setUpComboBox();
        setUpPage();

        this.ticket_page.repaint();
        this.ticket_page.revalidate();
    }


    // ----------------------------------------- REQUEST SPECIFIC FUNCTIONS --------------------------------------------
    public JPanel getTicketRequestPage() {
        return this.ticket_page;
    }


    // ----------------------------------------- OTHER SPECIFIC FUNCTIONS --------------------------------------------
    public String convertItemTypeToString(ItemType item_type) {
        switch (item_type) {
            case ItemType.BOTTLES:
                return "Bottle";
            case ItemType.MISCELLANEOUS:
                return "Miscellaneous";
            case ItemType.ELECTRONICS:
                return "Electronics";
            case ItemType.JEWELRY:
                return "Jewelry";
            case ItemType.WALLET:
                return "Wallet";
            case ItemType.CLOTHING:
                return "Clothing";
            case ItemType.UMBRELLA:
                return "Umbrella";
            default:
                return "N/A";
        }
    }

    private void updateStatus() {
        // 0: UNRESOLVED, 1: RESOLVED
        int selected_status = status_update_box.getSelectedIndex();
        String status = convertIndexToString(selected_status);
        TicketModel current_ticket = view_display.getTicketList().get(view_display.getCurrentIndex());

        ticket_controller.updateStatusOfTicket(view_display, current_ticket, status);
    }

    private String convertIndexToString(int index) {
        switch (index) {
            case 0: // NOT RETURNED
                return "FALSE";
            case 1: // RETURNED
                return "TRUE";
            default: // ERROR
                return "N/A";
        }
    }

    private String convertBuildingToString(Building building) {
        switch(building) {
            case Building.MRR:
                return "MRR";
            case Building.EKR:
                return "EKR";
            default:
                return "N/A";
        }
    }
}
