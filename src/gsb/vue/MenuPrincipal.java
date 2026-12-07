
package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class MenuPrincipal extends JFrame implements ActionListener {

	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 2591453837113855452L;

	protected JInternalFrame myJInternalFrame;
	protected JDesktopPane desktopPane;
	protected JMenuBar mbar;
	protected JMenu mMedecins;
	protected JMenu mMedicaments;
	protected JMenu mVisiteurs;

	JMenu mVisites;

	/**
	 * 
	 */
	public MenuPrincipal() {

		myJInternalFrame = new JInternalFrame(); // pour affichage d'une seule
													// JInternalFrame a la fois
		desktopPane = new JDesktopPane();
		desktopPane.setBackground(Color.gray);
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);

		setTitle("GSB");
		setSize(500, 400);

		// Ajout d'une barre de menus a la fenetre
		mbar = new JMenuBar();
		mMedecins = new JMenu("Medecins");
		JMenuItem mC1 = new JMenuItem("Consultation Medecin");
		mC1.addActionListener(this); // installation d'un ecouteur d'action
		mMedecins.add(mC1);
		JMenuItem mC2 = new JMenuItem("Liste Medecins");
		mC2.addActionListener(this);
		mMedecins.add(mC2);

		mMedicaments = new JMenu("Medicaments");
		JMenuItem mE1 = new JMenuItem("Consultation Medicament");
		mE1.addActionListener(this); // installation d'un ecouteur d'action
		mMedicaments.add(mE1);
		JMenuItem mE2 = new JMenuItem("Ajout Medicaments");
		mE2.addActionListener(this);
		mMedicaments.add(mE2);
		JMenuItem mE3 = new JMenuItem("Medicaments par famille");
		mE3.addActionListener(this);
		mMedicaments.add(mE3);

		mVisites = new JMenu("Visites");
		JMenuItem mA1 = new JMenuItem("Consultation Visite");
		mA1.addActionListener(this); // installation d'un ecouteur d'action
		mVisites.add(mA1);
		JMenuItem mA2 = new JMenuItem("Ajout Visite");
		mA2.addActionListener(this);
		mVisites.add(mA2);
		JMenuItem mA3 = new JMenuItem("Mise a jour Visite");
		mA3.addActionListener(this);
		mVisites.add(mA3);
		mVisiteurs = new JMenu("Visiteurs");
		JMenuItem mV1 = new JMenuItem("Liste Visiteurs");
		mV1.addActionListener(this);
		mVisiteurs.add(mV1);
		JMenuItem mV2 = new JMenuItem("Ajout Visiteur");
		mV2.addActionListener(this);
		mVisiteurs.add(mV2);
		JMenuItem mV3 = new JMenuItem("Stock Visiteur");
		mV3.addActionListener(this);
		mVisiteurs.add(mV3);
		JMenuItem mV4 = new JMenuItem("Ajout Echantillons");
		mV4.addActionListener(this);
		mVisiteurs.add(mV4);

		mbar.add(mMedecins);
		mbar.add(mMedicaments);
		mbar.add(mVisiteurs);
		mbar.add(mVisites);
		setJMenuBar(mbar);
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		// TODO Raccord de methode auto-genere
		if (evt.getSource() instanceof JMenuItem) {
			String ChoixOption = evt.getActionCommand();

			if (ChoixOption.equals("Consultation Medecin")) {
				// Creation d'une sous-fenetre
				ouvrirFenetre(new JIFMedecinCons());

			} else if (ChoixOption.equals("Liste Medecins")) {
				ouvrirFenetre(new JIFMedecinListeDic(this));
			}
			
			else if (ChoixOption.equals("Consultation Medicament")) {
			    ouvrirFenetre(new JIFMedicamentListe(this));
			}
			
			else if (ChoixOption.equals("Ajout Medicaments")) {
			    ouvrirFenetre(new JIFMedicamentAjout());
			}
			
			else if (ChoixOption.equals("Medicaments par famille")) {
			    ouvrirFenetre(new JIFMedicamentFamille());
			}
			
			else if (ChoixOption.equals("Liste Visiteurs")) {
				ouvrirFenetre(new JIFVisiteurListe(this));
			}
			
			else if (ChoixOption.equals("Ajout Visiteur")) {
				ouvrirFenetre(new JIFVisiteurAjout());
			}
			
			else if (ChoixOption.equals("Stock Visiteur")) {
				ouvrirFenetre(new JIFStockVisiteur());
			}
			else if (ChoixOption.equals("Ajout Echantillons")) {
				ouvrirFenetre(new JIFStockAjout());
			}
			
			else if (ChoixOption.equals("Ajout Visite")) {
				ouvrirFenetre(new JIFVisiteAjout());
			}
			
			else if (ChoixOption.equals("Mise a jour Visite")) {
				ouvrirFenetre(new JIFVisiteModif());
			}
			
			else if (ChoixOption.equals("Consultation Visite")) {
				ouvrirFenetre(new JIFVisiteListe(this));
			}

		}

	}

	public void ouvrirFenetre(JInternalFrame uneFenetre) {
		myJInternalFrame.dispose(); // si une fenetre etait deja affichee, elle
									// est liberee
		myJInternalFrame = uneFenetre;
		myJInternalFrame.setVisible(true);
		myJInternalFrame.setResizable(true);
		myJInternalFrame.setMaximizable(true);
		myJInternalFrame.setClosable(true);
		myJInternalFrame.setSize(480, 380);
		desktopPane.add(myJInternalFrame);
	}

}
