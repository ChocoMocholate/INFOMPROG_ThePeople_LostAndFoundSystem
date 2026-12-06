package view.viewClasses.interfaces;

import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;

public interface ListDisplay extends ListSelectionListener {
    void setUpList();
    void valueChanged(ListSelectionEvent e);
}
