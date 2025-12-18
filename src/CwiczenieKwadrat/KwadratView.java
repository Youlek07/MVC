package CwiczenieKwadrat;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class KwadratView extends JFrame {
    private JTextField liczbaField = new JTextField(10);
    private JButton obliczButton = new JButton("Oblicz");
    private JLabel wynikLabel = new JLabel("Wynik: ");

    public KwadratView() {
        super("Kalkulator Kwadratu Liczby (MVC)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(350, 150);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        panel.add(new JLabel("Liczba:"));
        panel.add(liczbaField);
        panel.add(obliczButton);
        panel.add(wynikLabel);

        this.add(panel);
    }

    public String getLiczbaText() {
        return liczbaField.getText();
    }

    public void setWynik(int wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    public void showError(String wiadomosc) {
        JOptionPane.showMessageDialog(this, wiadomosc, "Błąd", JOptionPane.ERROR_MESSAGE);
    }

    public void addObliczListener(ActionListener l) {
        obliczButton.addActionListener(l);
    }
}

