package view;

// viewClasses
import view.viewClasses.LoginView;
import view.viewClasses.UserHomeView;

// JAVA SWING
import javax.swing.JPanel;
import javax.swing.JFrame;

// JAVA AWT
import java.awt.*;

public class ViewDisplay {
    
    private JPanel current_view; // initialized as CardLayout
    private LoginView login = new LoginView(this);
    private UserHomeView user_home_view = new UserHomeView(this);
    
    public void addComponentToPane(Container pane) {
        // Task: Initialize all possible views here
        JPanel login_card = login.getLoginPage();
        JPanel user_home_view_card = user_home_view.getHomePage();

        current_view = new JPanel(new CardLayout());
        current_view.add(login_card, "Login Page");
        current_view.add(user_home_view_card, "Home Page");
        pane.add(current_view);
    }

    public static void createAndShowGUI() {

        // Setting up frame and properties
        JFrame frame = new JFrame("LostAndFoundSystem");
        frame.setSize(1280, 720);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ViewDisplay viewdisplay = new ViewDisplay();
        viewdisplay.addComponentToPane(frame.getContentPane());

        frame.setVisible(true);
    }

    public void detectTransition(String new_pane) {
        CardLayout cl = (CardLayout) (current_view.getLayout());
        cl.show(current_view, new_pane);
    }

    
}
