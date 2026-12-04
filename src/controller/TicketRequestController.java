package controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.TicketDataAccess;
import model.TicketModel;
import view.ViewDisplay;
import view.viewClasses.TicketView;
import view.viewClasses.UserTicketListView;
import view.viewClasses.StaffTicketListView;

/*
 * MODEL INTEGRATION NOTES:
 * TicketModel also currently has a constructor syntax error, and its constructor
 * signature does not match calls in TicketDataAccess. Fix those model/data-access
 * mismatches before expecting this controller to compile.
 */


/**
 * Coordinates the user's ticket list and selected-ticket detail screens.
 *
 * MVC flow:
 * 1. This controller asks the data-access/model layer for tickets.
 * 2. It filters and formats those model objects for the list view.
 * 3. The list view reports a selection back to this controller.
 * 4. The controller sends the selected model's values to the detail view.
 */
public class TicketRequestController implements ListSelectionListener {
    private final UserTicketListView listView;
    private final TicketView detailView;
    private final TicketDataAccess ticketDataAccess;
    private final ViewDisplay viewDisplay;
    private final String accountIDPrefix;

    // Keep the models in the same order as the labels sent to the JList.
    // The selected row index then identifies the corresponding TicketModel.
    private List<TicketModel> visibleTickets = new ArrayList<>();

    public TicketRequestController(UserTicketListView listView, TicketView detailView, TicketDataAccess ticketDataAccess, ViewDisplay viewDisplay, int accountID) { // Constructor arguments are final to ensure they are not null and unmodifiable
        this.listView = Objects.requireNonNull(listView, "listView must not be null");
        this.detailView = Objects.requireNonNull(detailView, "detailView must not be null");
        this.ticketDataAccess = Objects.requireNonNull(ticketDataAccess, "ticketDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        if (accountID < 0 || accountID > 99_999_999) {
            throw new IllegalArgumentException("accountID must fit in the 8-digit ticket ID prefix");
        }
        // Format the accountID
        this.accountIDPrefix = String.format(Locale.ROOT, "%08d", accountID);

        this.listView.addTicketSelectionListener(this);
        
        this.detailView.addReturnButtonListener(e -> {
            this.listView.clearTicketSelection();
            this.viewDisplay.detectTransition("Ticket Request Page");
        });

        // Load this account's tickets so the list is ready when its page is shown.
        loadTicketsForCurrentAccount();

    }

    /**
     * Fetches ticket models, filters them to this account, and provides display
     * labels to the list view. Call this again when the list should be refreshed.
     */
    public void loadTicketsForCurrentAccount() {
        // ticketList() currently returns all tickets, so filter by the account
        // prefix used in ticket IDs. A dedicated data-access query would be more
        // efficient once the model/data-access layer is ready for that change.
        // ticketList() currently catches database errors and returns an empty list,
        // so a database failure can appear to this controller as "no tickets."
        List<TicketModel> accountTickets = new ArrayList<>();
        List<String> ticketLabels = new ArrayList<>();

        for (TicketModel ticket : ticketDataAccess.ticketList()) {
            String ticketID = ticket.getTicketID();
            if (ticketID != null && ticketID.startsWith(accountIDPrefix)) {
                accountTickets.add(ticket);
                ticketLabels.add(ticketID);
            }
        }

        // Keep rows and model objects aligned by index for selection handling.
        this.visibleTickets = accountTickets;

        /*
         * VIEW INTEGRATION NEEDED:
         * TicketRequestListView currently uses hard-coded sample strings and has
         * no method for replacing them. Add setTicketLabels(List<String> labels)
         * (or an equivalent method) that updates the JList model. Also consider
         * showing an explicit empty-state message when labels is empty.
         */
        this.listView.setTicketLabels(ticketLabels);
    }



    @Override
    public void valueChanged(ListSelectionEvent event) {
        // Ignore intermediate events generated while Swing adjusts the selection.
        if (event.getValueIsAdjusting()) {
            return;
        }

        /*
         * VIEW INTEGRATION NEEDED:
         * Expose the selected row index from TicketRequestListView, for example
         * getSelectedTicketIndex(). The list view's JList is currently private.
         */
        int selectedIndex = listView.getSelectedTicketIndex();
        if (selectedIndex < 0 || selectedIndex >= visibleTickets.size()) {
            return;
        }

        TicketModel selectedTicket = visibleTickets.get(selectedIndex);

        /*
         * VIEW INTEGRATION NEEDED:
         * TicketRequestView currently initializes its labels to "N/A" but exposes
         * no update method. Add a method such as setTicketDetails(...) that updates
         * those labels. The model also needs getItemDescription(); that getter is
         * not currently present in LostAndFoundEntity/TicketModel.
         *
         * The detail view's Go Back button currently navigates directly. For the
         * controller to own all navigation, expose a return-button listener hook.
         */
        detailView.setTicketDetails(
            selectedTicket.getTicketID(),
            selectedTicket.getItemType().toString(),
            selectedTicket.getItemColor(),
            selectedTicket.getItemSize(),
            selectedTicket.getItemHeight(),
            selectedTicket.getItemShape(),
            selectedTicket.getItemDescription()
        );

        // Navigation belongs after the detail view has received the selected model data.
        viewDisplay.detectTransition("Ticket Page");
    }
}
