package view.viewClasses;

// JAVA SWING
import javax.swing.JButton;

// JAVA EVENT
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import view.ViewDisplay;

public abstract class View implements ActionListener {
    protected ViewDisplay view_display;

    // CONSTRUCTOR
    public View(ViewDisplay view_display, Boolean do_abstract) {
        this.view_display = view_display;

        // ABSTRACT
        if (do_abstract) {
            setUpLabels();
            setUpButtons();
            setUpPage();
        }

    }

    public ViewDisplay getViewDisplay() {
        return this.view_display;
    }

    public void setViewDisplay(ViewDisplay view_display) {

    }

    // RECEIVES A SIGNAL TO SEND TO THE CONNECTED VIEW DISPLAY
    public void sendTransition(String new_pane) {
        view_display.detectTransition(new_pane);
    }

    // SUPER FUNCTIONS
    protected void setButtonFunction(JButton button) {
        button.addActionListener(this);
    }

    // TO BE POLYMORPHED
    protected void enterAction() {
        System.out.println("Successfully transitioned to new View.");
    }

    // ABSTRACT FUNCTIONS
    public abstract void actionPerformed(ActionEvent ae);
    protected abstract void setUpPage();
    protected abstract void setUpButtons();
    protected abstract void setUpLabels();
}
