package view;

import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class ViewTest {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        } catch (IllegalAccessException ex) {
            ex.printStackTrace();
        } catch (InstantiationException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        // turn off metal's bold fonts
        UIManager.put("swing.boldMetal", Boolean.FALSE);

        // schedule job for the event dispatch thread creating and showing GUI
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                ViewDisplay.createAndShowGUI();
            }
        });
    }
}
