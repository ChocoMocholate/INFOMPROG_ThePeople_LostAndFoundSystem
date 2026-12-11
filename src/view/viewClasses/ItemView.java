package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.ComboBox;

// JAVA SWING
import javax.swing.JButton;
import javax.swing.JPanel;

import model.Building;
import model.Classroom;
import model.ItemModel;
import model.ItemType;
import model.LocationModel;
import model.PublicSpace;
import controller.ItemController;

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

public class ItemView extends View implements ComboBox {
    private JLabel header;
    private JLabel item;
    private JLabel item_type;
    private JLabel item_color;
    private JLabel item_size;
    private JLabel item_height;
    private JLabel item_shape;
    private JLabel item_description;
    private JLabel item_building;
    private JLabel item_area;
    private JLabel item_found;

    private JButton return_button;
    private JButton confirm_button;
    private JButton reset_button;

    private ItemController item_controller;


    // STAFF ONLY
    private String[] box_options = {" NOT RETURNED ", " RETURNED "};
    private JComboBox<String> status_update_box = new JComboBox<String>(box_options);

    private JPanel item_page;

    public ItemView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT
        setUpLabels();
        setUpButtons();
        setUpComboBox();
        setUpPage();

        this.item_controller = view_display.getItemController();
    }

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Item List Page");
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
        // TODO: WHEN SETTING UP LABELS, CALL TICKET CONTROLLER
        this.header = new JLabel("ITEM VIEW PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 50));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        this.item = new JLabel("Item: N/A");
        this.item.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_type = new JLabel("Item Type: N/A");
        this.item_type.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_type.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_type.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_color = new JLabel("Item Color: N/A");
        this.item_color.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_color.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_color.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_size = new JLabel("Item Size: N/A");
        this.item_size.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_size.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_size.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_height = new JLabel("Item Height: N/A");
        this.item_height.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_height.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_height.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_shape = new JLabel("Item Shape: N/A");
        this.item_shape.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_shape.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_shape.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_description = new JLabel("Item Description: N/A");
        this.item_description.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_description.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_description.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_building = new JLabel("Item Building: N/A");
        this.item_building.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_building.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_building.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_area = new JLabel("Item Room: N/A");
        this.item_area.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_area.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_area.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_found = new JLabel("Item Found: N/A");
        this.item_found.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_found.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_found.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpLabels(String ticket, String ticket_type, 
        String ticket_color, String ticket_height, String ticket_size, 
        String ticket_shape, String ticket_description,
        String ticket_building, String ticket_room, String item_status
    ) {
        this.header = new JLabel("TICKET VIEW PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 50));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        this.item = new JLabel("Item: " + ticket);
        this.item.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_type = new JLabel("Item Type: " + ticket_type);
        this.item_type.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_type.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_type.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_color = new JLabel("Item Color: " + ticket_color);
        this.item_color.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_color.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_color.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_size = new JLabel("Item Size: " + ticket_size);
        this.item_size.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_size.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_size.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_height = new JLabel("Item Height: " + ticket_height);
        this.item_height.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_height.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_height.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_shape = new JLabel("Ticket Shape: " + ticket_shape);
        this.item_shape.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_shape.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_shape.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_description = new JLabel("Ticket Description: " + ticket_description);
        this.item_description.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_description.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_description.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_building = new JLabel("Item Building: " + ticket_building);
        this.item_building.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_building.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_building.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_area = new JLabel("Item Room: " + ticket_room);
        this.item_area.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_area.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_area.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.item_found = new JLabel("Item Found: " + item_status);
        this.item_found.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.item_found.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_found.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);

        this.confirm_button = new JButton("CONFIRM");
        this.confirm_button.addActionListener(this);

        this.reset_button = new JButton("Reset Contents");
        this.reset_button.addActionListener(this);
    }

    public void setUpComboBox() {
        this.status_update_box.setSelectedIndex(0);
        this.status_update_box.addActionListener(this);
        this.status_update_box.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    protected void setUpPage() {
        this.item_page = new JPanel();
        this.item_page.setLayout(new BoxLayout(item_page, BoxLayout.Y_AXIS));

        this.item_page.add(this.header);
        this.item_page.add(Box.createVerticalStrut(40));
        this.item_page.add(this.item);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_type);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_color);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_size);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_height);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_shape);
        this.item_page.add(Box.createVerticalStrut(20));
        this.item_page.add(this.item_description);
        this.item_page.add(Box.createVerticalStrut(20));

        this.item_page.add(this.status_update_box);
        this.item_page.add(this.return_button);
        this.item_page.add(this.reset_button);
        this.item_page.add(this.confirm_button);
    }

    // ----------------------------------------- OVERRIDDEN SPECIFIC FUNCTIONS --------------------------------------------
    @Override 
    public void reset() {
        ItemModel current_item = view_display.getItemList().get(view_display.getCurrentIndex());

        // REMOVE CONTENTS OF PAGE
        this.item_page.removeAll();

        String item = current_item.getItemID();
        String item_type = convertItemTypeToString(current_item.getItemType());
        String item_color = current_item.getItemColor();
        String item_size = current_item.getItemSize();
        String item_height = current_item.getItemHeight();
        String item_shape = current_item.getItemShape();
        String item_description = current_item.getItemDescription();
        String item_found = Boolean.toString(current_item.getStatus());
        
        LocationModel location = current_item.getLocation();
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

        setUpLabels(
            item, item_type, item_color, item_size, 
            item_height, item_shape, item_description,
            ticket_building, area, item_found

        );
        setUpButtons();
        setUpComboBox();
        setUpPage();

        this.item_page.repaint();
        this.item_page.revalidate();
    }

    // ----------------------------------------- REQUEST SPECIFIC FUNCTIONS --------------------------------------------
    public JPanel getItemPage() {
        return this.item_page;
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
        // 1: UNRESOLVED, 2: RESOLVED
        int selected_status = status_update_box.getSelectedIndex();
        String status = convertIndexToString(selected_status);
        ItemModel current_item = view_display.getItemList().get(view_display.getCurrentIndex());

        item_controller.updateStatusOfItem(view_display, current_item, status);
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
