package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.AccountModel;
// IMPROT MODEL AND VIEW
import model.ItemDataAccess;
import model.ItemModel;
import model.ItemType;
import model.LocationModel;
import model.TicketModel;
import model.UserModel;
import model.StaffModel;
import view.ViewDisplay;
import view.viewClasses.ItemAddFormView;
import view.viewClasses.ItemListView;

public class NewItemController {

    private static List<ItemModel> visibleItems = new ArrayList<ItemModel>();

    // LOAD ItemModel objects from Model-DataAccess, creates display labels, and send labels to ListView
    public List<ItemModel> loadItems(ViewDisplay view_display) {
        visibleItems = new ArrayList<>();
        StaffModel account = (StaffModel)view_display.getAccount();
        visibleItems = account.getAllItems();

        /*
        List<String> labels = new ArrayList<>();

        for (ItemModel item : visibleItems) {
            labels.add("ID: " + item.getItemID() + " | Name: " + item.getProvidedName());
        }
        */

        // An empty label list should display "No Items Found"
        return visibleItems;
    }

    public String submitItem(ItemModel item, ViewDisplay view_display) {
        Objects.requireNonNull(item, "item must not be null");

        // GET ACCOUNT OF USER
        AccountModel account = view_display.getAccount();
        ArrayList<TicketModel> visibleTickets = new ArrayList<TicketModel>();


        if (!(view_display.getAccount() instanceof StaffModel)) {
            throw new IllegalStateException("Only a signed-in staff can submit a ticket.");
        }

        // Show error when no ticket ID
        String itemID = item.getItemID();
        if (itemID == null || itemID.trim().isEmpty()) {
            throw new IllegalArgumentException("An Item ID is required.");
        }

        // Show error when conflicting ticket ID
        List<ItemModel> itemsBeforeInsert = requireItemList(((StaffModel)account).getAllItems(), "Could not check for an existing ticket.");
        if (containsItem(itemsBeforeInsert, itemID)) {
            // showAddError("A ticket with this current ID already exists.");
            return "Failure:IDExists";
        }

        ((StaffModel)account).createTicket(item);

        // Show error when Ticket could not be verified
        List<ItemModel> itemsAfterInsert = requireItemList(((StaffModel)account).getAllItems(), "Could not verify the submitted ticket.");
        if (!containsItem(itemsAfterInsert, itemID)) {
            // showAddError("The ticket could not be saved. Please try again.");
            return "Failure:TicketSaveFailure";
        }

        // Keep the user-side controller rows in sync until  next list refresh
        visibleTickets.add(ticket);


        view_display.detectTransition("Ticket List Page");
        return "Success";
    }

    public List<ItemModel> updateStatusOfItem(ViewDisplay view_display, ItemModel item) {
        StaffModel account = (StaffModel)view_display.getAccount();
        String itemID = item.getItemID();

        account.changeItemStatus(itemID);

        return loadItems(view_display);
    }

    private boolean containsItem(List<ItemModel> items, String itemID) {
        for (ItemModel item : items) {
            if (item != null && itemID.equals(item.getItemID())) {
                return true;
            }
        }
        
        return false;
    }

    private List<ItemModel> requireItemList(List<ItemModel> items, String message) {
        if (items == null) {
            throw new IllegalStateException(message + " TicketDataAccess returned null.");
        }
        return new ArrayList<>(items);
    }
}
