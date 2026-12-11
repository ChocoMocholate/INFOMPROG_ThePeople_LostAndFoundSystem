package view;

// viewClasses
// import view.viewClasses.View;
import view.viewClasses.LoginView;
import view.viewClasses.UserSignInView;
import view.viewClasses.StaffSignInView;
import view.viewClasses.TicketAddFormView;
import view.viewClasses.StaffTicketView;
import view.viewClasses.UserTicketView;
import view.viewClasses.UserHomeView;
import view.viewClasses.StaffHomeView;
import view.viewClasses.TicketListView;
import view.viewClasses.ItemListView;
import view.viewClasses.ItemAddFormView;
import view.viewClasses.ItemView;
import view.viewClasses.AnnouncementListView;
import view.viewClasses.AnnouncementView;

// model
import model.TicketModel;
import model.ItemModel;
import model.AccountModel;

// controllers
import controller.AccountController;
import controller.ItemController;
import controller.TicketController;
import controller.LocationController;

// JAVA SWING
import javax.swing.JPanel;

import javax.swing.JFrame;

// JAVA AWT
import java.awt.Container;
import java.awt.CardLayout;
import java.awt.Color;

// OTHERS
import java.util.List;
// import java.util.ArrayList;

public class ViewDisplay {
    
    private JPanel current_view; // initialized as CardLayout

    // INITIALIZATION OF VIEWS
    private LoginView login = new LoginView(this);
    private UserSignInView user_sign_in = new UserSignInView(this);
    private StaffSignInView staff_sign_in = new StaffSignInView(this);
    private UserHomeView user_home = new UserHomeView(this);
    private UserTicketView user_ticket = new UserTicketView(this);
    private StaffTicketView staff_ticket = new StaffTicketView(this);
    private TicketAddFormView ticket_add_form = new TicketAddFormView(this);
    private StaffHomeView staff_home = new StaffHomeView(this);
    private TicketListView ticket_list = new TicketListView(this);
    private ItemListView item_list = new ItemListView(this);
    private ItemAddFormView item_add_form = new ItemAddFormView(this);
    private ItemView item = new ItemView(this);

    private AnnouncementListView announcement_list = new AnnouncementListView(this);
    private AnnouncementView announcement = new AnnouncementView(this);

    // CONTROLLERS
    private AccountController account_access_point = new AccountController();
    private TicketController ticket_access_point = new TicketController();
    private ItemController item_access_point = new ItemController();
    private LocationController location_access_point = new LocationController();

    // IMPORTANT TEMPORARY STORAGE
    private AccountModel current_user;
    private List<TicketModel> ticket_list_instances;
    private List<ItemModel> item_list_instances;
    private int current_index;

    public void addComponentToPane(Container pane) {
        // Task: Initialize all possible views here
        JPanel login_card = login.getLoginPage();
        JPanel user_sign_in_card = user_sign_in.getSignInPage();
        JPanel staff_sign_in_card = staff_sign_in.getSignInPage();
        JPanel user_home_view_card = user_home.getHomePage();
        JPanel user_ticket_card = user_ticket.getTicketRequestPage();
        JPanel staff_ticket_card = staff_ticket.getTicketRequestPage();
        JPanel ticket_add_card = ticket_add_form.getTicketAddPage();
        JPanel staff_home_card = staff_home.getHomePage();
        JPanel ticket_list_card = ticket_list.getTicketListPage();
        JPanel item_list_card = item_list.getItemListPage();
        JPanel item_card = item.getItemPage();
        JPanel item_add_card = item_add_form.getItemAddPage();

        JPanel announcement_list_card = announcement_list.getAnnouncementListPage();
        JPanel announcement_card = announcement.getAnnouncementPage();

        current_view = new JPanel(new CardLayout());
        // LOGIN
        current_view.add(login_card, "Login Page");
        current_view.add(user_sign_in_card, "User Sign In Page");
        current_view.add(staff_sign_in_card, "Staff Sign In Page");
        // HOME PAGES
        current_view.add(user_home_view_card, "User Home Page");
        current_view.add(staff_home_card, "Staff Home Page");
        // USER TICKETS
        current_view.add(user_ticket_card, "User Ticket Page");
        current_view.add(staff_ticket_card, "Staff Ticket Page");
        current_view.add(ticket_add_card, "Add Ticket Page");
        // STAFF TICKET MANAGEMENT
        current_view.add(ticket_list_card, "Ticket List Page");
        // STAFF MANAGEMENT
        current_view.add(item_list_card, "Item List Page");
        current_view.add(item_add_card, "Item Add Page");
        current_view.add(item_card, "Item Page");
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

    // SET METHODS
    public void setUser(AccountModel user) {
        this.current_user = user;
    }

    public void setCurrentIndex(int index) {
        this.current_index = index;
    }

    public void setTicketList(List<TicketModel> ticket_list) {
        this.ticket_list_instances = ticket_list;
    }

    public void setItemList(List<ItemModel> item_list) {
        this.item_list_instances = item_list;
    }

    // GET METHODS
    public AccountModel getAccount() {
        return this.current_user;
    }

    public List<TicketModel> getTicketList() {
        return this.ticket_list_instances;
    }

    public List<ItemModel> getItemList() {
        return this.item_list_instances;
    }

    public int getCurrentIndex() {
        return this.current_index;
    }

    public AccountController getAccountController() {
        return this.account_access_point;
    }

    public TicketController getTicketController() {
        return this.ticket_access_point;
    }

    public ItemController getItemController() {
        return this.item_access_point;
    }

    public LocationController getLocationController() {
        return this.location_access_point;
    }
}
