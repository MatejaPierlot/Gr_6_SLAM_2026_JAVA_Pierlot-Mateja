package gsb.vue;

import gsb.modele.Visite;
import gsb.service.VisiteService;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Visites d'un visiteur à une date, avec accès au récapitulatif.
 */
public class JIFVisiteListe extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private MenuPrincipal fenetreContainer;
    private JComboBox<String> JCvisiteurs;
    private JTextField JTdate = new JTextField(10);
    private JTextField JTreference = new JTextField(8);
    private DefaultTableModel modele;
    private JTable table;

    public JIFVisiteListe(MenuPrincipal uneFenetreContainer) {
        fenetreContainer = uneFenetreContainer;
        setTitle("Liste des visites");

        // En haut : le visiteur, la date, le bouton
        JCvisiteurs = JIFStockVisiteur.listeDesVisiteurs();
        JTdate.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        JButton JBrechercher = new JButton("Rechercher");
        JBrechercher.addActionListener(e -> rechercher());
        JTdate.addActionListener(e -> rechercher());                 // Entrée dans la date
        JCvisiteurs.addActionListener(e -> rechercher());            // changement de visiteur

        JPanel pHaut = new JPanel(new GridLayout(0, 2, 8, 6));
        pHaut.add(new JLabel("Visiteur"));               pHaut.add(JCvisiteurs);
        pHaut.add(new JLabel("Date visite (jj/mm/aaaa)")); pHaut.add(JTdate);
        pHaut.add(new JLabel(""));                       pHaut.add(JBrechercher);

        // Au centre : le tableau
        modele = new DefaultTableModel(new String[] {"Référence", "Médecin", "Lieu"}, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
        table = new JTable(modele);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int ligne = table.getSelectedRow();
                if (ligne >= 0) {
                    JTreference.setText((String) table.getValueAt(ligne, 0));
                    if (e.getClickCount() == 2) {
                        ouvrirRecapitulatif();
                    }
                }
            }
        });

        // En bas : la référence et le bouton
        JButton JBdetail = new JButton("Visite détaillée");
        JBdetail.addActionListener(e -> ouvrirRecapitulatif());
        JPanel pBas = new JPanel();
        pBas.add(new JLabel("Référence"));
        pBas.add(JTreference);
        pBas.add(JBdetail);

        getContentPane().add(pHaut, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
        getContentPane().add(pBas, BorderLayout.SOUTH);

        rechercher();
    }

    private void rechercher() {
        modele.setRowCount(0);
        try {
            for (Visite v : VisiteService.retournerVisitesDuVisiteurALaDate(
                    JIFStockVisiteur.codeChoisi(JCvisiteurs), JTdate.getText())) {
                modele.addRow(new Object[] {v.getReference(),
                        v.getUnMedecin().getCodeMed() + " - " + v.getUnMedecin().getNom(),
                        v.getUnMedecin().getLaLocalite().getVille()});
            }
            if (modele.getRowCount() == 0) {
                modele.addRow(new Object[] {"", "Aucune visite ce jour-là", ""});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            JTdate.requestFocus();
            JTdate.selectAll();
        }
    }

    private void ouvrirRecapitulatif() {
        try {
            Visite v = VisiteService.rechercherVisite(JTreference.getText());
            fenetreContainer.ouvrirFenetre(new JIFVisiteRecap(v));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            JTreference.requestFocus();
        }
    }
}