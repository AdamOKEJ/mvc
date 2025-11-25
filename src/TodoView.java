import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TodoView extends JFrame {
    private JTextField poleZadanie = new JTextField(20);
    private JButton dodajButton = new JButton("add");
    private JButton usunButton = new JButton("usun");
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> listaZadan = new JList<>(listModel);

    public TodoView() {
        super("zadania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLayout(new BorderLayout());

        JPanel panelGora = new JPanel();
        panelGora.add(new JLabel("zadanie"));
        panelGora.add(poleZadanie);
        panelGora.add(dodajButton);

        JScrollPane scrollPane = new JScrollPane(listaZadan);

        JPanel panelDol = new JPanel();
        panelDol.add(usunButton);

        add(panelGora, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelDol, BorderLayout.SOUTH);
    }



    public String getNoweZadanie() {
        return poleZadanie.getText();
    }

    public void wyczyscPole() {
        poleZadanie.setText("");
    }

    public int getWybraneZadanieIndex() {
        return listaZadan.getSelectedIndex();
    }

    public void odswiezListe(java.util.List<String> zadania) {
        listModel.clear();
        for (String zadanie : zadania) {
            listModel.addElement(zadanie);
        }
    }

    public void addDodajListener(ActionListener listener) {
        dodajButton.addActionListener(listener);
    }

    public void addUsunListener(ActionListener listener) {
        usunButton.addActionListener(listener);
    }

    public void pokazBlad(String wiadomosc) {
        JOptionPane.showMessageDialog(this, wiadomosc, "nie dziala", JOptionPane.ERROR_MESSAGE);
    }
}