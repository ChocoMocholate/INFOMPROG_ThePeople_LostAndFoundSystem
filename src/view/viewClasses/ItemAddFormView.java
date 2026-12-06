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

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// OTHERS
import java.util.ArrayList;
import java.util.Collections;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class ItemAddFormView extends View implements TextFields, ComboBox {
    private JLabel header;
    private JLabel instructions;

    private JPanel item_add_form_page;

    private TextFieldComponent item;
    private TextFieldComponent item_type;
    private TextFieldComponent item_color;
    private TextFieldComponent item_size;
    private TextFieldComponent item_height;
    private TextFieldComponent item_shape;
    private TextFieldComponent item_description;
    private TextFieldComponent item_specific_location;

    private JLabel item_building_header;
    private String[] box_options = {
        "EKR ROOM", "EKR LEARNINGCOMMS", "EKR CANTEEN", "EKR HALLWAYS",
        "MRR_ROOM", "MRR_CANTEEN", "MRR_LIBRARY", "MRR_HALLWAYS"
    };
    private JComboBox<String> item_building = new JComboBox<String>(box_options);

    private JButton confirm_button;
    private JButton return_button;

    public ItemAddFormView(ViewDisplay view_display) {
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
            super.sendTransition("Item List Page");
            this.clearFields();
        }

        if (source == confirm_button) {
            ArrayList<String> text_inputs = new ArrayList<>();
            text_inputs.add(this.item.getTextInField());
            text_inputs.add(this.item_type.getTextInField());
            text_inputs.add(this.item_color.getTextInField());
            text_inputs.add(this.item_size.getTextInField());
            text_inputs.add(this.item_height.getTextInField());
            text_inputs.add(this.item_shape.getTextInField());
            text_inputs.add(this.item_description.getTextInField());

            int index = this.item_building.getSelectedIndex();
            text_inputs.add(this.item_building.getItemAt(index));
            
            text_inputs.add(this.item_specific_location.getTextInField());

            // ItemController.insertNewItem(text_fields);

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
        this.item = new TextFieldComponent("Item:", 15, TextFieldComponent.Type.NORMAL);
        this.item.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item.attachActionListener(this);

        // ITEM TYPE
        this.item_type = new TextFieldComponent("Item Type:", 15, TextFieldComponent.Type.NORMAL);
        this.item_type.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_type.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_type.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_type.attachActionListener(this);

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
        this.item_shape.setHeaderFont("Sans Serif", Font.BOLD, 15);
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
        this.item_specific_location = new TextFieldComponent("Item Room (SPECIFY IF ROOM TYPE):", 20, TextFieldComponent.Type.NORMAL);
        this.item_specific_location.setHeaderFont("Sans Serif", Font.BOLD, 15);
        this.item_specific_location.setHeaderAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_specific_location.setFieldAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_specific_location.attachActionListener(this);
    }

    public void setUpComboBox() {
        this.item_building_header = new JLabel("Item Building:");
        this.item_building_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        this.item_building_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building.setSelectedIndex(0);
        this.item_building.addActionListener(this);
        this.item_building.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_building.setPreferredSize(new Dimension(640, 480));

        Dimension preferredSize = this.item_building.getPreferredSize();
        preferredSize.height = 50;
        preferredSize.width = 50;
        this.item_building.setPreferredSize(preferredSize);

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
        details_section.add(this.item_type.getHeader());
        details_section.add(this.item_type.getField());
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
        details_section.add(this.item_building);
        details_section.add(this.item_specific_location.getHeader());
        details_section.add(this.item_specific_location.getField());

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
        this.item_type.resetField();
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

}
