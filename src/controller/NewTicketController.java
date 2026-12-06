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

public class NewTicketController {
    private final StaffModel staff_ref = new StaffModel();
    private final UserModel user_ref = new UserModel();

    /*
     * LOAD TICKETS FOR CURRENT ACCOUNT
     * Load the current user's tickets (or all tickets for staff) and retains the list rows for the list selection handler.
     */
    public List<TicketModel> loadTicketsForCurrentAccount(ViewDisplay view_display) {

        // Loads Current Account
        AccountModel account = view_display.getAccount();
        List<TicketModel> visibleTickets = new ArrayList<>();

        if (account instanceof StaffModel) {
            visibleTickets = requireTicketList(staff_ref.getAllTickets(), "Could not load tickets for the staff.");
        } else if (account instanceof UserModel) {
            ArrayList<TicketModel> userTickets = user_ref.listTicketsFromUser();
            visibleTickets = requireTicketList(userTickets, "Could not load the user's tickets.");
        } else {
            throw new IllegalStateException("A signed-in User or Staff Account is required to load tickets.");
        }

        return new ArrayList<>(visibleTickets);
    }

    private List<TicketModel> requireTicketList(List<TicketModel> tickets, String message) {
        if (tickets == null) {
            throw new IllegalStateException(message + " TicketDataAccess returned null.");
        }
        return new ArrayList<>(tickets);
    }

}
