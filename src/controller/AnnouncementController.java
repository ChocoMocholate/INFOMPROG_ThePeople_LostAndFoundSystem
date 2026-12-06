package controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

import view.ViewDisplay;
import view.viewClasses.AnnouncementListView;
import view.viewClasses.AnnouncementView;
import model.ItemModel;
import model.SessionModel;
import model.AnnouncementModel;
// import model.AnnouncementDataAccess;




public class AnnouncementController implements ListSelectionListener{
    private final AnnouncementView announceView;
    private final AnnouncementListView announceListView;
    private final ViewDisplay viewDisplay;

    public AnnouncementController(AnnouncementView announceView, AnnouncementListView announceListView, ViewDisplay viewDisplay){
        this.announceView = Objects.requireNonNull(announceView, "announceView must not be null");
        this.announceListView = Objects.requireNonNull(announceListView, "announceListView must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");
    }

    @Override
    public void valueChanged(ListSelectionEvent event) {

        // Swing emits intermediate events while a selection is changing.
        if (event.getValueIsAdjusting()) {
            return;
        }

        /*
         * VIEW INTEGRATION NEEDED:
         * ItemListView should expose getSelectedItemIndex(), because item_list is private and its JList cannot be accessed directly by the controller
         */
        int selectedIndex = listView.getSelectedItemIndex();
        if (selectedIndex < 0 || selectedIndex >= visibleItems.size()) {
            return;
        }


        showInfo("Item selected", "Selected item: " + selectedItem.getItemID() + " - " + selectedItem.getProvidedName());
    }

}