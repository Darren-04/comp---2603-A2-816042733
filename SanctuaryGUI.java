import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class SanctuaryGUI extends JFrame {
    private Sanctuary sanctuary;

    private JTextField nameField;
    private JComboBox<String> typeCombo;
    private JCheckBox injuredCheck;
    private JButton searchButton;
    private JTextArea resultArea;
    private JLabel statusLabel;

    public SanctuaryGUI() {
        super("Caribbean Wildlife Conservation Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);

        setLayout(new BorderLayout());

        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.add(new JLabel("Search:"));
        nameField = new JTextField(14);
        northPanel.add(nameField);

        northPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<String>(new String[] {"All", "Bird", "Reptile", "Marine"});
        northPanel.add(typeCombo);

        injuredCheck = new JCheckBox("Injured/Critical only");
        northPanel.add(injuredCheck);

        searchButton = new JButton("Search");
        northPanel.add(searchButton);

        add(northPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        add(statusLabel, BorderLayout.SOUTH);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runSearch();
            }
        });

        nameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                runSearch();
            }
        });

        setLocationRelativeTo(null);
    }


    public void setModel(Sanctuary s) {
        this.sanctuary = s;
        setTitle("Caribbean Wildlife Conservation Tracker - " + s.getName());
    }


    private void runSearch() {
        if (sanctuary == null) {
            return;
        }

        String searchText = nameField.getText().trim().toLowerCase();
        String selectedType = (String) typeCombo.getSelectedItem();
        boolean injuredOnly = injuredCheck.isSelected();

        ArrayList<Animal> matches = new ArrayList<Animal>();
        for (Animal a : sanctuary.getAnimals()) {
            if (!searchText.isEmpty()) {
                boolean speciesMatch = a.getSpecies().toLowerCase().contains(searchText);
                boolean nicknameMatch = a.getNickname().toLowerCase().contains(searchText);
                if (!speciesMatch && !nicknameMatch) {
                    continue;
                }
            }

            if (!selectedType.equals("All") && !a.getType().equals(selectedType)) {
                continue;
            }

            if (injuredOnly) {
                String health = a.getHealthStatus();
                if (!health.equals("Injured") && !health.equals("Critical")) {
                    continue;
                }
            }

            matches.add(a);
        }

        StringBuilder sb = new StringBuilder();
        for (Animal a : matches) {
            sb.append(a.toString()).append("\n");
        }
        resultArea.setText(sb.toString());

        int count = matches.size();
        if (count == 0) {
            statusLabel.setText("No matches");
        } else if (count == 1) {
            statusLabel.setText("1 result");
        } else {
            statusLabel.setText(count + " results");
        }
    }


    public static void main(String[] args) {
        Sanctuary sanctuary = new Sanctuary("Caroni Bird Sanctuary", "Trinidad", 20);

        sanctuary.addAnimal(new Bird("Scarlet Ibis", "Ruby", "Trinidad", 0.35, "Healthy", 60.0, true));
        sanctuary.addAnimal(new Bird("Scarlet Ibis", "Blaze", "Trinidad", 0.40, "Healthy", 58.0, true));
        sanctuary.addAnimal(new Bird("Cocrico", "Dusty", "Trinidad", 0.25, "Injured", 30.0, true));
        sanctuary.addAnimal(new Reptile("Spectacled Caiman", "Brutus", "Trinidad", 45.0, "Healthy", false, 180.0));
        sanctuary.addAnimal(new Reptile("Green Anaconda", "Medusa", "Trinidad", 30.0, "Critical", false, 350.0));
        sanctuary.addAnimal(new Marine("Leatherback Turtle", "Atlas", "Trinidad", 500.0, "Healthy", 1200.0, 8000));

        SanctuaryGUI gui = new SanctuaryGUI();
        gui.setModel(sanctuary);
        gui.setVisible(true);
    }
}
