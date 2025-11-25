import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TodoController {
    private TodoModel model;
    private TodoView view;

    public TodoController(TodoModel model, TodoView view) {
        this.model = model;
        this.view = view;

        this.view.addDodajListener(new DodajListener());
        this.view.addUsunListener(new UsunListener());


        view.odswiezListe(model.pobierzWszystkieZadania());
    }

    class DodajListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String zadanie = view.getNoweZadanie();
            if (zadanie.isEmpty()) {
                view.pokazBlad("dodaj");
                return;
            }
            model.dodajZadanie(zadanie);
            view.wyczyscPole();
            view.odswiezListe(model.pobierzWszystkieZadania());
        }
    }

    class UsunListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int index = view.getWybraneZadanieIndex();
            if (index == -1) {
                view.pokazBlad("zaznacz");
                return;
            }
            model.usunZadanie(index);
            view.odswiezListe(model.pobierzWszystkieZadania());
        }
    }
}