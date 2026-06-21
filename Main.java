import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InsuranceSimulationApp app = new InsuranceSimulationApp();
            app.setVisible(true);
        });
    }
}