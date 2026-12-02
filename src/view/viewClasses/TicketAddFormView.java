package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;

// JAVA EVENT
import java.awt.event.ActionEvent;



public class TicketAddFormView extends View {
    private JPanel ticket_add_form_page;
    private JTextField item_field;
    private JTextField item_type_field;
    private JTextField item_color_field;
    private JTextField item_size_field;
    private JTextField item_height_field;
    private JTextField item_shape_field;
    private JTextField item_description_field;

    private JButton confirm_button;
    private JButton return_button;
    
    public TicketAddFormView(ViewDisplay view_display) {
        super(view_display);
        this.ticket_add_form_page = new JPanel();
        this.ticket_add_form_page.setLayout(new BoxLayout(ticket_add_form_page, BoxLayout.Y_AXIS));

        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        JLabel header = new JLabel("ADD TICKET FORM");
        header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 0));



        /* -------------------------------------------------- */
        /* ------------------ INSTRUCTIONS ------------------ */
        /* -------------------------------------------------- */
        JLabel instructions = new JLabel("Please fill up the form to apply for a ticket: ", SwingConstants.LEFT);
        instructions.setFont(new Font("Sans Serif", Font.ITALIC, 20));
        instructions.setAlignmentX(Component.LEFT_ALIGNMENT);
        instructions.setBorder(BorderFactory.createEmptyBorder(15, 50, 0, 0));


        /* -------------------------------------------------- */
        /* ----------------- DETAILS SECTION ---------------- */
        /* -------------------------------------------------- */
        JPanel details_section = new JPanel();
        details_section.setLayout(new BoxLayout(details_section, BoxLayout.Y_AXIS));
        details_section.setBorder(BorderFactory.createEmptyBorder(0, 55, 30, 100));

        // Item Section
        //JPanel item_section = new JPanel();
        //item_section.setLayout(new BoxLayout(item_section, BoxLayout.Y_AXIS));
        //item_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_header = new JLabel("Item:");
        item_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_field = new JTextField(15);
        this.item_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_field.addActionListener(this);

        //item_section.add(item_header);
        //item_section.add(item_field);


        // Item Type Section
        //JPanel item_type_section = new JPanel();
        //item_type_section.setLayout(new BoxLayout(item_type_section, BoxLayout.Y_AXIS));
        //item_type_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_type_header = new JLabel("Item Type:");
        item_type_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_type_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_type_field = new JTextField(15);
        this.item_type_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_type_field.addActionListener(this);

        //item_type_section.add(item_header);
        //item_type_section.add(item_field);


        // Item Color Section
        //JPanel item_color_section = new JPanel();
        //item_color_section.setLayout(new BoxLayout(item_color_section, BoxLayout.Y_AXIS));
        //item_color_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_color_header = new JLabel("Item Color:");
        item_color_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_color_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_color_field = new JTextField(15);
        this.item_color_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_color_field.addActionListener(this);

        //item_color_section.add(item_header);
        //item_color_section.add(item_field);


        // Item Size Section
        //JPanel item_size_section = new JPanel();
        //item_size_section.setLayout(new BoxLayout(item_size_section, BoxLayout.Y_AXIS));
        //item_size_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_size_header = new JLabel("Item Size:");
        item_size_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_size_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_size_field = new JTextField(15);
        this.item_size_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_size_field.addActionListener(this);

        //item_size_section.add(item_header);
        //item_size_section.add(item_field);



        // Item Size Section
        //JPanel item_height_section = new JPanel();
        //item_height_section.setLayout(new BoxLayout(item_height_section, BoxLayout.Y_AXIS));
        //item_height_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_height_header = new JLabel("Item Height (Not Required):");
        item_height_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_height_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_height_field = new JTextField(15);
        this.item_height_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_height_field.addActionListener(this);

        //item_height_section.add(item_header);
        //item_height_section.add(item_field);


        // Item Shape Section
        //JPanel item_shape_section = new JPanel();
        //item_shape_section.setLayout(new BoxLayout(item_shape_section, BoxLayout.Y_AXIS));
        //item_shape_section.setBorder(BorderFactory.createEmptyBorder(0, 35, 240, 100));

        JLabel item_shape_header = new JLabel("Item Shape (Not Required):");
        item_shape_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_shape_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_shape_field = new JTextField(15);
        this.item_shape_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_shape_field.addActionListener(this);

        //item_shape_section.add(item_header);
        //item_shape_section.add(item_field);

        JLabel item_description_header = new JLabel("Item Description (Not Required):");
        item_description_header.setFont(new Font("Sans Serif", Font.BOLD, 15));
        item_description_header.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.item_description_field = new JTextField(15);
        this.item_description_field.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.item_description_field.addActionListener(this);


        // ADDING ALL
        // details_section.add(item_section)
        details_section.add(item_header);
        details_section.add(item_field);
        // details_section.add(item_type_section);
        details_section.add(item_type_header);
        details_section.add(item_type_field);
        //details_section.add(item_color_section);
        details_section.add(item_color_header);
        details_section.add(item_color_field);
        //details_section.add(item_height_section);
        details_section.add(item_height_header);
        details_section.add(item_height_field);
        // details_section.add(item_size_section)
        details_section.add(item_size_header);
        details_section.add(item_size_field);
        // details_section.add(item_shape_section);
        details_section.add(item_shape_header);
        details_section.add(item_shape_field);
        details_section.add(item_description_header);
        details_section.add(item_description_field);


        /* -------------------------------------------------- */
        /* ----------------- BUTTON SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        this.confirm_button = new JButton("CONFIRM");
        this.confirm_button.addActionListener(this);

        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);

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

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Ticket Request Page");
        }
        
    }


    public JPanel getTicketAddPage() {
        return this.ticket_add_form_page;
    }
}
