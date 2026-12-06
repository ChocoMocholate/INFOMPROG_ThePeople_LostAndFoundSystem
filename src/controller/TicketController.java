package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.swing.JOptionPane;

import model.AccountModel;
import model.StaffModel;
import model.TicketDataAccess;
import model.TicketModel;
import model.UserModel;
import view.ViewDisplay;
import view.viewClasses.StaffTicketView;
import view.viewClasses.TicketAddFormView;
import view.viewClasses.TicketListView;
import view.viewClasses.UserTicketView;

/**
 * Coordinates TicketList, AddTicket, and ticket-detail actions.
 *
 * MVC flow:
 * 1. View reports a user's action and supplies its input/selection to the Ticket Controller (This).
 * 2. This controller validates that input and chooses the user-specific or staff-specific flow.
 * 3. TicketDataAccess reads or writes ticket models, it owns database access.
 * 4. The controller asks ViewDisplay to show the appropriate existing card.
 *
 * The current Views do not yet expose all of the callbacks and update methods
 * needed to complete that flow.
 */
public class TicketController {

    private final TicketDataAccess ticketDataAccess;
    private final ViewDisplay viewDisplay;
    private final TicketAddFormView addFormView;
    private final TicketListView listView;
    private final UserTicketView userTicketView;
    private final StaffTicketView staffTicketView;


    private List<TicketModel> visibleTickets = new ArrayList<>();

    public TicketController(TicketDataAccess ticketDataAccess, ViewDisplay viewDisplay, TicketAddFormView addFormView, TicketListView listView, UserTicketView userTicketView, StaffTicketView staffTicketView) {
        this.ticketDataAccess = Objects.requireNonNull(ticketDataAccess, "ticketDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");
        this.addFormView = Objects.requireNonNull(addFormView, "addFormView must not be null");
        this.listView = Objects.requireNonNull(listView, "listView must not be null");
        this.userTicketView = Objects.requireNonNull(userTicketView, "userTicketView must not be null");
        this.staffTicketView = Objects.requireNonNull(staffTicketView, "staffTicketView must not be null");

    }

    /*
     * LOAD TICKETS FOR CURRENT ACCOUNT
     * Load the current user's tickets (or all tickets for staff) and retains the list rows for the list selection handler.
     */
    public List<TicketModel> loadTicketsForCurrentAccount() {

        // Loads Current Account
        AccountModel account = viewDisplay.getAccount();
        TicketModel ticket_model_ref = new TicketModel();

        // Create new Array List
        ArrayList<TicketModel> visibleTickets;
        TicketModel temp = new TicketModel();

        if (account instanceof StaffModel) {
            visibleTickets = requireTicketList(ticket_model_ref.ticketList(), "Could not load tickets for the staff.");
        } else if (account instanceof UserModel) {
            ArrayList<TicketModel> userTickets = ticketDataAccess.userTicketData(account.getAccountID());
            visibleTickets = requireTicketList(userTickets, "Could not load the user's tickets.");
        } else {
            throw new IllegalStateException("A signed-in User or Staff Account is required to load tickets.");
        }

        return new ArrayList<>(visibleTickets);
    }


    // OPEN TICKET LIST
    public void openTicketList() {
        loadTicketsForCurrentAccount();
        viewDisplay.detectTransition("Ticket List Page");
    }


    /*
     * SHOW THE SELECTED TICKET
     * Routes to the detail card for the signed-in account and returns the selected model for the detail View to render.
     */
    public TicketModel showSelectedTicket(int selectedIndex) {

        if (selectedIndex < 0 || selectedIndex >= visibleTickets.size()) {
            throw new IndexOutOfBoundsException("No ticket exists at the selected list index.");
        }

        AccountModel account = viewDisplay.getAccount();
        String detailCard;

        if (account instanceof StaffModel) {
            detailCard = "Staff Ticket Page"; // Redirect to the Staff Page
        } else if (account instanceof UserModel) {
            detailCard = "User Ticket Page"; // Redirect to the User page
        } else {
            throw new IllegalStateException("A signed-in User or Staff Account is required to view a ticket.");
        }

        TicketModel selectedTicket = visibleTickets.get(selectedIndex);

        /*
         * VIEW INTEGRATION NEEDED:
         * UserTicketView and StaffTicketView currently have no method to display
         * the selected TicketModel's fields. Add a detail-update method to each
         * View and call the matching method here before transitioning.
         */
        viewDisplay.detectTransition(detailCard);
        return selectedTicket;
    }


    /*
    SUBMIT TICKET
     Persists a ticket prepared by Form and then verifies it by reading the ticket list back. TicketDataAccess.inputNewTicket currently returns void
    */
    public void submitTicket(TicketModel ticket) {
        Objects.requireNonNull(ticket, "ticket must not be null");


        if (!(viewDisplay.getAccount() instanceof UserModel)) {
            throw new IllegalStateException("Only a signed-in user can submit a ticket.");
        }

        // Show error when no ticket ID
        String ticketID = ticket.getTicketID();
        if (ticketID == null || ticketID.trim().isEmpty()) {
            throw new IllegalArgumentException("A Ticket ID is required.");
        }

        // Show error when conflicting ticket ID
        List<TicketModel> ticketsBeforeInsert = requireTicketList(ticketDataAccess.ticketList(), "Could not check for an existing ticket.");
        if (containsTicket(ticketsBeforeInsert, ticketID)) {
            showAddError("A ticket with this current ID already exists.");
            return;
        }

        ticketDataAccess.inputNewTicket(ticket);

        // Show error when Ticket could not be verified
        List<TicketModel> ticketsAfterInsert = requireTicketList(ticketDataAccess.ticketList(), "Could not verify the submitted ticket.");
        if (!containsTicket(ticketsAfterInsert, ticketID)) {
            showAddError("The ticket could not be saved. Please try again.");
            return;
        }

        // Keep the user-side controller rows in sync until  next list refresh
        visibleTickets.add(ticket);



        viewDisplay.detectTransition("Ticket List Page");

    }


    private boolean containsTicket(List<TicketModel> tickets, String ticketID) {
        for (TicketModel ticket : tickets) {
            if (ticket != null && ticketID.equals(ticket.getTicketID())) {
                return true;
            }
        }
        
        return false;
    }

    private List<TicketModel> requireTicketList(List<TicketModel> tickets, String message) {
        if (tickets == null) {
            throw new IllegalStateException(message + " TicketDataAccess returned null.");
        }
        return new ArrayList<>(tickets);
    }

    private void showAddError(String message) {
        JOptionPane.showMessageDialog(addFormView.getTicketAddPage(), message, "Unable to Add Ticket", JOptionPane.ERROR_MESSAGE);
    }

    
}
