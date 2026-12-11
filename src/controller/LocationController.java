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

    private LocationDataAccess locationDataAccess;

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


    /*
    public void getTicketValue(TicketAddFormView ticketView, ViewDisplay viewDisplay) {
        Objects.requireNonNull(ticketView, "ticketView must not be null");
        Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        throw new IllegalStateException(
            "Ticket location submission is unavailable"
        );
    }
        */


    
    /*
    public void getItemValue(ItemAddFormView itemView, ViewDisplay viewDisplay) {
        Objects.requireNonNull(itemView, "itemView must not be null");
        Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        throw new IllegalStateException(
            "Item location submission is unavailable"
        );
    }
    */

    public LocationModel getLocationFromDetails(String location) {
        return null;
    }

    public LocationModel getLocationFromDetails(String location, String room) {
        return null;
    }
}
