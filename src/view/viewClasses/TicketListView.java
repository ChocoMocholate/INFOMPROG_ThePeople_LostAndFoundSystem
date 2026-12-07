package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;
import view.viewClasses.interfaces.ListDisplay;

// JAVA MODELS
import model.AccountModel;
import model.LostAndFoundEntity;
import model.TicketModel;
import model.UserModel;
import model.StaffModel;

// JAVA CONTROLLERS
import controller.TicketController;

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
import javax.swing.DefaultListModel;

// JAVA OTHERS
import java.util.List;

// JAVA AWT
import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class TicketListView extends View implements ListDisplay {
    private JLabel header;

    private JScrollPane list_scroller;
    private JPanel ticket_list_page;
    private JList<String> ticket_list = new JList<String>();
    private JButton return_button;

    private TicketController ticket_controller;

    public TicketListView(ViewDisplay view_display) {        
        // INITIALIZATION
        super(view_display, false);

        // ABSTRACTION
        setUpLabels();
        setUpButtons();
        setUpList();
        setUpPage();

        this.ticket_controller = view_display.getTicketController();
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            AccountModel current_user = view_display.getAccount();
            if (current_user instanceof UserModel) {
                super.sendTransition("User Home Page");
            }
            else if (current_user instanceof StaffModel) {
                super.sendTransition("Staff Home Page");
            }
        }
    }

    protected void setUpLabels() {
        this.header = new JLabel("TICKET LIST PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 30));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
    }

    public void setUpList() {
        this.ticket_list.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        this.ticket_list.setLayoutOrientation(JList.VERTICAL_WRAP);
        this.ticket_list.setVisibleRowCount(-1);

        this.list_scroller = new JScrollPane(ticket_list);
        this.list_scroller.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 100));
        this.list_scroller.setPreferredSize(new Dimension(250, 80));
    }

    protected void setUpPage() {
        this.ticket_list_page = new JPanel();
        this.ticket_list_page.setLayout(new BoxLayout(ticket_list_page, BoxLayout.Y_AXIS));


        /* -------------------------------------------------- */
        /* ----------------- BUTTON SECTION ----------------- */
        /* -------------------------------------------------- */
        JPanel button_section = new JPanel();
        button_section.setLayout(new BoxLayout(button_section, BoxLayout.X_AXIS));
        button_section.add(return_button);


        /* -------------------------------------------------- */
        /* ------------------- MAIN PANEL ------------------- */
        /* -------------------------------------------------- */
        this.ticket_list_page.add(header);
        this.ticket_list_page.add(list_scroller);
        this.ticket_list_page.add(button_section);
    }

    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource() == return_button) {
            AccountModel current_user = view_display.getAccount();
            if (current_user instanceof UserModel) {
                super.sendTransition("User Ticket Page");
            }
            else if (current_user instanceof StaffModel) {
                super.sendTransition("Staff Ticket Page");
            }
        }
    }

    // ----------------------------------------- OVERRIDDEN SPECIFIC FUNCTIONS --------------------------------------------
    @Override 
    public void enterAction() {
        
    }


    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getTicketListPage() {
        return this.ticket_list_page;
    }
}
