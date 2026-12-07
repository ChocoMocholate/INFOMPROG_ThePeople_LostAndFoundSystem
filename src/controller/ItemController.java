package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

// IMPROT MODEL AND VIEW
// import model.ItemDataAccess;
import model.ItemModel;
import model.ItemType;
import model.LocationModel;

import view.ViewDisplay;
import view.viewClasses.ItemAddFormView;
import view.viewClasses.ItemListView;


/**
 * ItemController to coordinate staff item-list and item-add operations.
 *
 * MVC FLow:
 * 1. The views collect form values or report list/listener actions.
 * 2. This controller validates the values and decides what should happen.
 * 3. ItemModel holds one item; LostAndFoundEntity may hold shared item/location/date data.
 * 4. ItemDataAccess generates item IDs/dates and reads or saves items.
 * 5. The controller sends display labels/details back to the views.
 */
public class ItemController implements ListSelectionListener {
    private final ItemListView listView;
    private final ItemAddFormView formView;
    private final ItemDataAccess itemDataAccess;
    private final ViewDisplay viewDisplay;

    // Keep rows and ItemModel objects aligned by list index. The JList displays labels, while this list keeps the real model data.
    private List<ItemModel> visibleItems = new ArrayList<>();

    // CONSTRUCTOR
    public ItemController(ItemListView listView, ItemAddFormView formView, ItemDataAccess itemDataAccess, ViewDisplay viewDisplay) {
        
        this.listView = Objects.requireNonNull(listView, "listView must not be null");
        this.formView = Objects.requireNonNull(formView, "formView must not be null");
        this.itemDataAccess = Objects.requireNonNull(itemDataAccess, "itemDataAccess must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");


        this.listView.addItemSelectionListener(this);
        this.listView.addUpdateItemListener(new UpdateItemActionListener());
        this.formView.addConfirmListener(new ItemSubmitActionListener());

        loadItems();
    }


    // LOAD ItemModel objects from Model-DataAccess, creates display labels, and send labels to ListView
    public void loadItems() {
        visibleItems = itemDataAccess.itemList();
        List<String> labels = new ArrayList<>();

        for (ItemModel item : visibleItems) {
            labels.add("ID: " + item.getItemID() + " | Name: " + item.getProvidedName());
        }

        // An empty label list should display "No Items Found"
        this.listView.setItemLabels(labels);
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

        ItemModel selectedItem = visibleItems.get(selectedIndex);

        showInfo("Item selected", "Selected item: " + selectedItem.getItemID() + " - " + selectedItem.getProvidedName());
    }


    private class UpdateItemActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            int selectedIndex = listView.getSelectedItemIndex();
            if (selectedIndex < 0 || selectedIndex >= visibleItems.size()) {
                showError("Please select an item before choosing Update Item.");
                return;
            }

            showInfo("Update Item", "Update behavior requires an update view and an update method " + "in ItemDataAccess.");
        }
    }


    private class ItemSubmitActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {

            // GET INFO FROM THE FORM
            String providedName = formView.getItemNameInput().trim();
            String itemTypeInput = formView.getItemTypeInput().trim();
            String itemColor = formView.getItemColorInput().trim();
            String itemSize = formView.getItemSizeInput().trim();
            String itemHeight = formView.getItemHeightInput().trim();
            String itemShape = formView.getItemShapeInput().trim();
            String itemDescription = formView.getItemDescriptionInput().trim();

            // ERROR WHEN MISSING REQUIRED PARAMETERS
            if (providedName.isEmpty() || itemTypeInput.isEmpty() || itemColor.isEmpty() || itemSize.isEmpty()) {
                showError("Item name, type, color, and size are required.");
                return;
            }


            ItemType itemType;
            try {
                itemType = ItemType.valueOf(itemTypeInput.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                showError(
                    "Enter a valid item type: BOTTLES, ELECTRONICS, or MISCELLANEOUS."
                );
                return;
            }

            LocationModel location = formView.getSelectedLocation();
            if (location == null) {
                showError("Select a valid found location before adding the item.");
                return;
            }

            // INSTATIATE AND INPUT NEW ITEM
            ItemModel item = new ItemModel(providedName, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, location);
            itemDataAccess.inputNewItem(item);

            formView.clearFields();
            loadItems();
            viewDisplay.detectTransition("Item List Page");


        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            formView.getItemAddPage(),
            message,
            "Unable to Add Item",
            JOptionPane.ERROR_MESSAGE
        );
    }

    private void showInfo(String title, String message) {
        JOptionPane.showMessageDialog(
            listView.getItemListPage(),
            message,
            title,
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
