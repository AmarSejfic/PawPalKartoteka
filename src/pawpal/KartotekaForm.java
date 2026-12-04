package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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

    // Psi prikazani u tabeli, istim redoslijedom kao redovi tabele
    private ArrayList<Pas> psi = new ArrayList<>();

    public KartotekaForm() {
        manager = new PasManager();

        // Pri prvom pokretanju upisi pocetne pse
        manager.dodajPocetnePse();

        // Napuni padajuce popise vrijednostima iz modela
        statusCombo.setModel(new DefaultComboBoxModel<>(Pas.STATUSI));
        velicinaCombo.setModel(new DefaultComboBoxModel<>(Pas.VELICINE));

        // Tabela sluzi samo za prikaz, celije se ne mogu mijenjati
        psiTable.setDefaultEditor(Object.class, null);

        loadDataIntoTable();

        upisiButton.addActionListener(e -> {
            Pas p = procitajPolja();
            if (p == null) {
                return;
            }
            manager.addPas(p);
            Dnevnik.zapisi("Upisan pas: " + p.getIme());
            loadDataIntoTable();
            ocistiPolja();
        });

        // Klik na red tabele: ucitaj odabrani karton u polja za unos
        psiTable.getSelectionModel().addListSelectionListener(e -> {
            int red = psiTable.getSelectedRow();
            if (red >= 0) {
                Pas p = psi.get(red);
                imeField.setText(p.getIme());
                dobField.setText(String.valueOf(p.getDob()));
                pasminaField.setText(p.getPasmina());
                statusCombo.setSelectedItem(p.getStatus());
                velicinaCombo.setSelectedItem(p.getVelicina());
            }
        });

        azurirajButton.addActionListener(e -> {
            int red = psiTable.getSelectedRow();
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite psa u tabeli!");
                return;
            }
            Pas izmijenjen = procitajPolja();
            if (izmijenjen == null) {
                return;
            }
            manager.updatePas(psi.get(red).getId(), izmijenjen);
            Dnevnik.zapisi("Ažuriran pas: " + izmijenjen.getIme());
            loadDataIntoTable();
            ocistiPolja();
        });

        brisiButton.addActionListener(e -> {
            int red = psiTable.getSelectedRow();
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite psa u tabeli!");
                return;
            }
            int odgovor = JOptionPane.showConfirmDialog(null,
                    "Jeste li sigurni da želite izbrisati ovaj karton?",
                    "Brisanje kartona",
                    JOptionPane.YES_NO_OPTION);
            if (odgovor == JOptionPane.YES_OPTION) {
                manager.deletePas(psi.get(red).getId());
                Dnevnik.zapisi("Obrisan pas: " + psi.get(red).getIme());
                loadDataIntoTable();
                ocistiPolja();
            }
        });

        udomiButton.addActionListener(e -> {
            int red = psiTable.getSelectedRow();
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite psa u tabeli!");
                return;
            }
            Pas p = psi.get(red);
            if (p.getStatus().equals("Udomljen")) {
                JOptionPane.showMessageDialog(null, p.getIme() + " je već udomljen!");
                return;
            }
            int odgovor = JOptionPane.showConfirmDialog(null,
                    "Potvrđujete li udomljenje psa " + p.getIme() + "?",
                    "Udomljavanje",
                    JOptionPane.YES_NO_OPTION);
            if (odgovor == JOptionPane.YES_OPTION) {
                manager.udomiPas(p.getId());
                Dnevnik.zapisi("Udomljen pas: " + p.getIme());
                loadDataIntoTable();
                ocistiPolja();
            }
        });


        exportButton.addActionListener(e -> {
            String izvjestaj =
                    "Ukupno pasa: " + manager.ukupnoPasa() + "\n" +
                            "U skloništu: " + manager.prebroji("status", "U skloništu") + "\n" +
                            "Udomljeni: " + manager.prebroji("status", "Udomljen") + "\n" +
                            "Na liječenju: " + manager.prebroji("status", "Na liječenju") + "\n" +
                            "\n" +
                            "Po veličini:\n" +
                            "Mali: " + manager.prebroji("velicina", "Mali") + "\n" +
                            "Srednji: " + manager.prebroji("velicina", "Srednji") + "\n" +
                            "Veliki: " + manager.prebroji("velicina", "Veliki") + "\n";
            try {
                Files.writeString(Path.of("izvjestaj.txt"), izvjestaj);
                JOptionPane.showMessageDialog(null, "Izvještaj je spremljen u datoteku izvjestaj.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Greška pri spremanju izvještaja: " + ex.getMessage());
            }
        });
    }

    // Procitaj i provjeri polja za unos; vraca null ako nesto nije u redu
    private Pas procitajPolja() {
        try {
            String ime = imeField.getText().trim();
            int dob = Integer.parseInt(dobField.getText().trim());
            String pasmina = pasminaField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            String velicina = (String) velicinaCombo.getSelectedItem();

            if (ime.isEmpty() || pasmina.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ime i pasmina ne mogu biti prazni!");
                return null;
            }
            if (dob < 0) {
                JOptionPane.showMessageDialog(null, "Dob ne može biti negativna!");
                return null;
            }
            return new Pas(null, ime, dob, pasmina, status, velicina);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Dob mora biti cijeli broj!");
            return null;
        }
    }

    private void loadDataIntoTable() {
        psi = manager.getAllPsi();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Veličina");

        for (Pas p : psi) {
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