import java.util.ArrayList;
import java.util.List;

public class TodoModel {
    private List<String> zadania = new ArrayList<>();


    public void dodajZadanie(String zadanie) {
        if (zadanie != null && !zadanie.trim().isEmpty()) {
            zadania.add(zadanie.trim());
        }
    }

    public void usunZadanie(int index) {
        if (index >= 0 && index < zadania.size()) {
            zadania.remove(index);
        }
    }


    public List<String> pobierzWszystkieZadania() {
        return new ArrayList<>(zadania);
    }
}