package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class TicketRequestListView extends View {
    private String[] temp_data = {"Ticket 1", "Ticket 2", "Ticket 3", "Ticket 4", "Ticket 5", "Ticket 6",
        "Ticket 7", "Ticket 8", "Ticket 9", "Ticket 10", "Ticket 11"
    };

    private JPanel ticket_list_page;
    private JList<String> ticket_list = new JList<String>(temp_data);
    private JButton return_button;
    private JButton add_ticket_button;
    private JButton remove_ticket_button;
    


    // ------------------------------------------- VIEW-BASED FUNCTIONS -----------------------------------------------
    public TicketRequestListView(ViewDisplay view_display) {

        // INITIALIZATION
        super(view_display);
        this.ticket_list_page = new JPanel();
        this.ticket_list_page.setLayout(new BoxLayout(ticket_list_page, BoxLayout.Y_AXIS));



        /* -------------------------------------------------- */
        /* --------------------- HEADER --------------------- */
        /* -------------------------------------------------- */
        JLabel header = new JLabel("TICKET LIST PAGE");
        header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));



        /* -------------------------------------------------- */
        /* ------------------- TICKET LIST ------------------ */
        /* -------------------------------------------------- */
        this.ticket_list.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        this.ticket_list.setLayoutOrientation(JList.VERTICAL_WRAP);
        this.ticket_list.setVisibleRowCount(-1);

        JScrollPane list_scroller = new JScrollPane(ticket_list);
        list_scroller.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 100));
        list_scroller.setPreferredSize(new Dimension(250, 80));



        /* -------------------------------------------------- */
        /* ----------------- BUTTON SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));

        this.add_ticket_button = new JButton("Add Ticket");
        this.add_ticket_button.addActionListener(this);

        this.remove_ticket_button = new JButton("Remove Ticket");
        this.remove_ticket_button.addActionListener(this);

        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);

        button_section.add(add_ticket_button);
        button_section.add(remove_ticket_button);
        button_section.add(return_button);

        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        this.ticket_list_page.add(header);
        this.ticket_list_page.add(list_scroller);
        this.ticket_list_page.add(button_section);

    }

    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("User Home Page");
        }
        else if (source == add_ticket_button) {
            super.sendTransition("Add Ticket Page");
        }
    }
    // ----------------------------------------------------------------------------------------------------------------


    // ----------------------------------------- REQUEST SPECIFIC FUNCTIONS --------------------------------------------
    public JPanel getTicketRequestPage() {
        return this.ticket_list_page;
    }
}
