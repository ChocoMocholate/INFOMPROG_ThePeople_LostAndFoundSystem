package controller;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;

import java.awt.Font;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.util.Objects;

import model.LocationModel;
import model.TicketDataAccess;
import view.viewClasses.ItemAddFormView;
import view.viewClasses.TicketAddFormView;
import view.ViewDisplay;


public class LocationController {
    private final ItemAddFormView itemView;
    private final TicketAddFormView ticketView;
    private final TicketDataAccess ticketDataAccess;
    private final ViewDisplay viewDisplay;

    public LocationController(LocationModel theModel, ItemAddFormView itemView, TicketAddFormView ticketView, TicketDataAccess ticketDataAccess, ViewDisplay viewDisplay){
        this.itemView = Objects.requireNonNull(itemView, "itemView must not be null");
        this.ticketView = Objects.requireNonNull(ticketView, "ticketView must not be null");
        this.ticketDataAccess = Objects.requireNonNull(ticketDataAccess, "ticketDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");


        this.itemView.addConfirmListener(new TicketSubmitActionListener());
        this.ticketView.addConfirmListener(new TicketSubmitActionListener());
    }


}
