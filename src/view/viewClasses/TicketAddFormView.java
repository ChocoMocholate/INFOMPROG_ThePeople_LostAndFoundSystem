package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.ComboBox;
import view.viewClasses.interfaces.TextFields;
import view.viewClasses.viewComponents.TextFieldComponent;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;

// JAVA CONTROLLER
import controller.TicketController;

// JAVA MODEL
import model.TicketModel;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// JAVA EVENT
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;



public class TicketAddFormView extends View implements TextFields, ComboBox {
    private JLabel header;
    private JLabel instructions;

    private JPanel ticket_add_form_page;

    private TextFieldComponent item;
    private TextFieldComponent item_color;
    private TextFieldComponent item_size;
    private TextFieldComponent item_height;
    private TextFieldComponent item_shape;
    private TextFieldComponent item_description;
    private TextFieldComponent item_lost_location;

    private TextFieldComponent[] text_fields = {
        item, item_color, 
        item_size, item_height, item_shape, 
        item_description, item_lost_location
    };

    private JLabel item_building_header;
    private String[] box_options_building = {
        "EKR ROOM", "EKR LEARNINGCOMMS", "EKR CANTEEN", "EKR HALLWAYS",
        "MRR_ROOM", "MRR_CANTEEN", "MRR_LIBRARY", "MRR_HALLWAYS"
    };
    private JComboBox<String> item_building_list = new JComboBox<String>(box_options_building);

    private JLabel item_type_header;
    private String[] box_options_type = {
        "Bottle", "Miscellaneous", "Electronics"
    };
    private JComboBox<String> item_type_list = new JComboBox<String>(box_options_type);

    private JButton confirm_button;
    private JButton return_button;
    
    // ------------------------------------------- VIEW-BASED FUNCTIONS -----------------------------------------------
    public TicketAddFormView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACTS
        setUpLabels();
        setUpButtons();
        setUpTextFields();
        setUpComboBox();
        setUpPage();

    }



    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("User Ticket List Page");
        }

        if (source == confirm_button) {
            ArrayList<String> text_inputs = new ArrayList<>();

            for (int i = 0; i < text_fields.length; i++) {
                // NOTE: Controller/Model will handle errors
                text_inputs.add(text_fields[i].getTextInField());
            }

            int index = this.item_building_list.getSelectedIndex();
            text_inputs.add(this.item_building_list.getItemAt(index));
            Collections.swap(text_inputs, text_inputs.size() - 1, text_inputs.size() - 2);

            index = this.item_type_list.getSelectedIndex();
            text_inputs.add(this.item_type_list.getItemAt(index));

            // TicketController.submitItem(text_fields);
            
        }
        
    }

    protected void setUpLabels() {
        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        this.header = new JLabel("ADD TICKET FORM");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 0));



        /* -------------------------------------------------- */
        /* ------------------ INSTRUCTIONS ------------------ */
        /* -------------------------------------------------- */
        this.instructions = new JLabel("Please fill up the form to apply for a ticket: ", SwingConstants.LEFT);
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
        this.item = new TextFieldComponent("Item:", 15, TextFieldComponent.Type.NORMAL);
        this.item.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item.attachActionListener(this);

        // ITEM COLOR
        this.item_color = new TextFieldComponent("Item Color:", 15, TextFieldComponent.Type.NORMAL);
        this.item_color.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_color.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_color.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_color.attachActionListener(this);

        // ITEM SIZE
        this.item_size = new TextFieldComponent("Item Size:", 15, TextFieldComponent.Type.NORMAL);
        this.item_size.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_size.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_size.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_size.attachActionListener(this);

        // ITEM HEIGHT
        this.item_height = new TextFieldComponent("Item Height (Not Required):", 15, TextFieldComponent.Type.NORMAL);
        this.item_height.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_height.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_height.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_height.attachActionListener(this);

        // ITEM SHAPE
        this.item_shape = new TextFieldComponent("Item Shape (Not Required):", 15, TextFieldComponent.Type.NORMAL);
        this.item_shape.setHeaderFont("Sans Serif", Font.BOLD, 0);
        this.item_shape.setFieldAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_shape.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_shape.attachActionListener(this);

        // ITEM DESCRIPTION
        this.item_description = new TextFieldComponent("Item Description (Not Required):", 200, TextFieldComponent.Type.NORMAL);
        this.item_description.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_description.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_description.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_description.attachActionListener(this);

        // ITEM LOCATION
        this.item_lost_location = new TextFieldComponent("Item Room (SPECIFY IF ROOM TYPE):", 20, TextFieldComponent.Type.NORMAL);
        this.item_lost_location.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_lost_location.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_lost_location.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_lost_location.attachActionListener(this);
    }

    public void setUpComboBox() {
        this.item_building_header = new JLabel("Item Building:");
        this.item_building_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        this.item_building_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building_list.setSelectedIndex(0);
        this.item_building_list.addActionListener(this);
        this.item_building_list.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building_list.setPreferredSize(new Dimension(640, 480));

        Dimension preferredSize1 = this.item_building_list.getPreferredSize();
        preferredSize1.height = 50;
        preferredSize1.width = 50;
        this.item_building_list.setPreferredSize(preferredSize1);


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
        this.ticket_add_form_page = new JPanel();
        this.ticket_add_form_page.setLayout(new BoxLayout(ticket_add_form_page, BoxLayout.Y_AXIS));

        JPanel details_section = new JPanel();
        details_section.setLayout(new BoxLayout(details_section, BoxLayout.Y_AXIS));
        details_section.setBorder(BorderFactory.createEmptyBorder(0, 55, 30, 100));

        details_section.add(this.item.getHeader());
        details_section.add(this.item.getField());
        details_section.add(this.item_type_header);
        details_section.add(this.item_type_list);
        details_section.add(this.item_building_list);
        // details_section.add(item_type_section);
        //details_section.add(item_color_section);
        details_section.add(this.item_color.getHeader());
        details_section.add(this.item_color.getField());
        //details_section.add(item_height_section);
        details_section.add(this.item_height.getHeader());
        details_section.add(this.item_height.getField());
        // details_section.add(item_size_section)
        details_section.add(this.item_size.getHeader());
        details_section.add(this.item_size.getField());
        // details_section.add(item_shape_section);
        details_section.add(this.item_shape.getHeader());
        details_section.add(this.item_shape.getField());
        details_section.add(this.item_description.getHeader());
        details_section.add(this.item_description.getField());
        details_section.add(this.item_building_header);
        details_section.add(this.item_building_list);
        details_section.add(this.item_lost_location.getHeader());
        details_section.add(this.item_lost_location.getField());

        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        button_section.add(confirm_button);
        button_section.add(return_button);


         /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        this.ticket_add_form_page.add(header);
        this.ticket_add_form_page.add(instructions);
        this.ticket_add_form_page.add(details_section);
        this.ticket_add_form_page.add(button_section);
    }

    public void clearFields() {
        this.item.resetField();
        this.item_color.resetField();
        this.item_height.resetField();
        this.item_size.resetField();
        this.item_shape.resetField();
        this.item_description.resetField();
        this.item_lost_location.resetField();
    }


    public JPanel getTicketAddPage() {
        return this.ticket_add_form_page;
    }
}
