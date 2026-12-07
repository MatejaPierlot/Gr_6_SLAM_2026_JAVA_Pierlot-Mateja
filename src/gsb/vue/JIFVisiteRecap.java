package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.Visite;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Récapitulatif d'une visite, en consultation seule.
 */
public class JIFVisiteRecap extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    public JIFVisiteRecap(Visite v) {
        setTitle("Récapitulatif de la visite " + v.getReference());

        JPanel p = new JPanel(new GridLayout(0, 2, 8, 6));
        ligne(p, "Référence", v.getReference());
        ligne(p, "Date visite", new SimpleDateFormat("dd/MM/yyyy").format(v.getDateVisite()));
        ligne(p, "Visiteur", v.getUnVisiteur().getMatricule() + " - "
                + v.getUnVisiteur().getNom() + " " + v.getUnVisiteur().getPrenom());
        ligne(p, "Médecin", v.getUnMedecin().getCodeMed() + " - "
                + v.getUnMedecin().getNom() + " " + v.getUnMedecin().getPrenom());
        ligne(p, "Lieu", v.getUnMedecin().getLaLocalite().getVille());
        ligne(p, "Commentaire", v.getCommentaire() == null ? "(visite pas encore effectuée)" : v.getCommentaire());
        ligne(p, "Médicament 1", texteMedicament(v.getMedicamentOffert1(), v.getQuantiteOfferte1()));
        ligne(p, "Médicament 2", texteMedicament(v.getMedicamentOffert2(), v.getQuantiteOfferte2()));

        JButton fermer = new JButton("Fermer");
        fermer.addActionListener(e -> dispose());
        JPanel pBoutons = new JPanel();
        pBoutons.add(fermer);

        getContentPane().add(p, BorderLayout.CENTER);
        getContentPane().add(pBoutons, BorderLayout.SOUTH);
    }

    private void ligne(JPanel p, String libelle, String valeur) {
        p.add(new JLabel(libelle));
        p.add(new JLabel(valeur == null ? "" : valeur));
    }

    private String texteMedicament(Medicament m, int quantite) {
        return m == null ? "-" : m.getDepotLegal() + " - " + m.getNomCommercial() + "   x " + quantite;
    }
}