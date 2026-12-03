package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class KartotekaForm {
    private JPanel mainPanel;
    private JLabel naslovLabel;
    private JTextField imeField;
    private JTextField dobField;
    private JTextField pasminaField;
    private JComboBox<String> statusCombo;
    private JComboBox<String> velicinaCombo;
    private JButton upisiButton;
    private JButton azurirajButton;
    private JButton brisiButton;
    private JButton udomiButton;
    private JButton exportButton;
    private JTable psiTable;

    private PasManager manager;

    public KartotekaForm() {
        manager = new PasManager();

        // Napuni padajuce popise vrijednostima iz modela
        statusCombo.setModel(new DefaultComboBoxModel<>(Pas.STATUSI));
        velicinaCombo.setModel(new DefaultComboBoxModel<>(Pas.VELICINE));

        // Tabela sluzi samo za prikaz, celije se ne mogu mijenjati
        psiTable.setDefaultEditor(Object.class, null);

        loadDataIntoTable();

        upisiButton.addActionListener(e -> {
            try {
                String ime = imeField.getText().trim();
                int dob = Integer.parseInt(dobField.getText().trim());
                String pasmina = pasminaField.getText().trim();
                String status = (String) statusCombo.getSelectedItem();
                String velicina = (String) velicinaCombo.getSelectedItem();

                if (ime.isEmpty() || pasmina.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ime i pasmina ne mogu biti prazni!");
                    return;
                }
                if (dob < 0) {
                    JOptionPane.showMessageDialog(null, "Dob ne može biti negativna!");
                    return;
                }

                Pas p = new Pas(ime, dob, pasmina, status, velicina);
                manager.addPas(p);

                loadDataIntoTable();
                ocistiPolja();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Dob mora biti cijeli broj!");
            }
        });
    }

    private void loadDataIntoTable() {
        ArrayList<Pas> list = manager.getAllPsi();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Veličina");

        for (Pas p : list) {
            model.addRow(new Object[]{
                    p.getIme(),
                    p.getDob(),
                    p.getPasmina(),
                    p.getStatus(),
                    p.getVelicina()
            });
        }

        psiTable.setModel(model);
    }

    private void ocistiPolja() {
        imeField.setText("");
        dobField.setText("");
        pasminaField.setText("");
        statusCombo.setSelectedIndex(0);
        velicinaCombo.setSelectedIndex(0);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}