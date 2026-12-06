package view.viewClasses.viewComponents;

// JAVA VIEW
import view.viewClasses.View;

// JAVA SWING
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

// JAVA AWT
import java.awt.Font;

public class TextFieldComponent {
    private JLabel header;
    private JTextField text_field;

    // ENUMS FOR FIELD TYPE DECLARATION
    public static enum Type {
        NORMAL,
        PASSWORD
    }

    // CONSTRUCTORS
    public TextFieldComponent(String header_text, Type type) {
        this.header = new JLabel(header_text);
        if (type == Type.NORMAL) {
            text_field = new JTextField();
        }
        else {
            text_field = new JPasswordField();
        }
    }

    public TextFieldComponent(String header_text, int field_size, Type type) {
        this.header = new JLabel(header_text);
        if (type == Type.NORMAL) {
            text_field = new JTextField(field_size);
        }
        else {
            text_field = new JPasswordField(field_size);
        }
    }

    // SETTER FUNCTIONS
    public void setHeaderFont(String font_name, int font_type, int font_size) {
        this.header.setFont(new Font(font_name, font_type, font_size));
    }

    public void setHeaderAlignmentX(float alignment) {
        this.header.setAlignmentX(alignment);
    }

    public void setHeaderBorder(int u, int l, int d, int r) {
        this.header.setBorder(BorderFactory.createEmptyBorder(u, l, d, r));
    }

    public void setFieldAlignmentX(float alignment) {
        this.text_field.setAlignmentX(alignment);
    }

    public void attachActionListener(View view) {
        this.text_field.addActionListener(view);
    }

    public void resetField() {
        this.text_field.setText("");
    }

    public String getTextInField() {
        return this.text_field.getText();
    }

    // GETTER FUNCTIONS
    public JLabel getHeader() {
        return this.header;
    }

    public JTextField getField() {
        return this.text_field;
    }
}
