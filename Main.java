
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );

        } catch (Exception e) {

            System.out.println("Default theme will be used.");
        }

        SwingUtilities.invokeLater(() -> {

            Dashboard dashboard = new Dashboard();

            dashboard.setVisible(true);

        });
    }
}
