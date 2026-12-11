package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import model.AccountModel;
import model.ItemType;
import model.StaffModel;
import model.TicketModel;
import model.LocationModel;
import model.UserModel;
import view.ViewDisplay;

public class TicketController {

    private static List<TicketModel> visibleTickets = new ArrayList<TicketModel>();

    /*
     * LOAD TICKETS FOR CURRENT ACCOUNT
     * Load the current user's tickets (or all tickets for staff) and retains the list rows for the list selection handler.
     */
    public List<TicketModel> loadTickets(ViewDisplay view_display) {

        // Loads Current Account
        AccountModel account = view_display.getAccount();
        visibleTickets = new ArrayList<>();

        if (account instanceof StaffModel) {
            StaffModel staff_account = (StaffModel)account;
            visibleTickets = requireTicketList(staff_account.getAllTicketsFromDatabase(), "Could not load tickets for the staff.");
        } else if (account instanceof UserModel) {
            UserModel user_account = (UserModel)account;
            ArrayList<TicketModel> userTickets = (user_account).listTicketsFromUser();
            visibleTickets = requireTicketList(userTickets, "Could not load the user's tickets.");
        } else {
            throw new IllegalStateException("A signed-in User or Staff Account is required to load tickets.");
        }

        return new ArrayList<>(visibleTickets);
    }

    /*
    SUBMIT TICKET
     Persists a ticket prepared by Form and then verifies it by reading the ticket list back. TicketDataAccess.inputNewTicket currently returns void
    */
    public String submitTicket(TicketModel ticket, ViewDisplay view_display) {
        Objects.requireNonNull(ticket, "ticket must not be null");

        // GET ACCOUNT OF USER
        AccountModel account = view_display.getAccount();


        if (!(view_display.getAccount() instanceof UserModel)) {
            throw new IllegalStateException("Only a signed-in user can submit a ticket.");
        }

        // Show error when no ticket ID
        String ticketID = ticket.getTicketID();
        if (ticketID == null || ticketID.trim().isEmpty()) {
            throw new IllegalArgumentException("A Ticket ID is required.");
        }

        // Show error when conflicting ticket ID
        List<TicketModel> ticketsBeforeInsert = requireTicketList(((UserModel)account).listTicketsFromUser(), "Could not check for an existing ticket.");
        if (containsTicket(ticketsBeforeInsert, ticketID)) {
            // showAddError("A ticket with this current ID already exists.");
            return "Failure:IDExists";
        }

        ((UserModel)account).createTicket(ticket);

        // Show error when Ticket could not be verified
        List<TicketModel> ticketsAfterInsert = requireTicketList(((UserModel)account).listTicketsFromUser(), "Could not verify the submitted ticket.");
        if (!containsTicket(ticketsAfterInsert, ticketID)) {
            // showAddError("The ticket could not be saved. Please try again.");
            return "Failure:TicketSaveFailure";
        }

        // Keep the user-side controller rows in sync until  next list refresh
        loadTickets(view_display);


        view_display.detectTransition("Ticket List Page");
        return "Success";
    }

    public List<TicketModel> updateStatusOfTicket(ViewDisplay view_display, TicketModel ticket) {
        StaffModel account = (StaffModel)view_display.getAccount();
        String ticketID = ticket.getTicketID();

        account.changeTicketStatus(ticketID);

        return loadTickets(view_display);
    }

    public List<TicketModel> updateStatusOfTicket(ViewDisplay view_display, TicketModel ticket, String status) {
        StaffModel account = (StaffModel)view_display.getAccount();
        String ticketID = ticket.getTicketID();

        account.changeTicketStatus(ticketID, status);

        return loadTickets(view_display);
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

    
    public TicketModel convertToTicket(String item, String item_type,
        String item_color, String item_size, String item_height,
        String item_shape, String item_description, String item_location,
        String item_room, String user_id
    ) {
        // item, item_color, item_size, item_height, item_shape, item_description, item_building, item_room, item_type
        ItemType final_item_type = convertStringToItemType(item_type);
        
        

        return null;
    }

    private ItemType convertStringToItemType(String item_type) {
        switch (item_type) {
            case "Bottle":
                return ItemType.BOTTLES;
            case "Miscellaneous":
                return ItemType.MISCELLANEOUS;
            case "Electronics":
                return ItemType.ELECTRONICS;
            case "Jewelry":
                return ItemType.JEWELRY;
            case "Wallet":
                return ItemType.WALLET;
            case "Clothing":
                return ItemType.CLOTHING;
            default:
                return null;
        }
    }

    /*
    private void showAddError(String message, JPanel pane) {
        JOptionPane.showMessageDialog(addFormView.getTicketAddPage(), message, "Unable to Add Ticket", JOptionPane.ERROR_MESSAGE);
    }
    */

}
