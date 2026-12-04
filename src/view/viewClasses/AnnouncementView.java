package view.viewClasses;

// JAVA VIEW
import view.ViewDisplay;

// JAVA SWING
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;

// JAVA AWT
import java.awt.Component;
import java.awt.Font;

// JAVA EVENT
import java.awt.event.ActionEvent;

public class AnnouncementView extends View {
    private JLabel header;
    private JLabel announcement_title;
    private JLabel announcement_date;
    private JLabel announcement;

    private JPanel announcement_page;

    private JButton return_button;

    public AnnouncementView(ViewDisplay view_display) {
        super(view_display, true);
    }

    // ------------------------------------------ ABSTRACT-CALLED FUNCTIONS -------------------------------------------
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();

        if (source == return_button) {
            super.sendTransition("Announcement List Page");
        }
    }

    protected void setUpLabels() {
        this.header = new JLabel("ANNOUNCEMENT VIEW PAGE");
        this.header.setFont(new Font("Sans Serif", Font.BOLD, 50));
        this.header.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.header.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        this.announcement_title = new JLabel("An Announcement For The Whole World");
        this.announcement_title.setFont(new Font("Sans Serif", Font.BOLD, 40));
        this.announcement_title.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.announcement_title.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.announcement_date = new JLabel("DATE: 03/12/2026");
        this.announcement_date.setFont(new Font("Sans Serif", Font.PLAIN, 20));
        this.announcement_date.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.announcement_date.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));

        this.announcement = new JLabel("We are going to pass CBPROG3 you guys. Don't give up!");
        this.announcement.setFont(new Font("Sans Serif", Font.PLAIN, 20));
        this.announcement.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.announcement.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
    }

    protected void setUpButtons() {
        this.return_button = new JButton("Go Back");
        this.return_button.addActionListener(this);
        this.return_button.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        this.return_button.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.announcement_title.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 0));
    }

    protected void setUpPage() {
        this.announcement_page = new JPanel();
        this.announcement_page.setLayout(new BoxLayout(announcement_page, BoxLayout.Y_AXIS));

        this.announcement_page.add(header);
        this.announcement_page.add(Box.createVerticalStrut(40));
        this.announcement_page.add(announcement_title);
        this.announcement_page.add(Box.createVerticalStrut(25));
        this.announcement_page.add(announcement_date);
        this.announcement_page.add(Box.createVerticalStrut(25));
        this.announcement_page.add(announcement);
        this.announcement_page.add(Box.createVerticalStrut(80));
        this.announcement_page.add(return_button);
    }

    // ----------------------------------------- CHILD SPECIFIC FUNCTIONS ---------------------------------------------
    public JPanel getAnnouncementPage() {
        return this.announcement_page;
    }
}
