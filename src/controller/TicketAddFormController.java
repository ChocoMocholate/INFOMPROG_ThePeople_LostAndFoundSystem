package controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

import javax.swing.JOptionPane;

import view.ViewDisplay;
import model.TicketModel;
import model.dataAccess.TicketDataAccess;
import view.viewClasses.TicketAddFormView;

public class TicketAddFormController {
    private static final DateTimeFormatter TICKET_DATE_FORMAT =
        DateTimeFormatter.ofPattern("ddMMyyyy", Locale.ROOT);


    private final TicketAddFormView theView;
    private final TicketDataAccess ticketDataAccess;
    private final ViewDisplay viewDisplay;
    private final int accountID;

    public TicketAddFormController(TicketAddFormView theView, TicketDataAccess ticketDataAccess, ViewDisplay viewDisplay, int accountID) {
        this.theView = Objects.requireNonNull(theView, "theView must not be null");
        this.ticketDataAccess = Objects.requireNonNull(ticketDataAccess, "ticketDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");
        if (accountID < 0 || accountID > 99999999) {
            throw new IllegalArgumentException("accountID must fit in the 8-digit ticket ID prefix");
        }
        this.accountID = accountID;

        // VIEW reports a confirm-button click to the controller, submission logic stays here
        this.theView.addConfirmListener(new TicketSubmitActionListener());
    }

    private class TicketSubmitActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            // Read the temporary form values from the view only when the user submits
            String itemTypeInput = theView.getItemTypeInput().trim();
            String itemColor = theView.getItemColorInput().trim();
            String itemSize = theView.getItemSizeInput().trim();
            String itemHeight = theView.getItemHeightInput().trim();
            String itemShape = theView.getItemShapeInput().trim();
            String itemDescription = theView.getItemDescriptionInput().trim();

            if (itemTypeInput.isEmpty() || itemColor.isEmpty() || itemSize.isEmpty()) {
                showError("Item type, color, and size are required.");
                return;
            }

            // Convert the VIEW text value into the model's ItemType enum
            ItemType itemType;
            try {
                itemType = ItemType.valueOf(itemTypeInput.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                showError("Enter a valid item type: BOTTLES, ELECTRONICS, or MISCELLANEOUS.");
                return;
            }

            // Create ticket ID from the account prefix and the submission date
            String ticketID = String.format(
                Locale.ROOT,
                "%08d%s",
                accountID,
                LocalDate.now().format(TICKET_DATE_FORMAT)
            );

            // Convert validated view data into a model object before asking the data-access layer to save it
            TicketModel ticket = new TicketModel(
                ticketID,
                itemType,
                itemColor,
                itemSize,
                itemHeight,
                itemShape,
                itemDescription
            );

            // Controller does not let the view write to storage; it delegates persistence to the Model layer
            if (!ticketDataAccess.inputNewTicket(ticket)) {
                showError("The ticket could not be saved. Please try again.");
                return;
            }

            // On success, reset the form and ask the view manager to show Ticket Request Page
            theView.clearFields();
            viewDisplay.detectTransition("Ticket Request Page");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            theView.getTicketAddPage(),
            message,
            "Unable to Add Ticket",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
