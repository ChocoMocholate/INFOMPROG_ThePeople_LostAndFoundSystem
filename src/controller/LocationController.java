package controller;

import java.util.Objects;

// IMPORT MODEL AND VIEWS
import model.LocationDataAccess;
import model.LocationModel;
import model.TicketDataAccess;
import view.ViewDisplay;
import view.viewClasses.ItemAddFormView;
import view.viewClasses.TicketAddFormView;


public class LocationController {

    private final ItemAddFormView itemView;
    private final TicketAddFormView ticketView;
    private final TicketDataAccess ticketDataAccess;
    private final LocationDataAccess locationDataAccess;
    private final ViewDisplay viewDisplay;


    public LocationController(LocationModel theModel, ItemAddFormView itemView, TicketAddFormView ticketView, TicketDataAccess ticketDataAccess, LocationDataAccess locationDataAccess, ViewDisplay viewDisplay) {
        Objects.requireNonNull(theModel, "theModel must not be null");
        this.itemView = Objects.requireNonNull(itemView, "itemView must not be null");
        this.ticketView = Objects.requireNonNull(ticketView, "ticketView must not be null");
        this.ticketDataAccess = Objects.requireNonNull(ticketDataAccess, "ticketDataAccess must not be null");
        this.locationDataAccess = Objects.requireNonNull(locationDataAccess, "locationDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        /*
         * No Confirm listener is registered here. The current Views do not expose that API,
         * and both ItemController and TicketController already own their submit buttons.
         * These View APIs must be added before this class may participate in submission.
         */
    }

    /**
     * IDENTIFY AND VALIDATE THE LOCATION ID
     */
    public LocationModel resolveLocation(String locationID) {

        // if ID is missing
        if (locationID == null || locationID.trim().isEmpty()) {
            throw new IllegalArgumentException("A Location ID is required.");
        }

        LocationModel location = locationDataAccess.getLocationData(locationID.trim());

        // if No Matching Location exists
        if (location == null) {
            throw new IllegalStateException(
                "The selected Location does not exist in the location table."
            );
        }


        return location;
    }


    public void getTicketValue(TicketAddFormView ticketView, ViewDisplay viewDisplay) {
        Objects.requireNonNull(ticketView, "ticketView must not be null");
        Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        throw new IllegalStateException(
            "Ticket location submission is unavailable"
        );
    }


    
    public void getItemValue(ItemAddFormView itemView, ViewDisplay viewDisplay) {
        Objects.requireNonNull(itemView, "itemView must not be null");
        Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        throw new IllegalStateException(
            "Item location submission is unavailable"
        );
    }
}
