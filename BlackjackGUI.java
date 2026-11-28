import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;

public class BlackjackGUI {
    public static void main(String[] args) {
        JFrame fenetre = new JFrame("Blackjack");
        fenetre.setSize(800, 600);
        fenetre.setLocationRelativeTo(null);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setVisible(true);
        fenetre.setLayout(new BorderLayout(10,10));

        // Zone du haut : Croupier
        JPanel panelCroupier = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel labelCroupier = new JLabel("Croupier : en attente...");
        labelCroupier.setFont(new Font("SansSerif", Font.BOLD, 18));
        panelCroupier.add(labelCroupier);


        // Zone du centre : Statut + Joueur
        JPanel panelCentre = new JPanel();
        panelCentre.setLayout(new BoxLayout(panelCentre, BoxLayout.Y_AXIS));
        JLabel labelStatut = new JLabel("Clique sur Nouvelle manche pour commencer");
        JLabel labelJoueur = new JLabel("Joueur : -");
        labelStatut.setFont(new Font("SansSerif", Font.ITALIC, 16));
        labelJoueur.setFont(new Font("SansSerif", Font.BOLD, 18));
        panelCentre.add(labelStatut);
        panelCentre.add(labelJoueur);

        // Zone du bas : Boutons
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnPiocher = new JButton("Piocher");
        JButton btnRester = new JButton("Rester");
        JButton btnNouvelleManche = new JButton("Nouvelle manche");
        Font policeBoutons = new Font("SansSerif", Font.PLAIN, 15);
        btnPiocher.setFont(policeBoutons);
        btnRester.setFont(policeBoutons);
        btnNouvelleManche.setFont(policeBoutons);

        panelBoutons.add(btnPiocher);
        panelBoutons.add(btnRester);
        panelBoutons.add(btnNouvelleManche);
        
        fenetre.add(panelCroupier, BorderLayout.NORTH);
        fenetre.add(panelCentre, BorderLayout.CENTER);
        fenetre.add(panelBoutons, BorderLayout.SOUTH);
    }
}
