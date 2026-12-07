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

public class ItemView extends View implements ComboBox {
    private JLabel header;
    private JLabel item;
    private JLabel item_type;
    private JLabel item_color;
    private JLabel item_size;
    private JLabel item_height;
    private JLabel item_shape;
    private JLabel item_description;

    private JButton return_button;
    private JButton confirm_button;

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
    }

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            // TODO: ANOTHER IF THAT CHECKS IF ACCOUNT IS STAFF OR USER
            super.sendTransition("Item List Page");
        }

        // TODO: ADD CONFIRM FUNCTIONALITY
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
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
    }

    public void setUpComboBox() {
        this.status_update_box.setSelectedIndex(0);
        this.status_update_box.addActionListener(this);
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

        // -------------------------------------------------
        // TODO: ONLY RUN IF ACCOUNT RUNNING PROGRAM IS STAFF
        this.item_page.add(this.status_update_box);
        // -------------------------------------------------
        this.item_page.add(this.return_button);
    }

    // ----------------------------------------- OVERRIDDEN SPECIFIC FUNCTIONS --------------------------------------------
    @Override 
    public void enterAction() {
        
    }

    // ----------------------------------------- REQUEST SPECIFIC FUNCTIONS --------------------------------------------
    public JPanel getItemPage() {
        return this.item_page;
    }

}
