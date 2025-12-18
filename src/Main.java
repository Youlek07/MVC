import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            ZadanieDB model = new ZadanieDB();
            View view = new View();
            Controller controller = new Controller(model, view);

            view.setVisible(true);
        });
    }
}
