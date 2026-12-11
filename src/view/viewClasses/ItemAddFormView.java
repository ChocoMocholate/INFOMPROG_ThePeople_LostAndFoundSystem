package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.TextFields;
import view.viewClasses.interfaces.ComboBox;
import view.viewClasses.viewComponents.TextFieldComponent;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;

// import model.ItemModel;
import model.LostAndFoundEntity;
import model.LocationModel;

import controller.ItemController;
import controller.LocationController;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// OTHERS
import java.util.ArrayList;
// import java.util.Collections;
import java.util.Collections;
// JAVA EVENT
import java.awt.event.ActionEvent;
import model.ItemType;

public class ItemAddFormView extends View implements TextFields, ComboBox {
    private JLabel header;
    private JLabel instructions;

    private JPanel item_add_form_page;

    private TextFieldComponent item;
    private TextFieldComponent item_color;
    private TextFieldComponent item_size;
    private TextFieldComponent item_height;
    private TextFieldComponent item_shape;
    private TextFieldComponent item_description;
    private TextFieldComponent item_specific_location;

    private TextFieldComponent[] text_fields = {
        item, item_color, 
        item_size, item_height, item_shape, 
        item_description, item_specific_location
    };

    private JLabel item_building_header;
    private String[] box_options = {
        "EKR ROOM", "EKR LEARNINGCOMMS", "EKR CANTEEN", "EKR HALLWAYS",
        "MRR ROOM", "MRR CANTEEN", "MRR LIBRARY", "MRR HALLWAYS"
    };
    private JComboBox<String> item_building = new JComboBox<String>(box_options);

    private JLabel item_type_header;
    private String[] box_options_type = {
        "Bottle", "Miscellaneous", "Electronics",
        "Jewelry", "Wallet", "Clothing", "Umbrella"
    };
    private JComboBox<String> item_type_list = new JComboBox<String>(box_options_type);

    private JButton confirm_button;
    private JButton return_button;

    private ItemController item_controller;
    private LocationController location_controller;

    public ItemAddFormView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACTS
        setUpLabels();
        setUpButtons();
        setUpTextFields();
        setUpComboBox();
        setUpPage();

        this.item_controller = view_display.getItemController();
        this.location_controller = view_display.getLocationController();
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Item List Page");
            this.clearFields();
        }

        if (source == confirm_button) {
            ArrayList<String> text_inputs = new ArrayList<>();

            for (int i = 0; i < text_fields.length; i++) {
                // NOTE: Controller/Model will handle errors
                text_inputs.add(text_fields[i].getTextInField());
            }

            int index = this.item_building.getSelectedIndex();
            text_inputs.add(this.item_building.getItemAt(index));
            Collections.swap(text_inputs, text_inputs.size() - 1, text_inputs.size() - 2);
            
            index = this.item_type_list.getSelectedIndex();
            text_inputs.add(this.item_type_list.getItemAt(index));

            LocationModel location = location_controller.getLocationFromDetails(text_inputs.get(6), text_inputs.get(7));
            ItemType item_type = convertStringToItemType(text_inputs.get(8));
            LostAndFoundEntity item = new LostAndFoundEntity(
                false, item_type, text_inputs.get(1), text_inputs.get(2),
                text_inputs.get(3), text_inputs.get(4), text_inputs.get(5), location
            );

            /*
            LostAndFoundEntity ticket = item_controller.convertToItem(
                text_inputs.get(0), text_inputs.get(8), text_inputs.get(1),
                text_inputs.get(2), text_inputs.get(3), text_inputs.get(4),
                text_inputs.get(5), location,
                view_display.getAccount().getAccountID()
            );
            */

            item_controller.submitItem(item, view_display);
            super.sendTransition("Item List Page");
            

        }
        
    }

    protected void setUpLabels() {
        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        this.header = new JLabel("ADD ITEM FORM");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 0));



        /* -------------------------------------------------- */
        /* ------------------ INSTRUCTIONS ------------------ */
        /* -------------------------------------------------- */
        this.instructions = new JLabel("Please fill up the form to apply for a item: ", SwingConstants.LEFT);
        this.instructions.setFont(new Font("Sans Serif", Font.ITALIC, 20));
        this.instructions.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.instructions.setBorder(BorderFactory.createEmptyBorder(15, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.confirm_button = new JButton("CONFIRM");
        this.confirm_button.addActionListener(this);

        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
    }

    public void setUpTextFields() {
        // ITEM
        this.text_fields[0] = new TextFieldComponent("Item:", 15, TextFieldComponent.Type.NORMAL);
        this.text_fields[0].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[0].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[0].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[0].attachActionListener(this);

        // ITEM COLOR
        this.text_fields[1] = new TextFieldComponent("Item Color:", 15, TextFieldComponent.Type.NORMAL);
        this.text_fields[1].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[1].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[1].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[1].attachActionListener(this);

        // ITEM SIZE
        this.text_fields[2] = new TextFieldComponent("Item Size:", 15, TextFieldComponent.Type.NORMAL);
        this.text_fields[2].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[2].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[2].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[2].attachActionListener(this);

        // ITEM HEIGHT
        this.text_fields[3] = new TextFieldComponent("Item Height (Not Required):", 15, TextFieldComponent.Type.NORMAL);
        this.text_fields[3].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[3].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[3].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[3].attachActionListener(this);

        // ITEM SHAPE
        this.text_fields[4] = new TextFieldComponent("Item Shape (Not Required):", 15, TextFieldComponent.Type.NORMAL);
        this.text_fields[4].setHeaderFont("Sans Serif", Font.BOLD, 0);
        this.text_fields[4].setFieldAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[4].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[4].attachActionListener(this);

        // ITEM DESCRIPTION
        this.text_fields[5] = new TextFieldComponent("Item Description (Not Required):", 200, TextFieldComponent.Type.NORMAL);
        this.text_fields[5].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[5].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[5].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[5].attachActionListener(this);

        // ITEM LOCATION
        this.text_fields[6] = new TextFieldComponent("Item Room (SPECIFY IF ROOM TYPE):", 20, TextFieldComponent.Type.NORMAL);
        this.text_fields[6].setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.text_fields[6].setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.text_fields[6].setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.text_fields[6].attachActionListener(this);
    }

    public void setUpComboBox() {
        this.item_building_header = new JLabel("Item Building:");
        this.item_building_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        this.item_building_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building.setSelectedIndex(0);
        this.item_building.addActionListener(this);
        this.item_building.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building.setPreferredSize(new Dimension(640, 480));

        Dimension preferredSize1 = this.item_building.getPreferredSize();
        preferredSize1.height = 50;
        preferredSize1.width = 50;
        this.item_building.setPreferredSize(preferredSize1);


        this.item_type_header = new JLabel("Item Type:");
        this.item_type_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        this.item_type_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_type_list.setSelectedIndex(0);
        this.item_type_list.addActionListener(this);
        this.item_type_list.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_type_list.setPreferredSize(new Dimension(640, 480));

        Dimension preferredSize = this.item_type_list.getPreferredSize();
        preferredSize.height = 50;
        preferredSize.width = 50;
        this.item_type_list.setPreferredSize(preferredSize);

    }

    protected void setUpPage() {
        this.item_add_form_page = new JPanel();
        this.item_add_form_page.setLayout(new BoxLayout(item_add_form_page, BoxLayout.Y_AXIS));

        JPanel details_section = new JPanel();
        details_section.setLayout(new BoxLayout(details_section, BoxLayout.Y_AXIS));
        details_section.setBorder(BorderFactory.createEmptyBorder(0, 55, 30, 100));

        details_section.add(this.item.getHeader());
        details_section.add(this.item.getField());
        // details_section.add(item_type_section);

        //details_section.add(item_color_section);
        details_section.add(this.text_fields[0].getHeader());
        details_section.add(this.text_fields[0].getField());
        details_section.add(this.item_type_header);
        details_section.add(this.item_type_list);
        details_section.add(this.item_type_list);
        // details_section.add(item_type_section);
        //details_section.add(item_color_section);
        details_section.add(this.text_fields[1].getHeader());
        details_section.add(this.text_fields[1].getField());
        //details_section.add(item_height_section);
        details_section.add(this.text_fields[3].getHeader());
        details_section.add(this.text_fields[3].getField());
        // details_section.add(item_size_section)
        details_section.add(this.text_fields[2].getHeader());
        details_section.add(this.text_fields[2].getField());
        // details_section.add(item_shape_section);
        details_section.add(this.text_fields[3].getHeader());
        details_section.add(this.text_fields[3].getField());
        details_section.add(this.text_fields[4].getHeader());
        details_section.add(this.text_fields[4].getField());
        details_section.add(this.item_building_header);
        details_section.add(this.item_building);
        details_section.add(this.text_fields[5].getHeader());
        details_section.add(this.text_fields[5].getField());

        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        button_section.add(confirm_button);
        button_section.add(return_button);


         /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        this.item_add_form_page.add(header);
        this.item_add_form_page.add(instructions);
        this.item_add_form_page.add(details_section);
        this.item_add_form_page.add(button_section);
    }

    public void clearFields() {
        this.item.resetField();
        this.item_color.resetField();
        this.item_height.resetField();
        this.item_size.resetField();
        this.item_shape.resetField();
        this.item_description.resetField();
        this.item_specific_location.resetField();
    }


    public JPanel getItemAddPage() {
        return this.item_add_form_page;
    }

    private ItemType convertStringToItemType(String string) {
        switch (string) {
            case "Bottle":
                return ItemType.BOTTLES;
            case "Miscellaneous":
                return ItemType.MISCELLANEOUS;
            case "Electronics":
                return ItemType.ELECTRONICS;
            case "Jewelry":
                return ItemType.JEWELRY;
            case "Wallet":
                return ItemType.WALLET;
            case "Clothing":
                return ItemType.CLOTHING;
            case "UMBRELLA":
                return ItemType.UMBRELLA;
            default:
                return null;
        }
    }

}
