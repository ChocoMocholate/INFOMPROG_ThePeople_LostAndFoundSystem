package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.ListDisplay;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class ItemListView extends View implements ListDisplay {
    private JLabel header;

    private JScrollPane list_scroller;
    private String[] temp_data = {"Ticket 1", "Ticket 2", "Ticket 3", "Ticket 4", "Ticket 5", "Ticket 6",
        "Ticket 7", "Ticket 8", "Ticket 9", "Ticket 10", "Ticket 11"
    };

    private JPanel item_list_page;
    private JList<String> item_list = new JList<String>(temp_data);
    private JButton return_button;
    private JButton add_item_button;
    private JButton update_item_button;

    public ItemListView(ViewDisplay view_display) {
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACT
        setUpLabels();
        setUpList();
        setUpButtons();
        setUpPage();
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Staff Home Page");
        }
        else if (source == add_item_button) {
            super.sendTransition("Item Add Page");
        }
        else if (source == update_item_button) {
            super.sendTransition(" ");
        }
    }

    protected void setUpLabels() {
        this.header = new JLabel("TICKET LIST PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
    }

    protected void setUpButtons() {
        this.add_item_button = new JButton("Add Item");
        this.add_item_button.addActionListener(this);

        this.update_item_button = new JButton("Update Item");
        this.update_item_button.addActionListener(this);

        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
    }

    public void setUpList() {
        this.item_list.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        this.item_list.setLayoutOrientation(JList.VERTICAL_WRAP);
        this.item_list.setVisibleRowCount(-1);
        this.item_list.addListSelectionListener(this);

        this.list_scroller = new JScrollPane(item_list);
        this.list_scroller.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 100));
        this.list_scroller.setPreferredSize(new Dimension(250, 80));
    }

    protected void setUpPage() {
        this.item_list_page = new JPanel();
        this.item_list_page.setLayout(new BoxLayout(item_list_page, BoxLayout.Y_AXIS));

        /* -------------------------------------------------- */
        /* ----------------- BUTTON SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        button_section.add(add_item_button);
        button_section.add(update_item_button);
        button_section.add(return_button);


        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        this.item_list_page.add(header);
        this.item_list_page.add(list_scroller);
        this.item_list_page.add(button_section);
    }

    public void valueChanged(ListSelectionEvent e) {
        // TODO: ADD THE ITEM VIEW HERE
        super.sendTransition(" ----- ");
    }
    // ----------------------------------------------------------------------------------------------------------------

    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getItemListPage() {
        return this.item_list_page;
    }
}
