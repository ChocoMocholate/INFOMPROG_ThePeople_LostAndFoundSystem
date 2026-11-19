package view.viewClasses;

// JAVA EVENT
import java.awt.event.ActionListener;

import view.ViewDisplay;

public abstract class View implements ActionListener {
    private ViewDisplay view_display;

    public View(ViewDisplay view_display) {
        this.view_display = view_display;
    }

    public void setViewDisplay(ViewDisplay view_display) {
        this.view_display = view_display;
    }

    public void sendTransition(String new_pane) {
        view_display.detectTransition(new_pane);
    }
}
