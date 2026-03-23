import javax.swing.*;
import java.awt.*;

public class PreviewPanel extends JPanel {

    JLabel nameLabel = new JLabel();
    JLabel emailLabel = new JLabel();

    public PreviewPanel(MainFrame frame) {
        setLayout(new GridLayout(3, 1));

        add(nameLabel);
        add(emailLabel);

        JButton backButton = new JButton("Powrót do edycji");

        backButton.addActionListener(e -> frame.showForm());

        add(backButton);
    }

    public void loadData() {
        UserProfile profile = StorageManager.load();

        if (profile != null) {
            nameLabel.setText("Imię i nazwisko: " +
                    profile.getFirstName() + " " + profile.getLastName());

            emailLabel.setText("Email: " + profile.getEmail());
        }
    }
}