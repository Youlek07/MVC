import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Controller {

    private ZadanieDB model;
    private View view;

    public Controller(ZadanieDB model, View view) {
        this.model = model;
        this.view = view;

        view.addDodajListener(new DodajListener());
        view.addUsunListener(new UsunListener());

        view.tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.tabela.getSelectedRow();
                int col = view.tabela.getSelectedColumn();

                if (row != -1 && col == 2) {
                    int id = (Integer) view.tabela.getValueAt(row, 0);
                    boolean nowe = (Boolean) view.tabela.getValueAt(row, 2);
                    model.ustawWykonane(id, nowe);
                }
            }
        });
        odswiezListe();
    }

    private void odswiezListe() {
        view.setLista(model.pobierzWszystkie());
    }

    class DodajListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String tresc = view.getNoweZadanieText();

            if (tresc == null || tresc.isBlank()) {
                view.showError("PUSTE POLE!");
                return;
            }

            model.dodajZadanie(tresc);
            odswiezListe();
        }
    }

    class UsunListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer id = view.getSelectedId();

            if (id == null) {
                view.showError("ZAZNACZ ZADANIE!");
                return;
            }

            model.usunZadanie(id);
            odswiezListe();
        }
    }
}
