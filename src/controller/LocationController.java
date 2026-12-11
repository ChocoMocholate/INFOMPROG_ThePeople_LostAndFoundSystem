package controller;

// IMPORT MODEL AND VIEWS
import model.LocationDataAccess;
import model.LocationModel;

import model.Classroom;
import model.PublicSpace;
import model.Building;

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

    public LocationModel getLocationFromDetails(String building, String room) {

        String[] split = building.split(" ");
        String string_building = split[0];
        String new_area = split[1];

        Building new_building = convertStringToBuilding(string_building);

        String ID_1 = convertBuildingStringToID(building);

        if (!(new_area.equals("ROOM"))) {
            String ID_3 = convertAreaToID(new_area);
            String ID_f = ID_1 + "P" + ID_3;
            PublicSpace public_space = new PublicSpace(new_area, ID_f, new_building);

            return public_space;
        }
        else {
            String ID_f = ID_1 + "R" + room;
            Classroom classroom = new Classroom(room, ID_f, new_building);
            
            return classroom;
        }
    }

    private String convertAreaToID(String area) {
        switch (area) {
            case "LEARNINGCOMMS":
                return "0";
            case "CANTEEN":
                return "1";
            case "HALLWAYS":
                return "2";
            case "LIBRARY":
                return "3";
            default:
                return "N/A";
        }
    }

    private String convertBuildingStringToID(String building) {
        switch (building) {
            case "EKR":
                return "E";
            case "MRR":
                return "M";
            default:
                return "N/A";
        }
    }

    private Building convertStringToBuilding(String building) {
        switch (building) {
            case "EKR":
                return Building.EKR;
            case "MRR":
                return Building.MRR;
            default:
                return null;
        }
    }
}
