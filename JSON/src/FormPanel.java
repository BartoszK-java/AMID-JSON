import javax.swing.*;
import java.awt.*;

public class FormPanel extends JPanel {

    JTextField firstNameField = new JTextField(12);
    JTextField lastNameField = new JTextField(12);
    JTextField emailField = new JTextField(12);

    public FormPanel(MainFrame frame) {

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5); // odstępy
        gbc.anchor = GridBagConstraints.WEST;

        // IMIĘ
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Imię:"), gbc);

        gbc.gridx = 1;
        add(firstNameField, gbc);

        // NAZWISKO
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Nazwisko:"), gbc);

        gbc.gridx = 1;
        add(lastNameField, gbc);

        // EMAIL
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        add(emailField, gbc);

        // PRZYCISK
        JButton saveButton = new JButton("Zapisz i Dalej");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        add(saveButton, gbc);

        // AKCJA
        saveButton.addActionListener(e -> {
            UserProfile profile = new UserProfile(
                    firstNameField.getText(),
                    lastNameField.getText(),
                    emailField.getText()
            );

            StorageManager.save(profile);
            frame.showPreview();
        });
    }
}