import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    FormPanel formPanel;
    PreviewPanel previewPanel;

    public MainFrame() {
        formPanel = new FormPanel(this);
        previewPanel = new PreviewPanel(this);

        mainPanel.add(formPanel, "FORM");
        mainPanel.add(previewPanel, "PREVIEW");

        add(mainPanel);

        setTitle("User Profile App");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showPreview() {
        previewPanel.loadData();
        cardLayout.show(mainPanel, "PREVIEW");
    }

    public void showForm() {
        cardLayout.show(mainPanel, "FORM");
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}