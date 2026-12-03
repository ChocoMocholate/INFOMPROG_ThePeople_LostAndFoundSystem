package view;

import view.viewClasses.AnnouncementListView;
import view.viewClasses.AnnouncementView;
// viewClasses
import view.viewClasses.LoginView;
import view.viewClasses.TicketAddFormView;
import view.viewClasses.TicketRequestListView;
import view.viewClasses.TicketRequestView;
import view.viewClasses.UserHomeView;
import view.viewClasses.StaffHomeView;
import view.viewClasses.TicketInspectionListView;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JFrame;

// JAVA AWT
import java.awt.Container;
import java.awt.CardLayout;
import java.awt.Color;

public class ViewDisplay {
    
    private JPanel current_view; // initialized as CardLayout

    // INITIALIZATION OF VIEWS
    private LoginView login = new LoginView(this);
    private UserHomeView user_home = new UserHomeView(this);
    private TicketRequestListView ticket_request_list = new TicketRequestListView(this);
    private TicketRequestView ticket_request = new TicketRequestView(this);
    private TicketAddFormView ticket_add_form = new  TicketAddFormView(this);
    private StaffHomeView staff_home = new StaffHomeView(this);
    private TicketInspectionListView ticket_inspection_list = new TicketInspectionListView(this);

    private AnnouncementListView announcement_list = new AnnouncementListView(this);
    private AnnouncementView announcement = new AnnouncementView(this);
    

    public void addComponentToPane(Container pane) {
        // Task: Initialize all possible views here
        JPanel login_card = login.getLoginPage();
        JPanel user_home_view_card = user_home.getHomePage();
        JPanel ticket_request_list_card = ticket_request_list.getTicketRequestPage();
        JPanel ticket_request_card = ticket_request.getTicketRequestPage();
        JPanel ticket_add_card = ticket_add_form.getTicketAddPage();
        JPanel staff_home_card = staff_home.getHomePage();
        JPanel ticket_inspection_card = ticket_inspection_list.getTicketInspectionPage();

        JPanel announcement_list_card = announcement_list.getAnnouncementListPage();
        JPanel announcement_card = announcement.getAnnouncementPage();

        current_view = new JPanel(new CardLayout());
        // LOGIN
        current_view.add(login_card, "Login Page");
        // HOME PAGES
        current_view.add(user_home_view_card, "User Home Page");
        current_view.add(staff_home_card, "Staff Home Page");
        // USER TICKETS
        current_view.add(ticket_request_list_card, "Ticket Request Page");
        current_view.add(ticket_request_card, "Ticket Page");
        current_view.add(ticket_add_card, "Add Ticket Page");
        // STAFF TICKET MANAGEMENT
        current_view.add(ticket_inspection_card, "Ticket Inspection Page");
        // ANNOUNCEMENTS
        current_view.add(announcement_list_card, "Announcement List Page");
        current_view.add(announcement_card, "Announcement Page");



        pane.add(current_view);
    }

    public static void createAndShowGUI() {

        // Setting up frame and properties
        JFrame frame = new JFrame("LostAndFoundSystem");
        frame.setSize(1280, 720);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ViewDisplay viewdisplay = new ViewDisplay();
        viewdisplay.addComponentToPane(frame.getContentPane());

        frame.setVisible(true);
    }

    public void detectTransition(String new_pane) {
        CardLayout cl = (CardLayout) (current_view.getLayout());
        cl.show(current_view, new_pane);
    }

    
}
