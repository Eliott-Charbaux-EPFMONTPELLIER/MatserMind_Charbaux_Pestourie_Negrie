package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

    // Affiche une ligne du plateau. essai == null : ligne disponible
    static void afficherLigne(int numero, Essai essai) {
        String texte = numero + "\t";
        if (essai == null) {
            // 8 caractères avant la tabulation, comme une ligne jouée
            texte = texte + ". . . . \t-\t-";
        } else {
            for (int i = 0; i < 4; i++) {
                texte = texte + essai.getProposition().couleurA(i) + " ";
            }
            texte = texte + "\t" + essai.getResultat().getBienPlaces()
                    + "\t" + essai.getResultat().getMalPlaces();
        }
        System.out.println(texte);
    }

    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai\tProposition\tBP\tMP");
        int n = partie.getNombreEssais();
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < n) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }

    public static void main(String[] args) {
        // Choix du secret au démarrage : -demo donne le secret fixe RBRV
        boolean demo = false;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-demo") || args[i].equals("--demo") || args[i].equals("–demo")) {
                demo = true;
            }
        }

        Partie partie;
        if (demo) {
            partie = new Partie(new Combinaison("RBRV"));
        } else {
            partie = new Partie(Combinaison.tirer(new Random()));
        }

        Scanner clavier = new Scanner(System.in);
        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais()
                    + " sur " + Partie.MAX_ESSAIS);

            if (partie.estTerminee()) {
                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : les 10 essais sont épuisés.");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }

            System.out.println("Couleurs : R (rouge), B (bleu), V (vert), J (jaune), O (orange), M (mauve)");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {
                System.out.println("Entrée fermée, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
        clavier.close();
    }
}