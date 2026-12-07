package mastermind.modele;

import java.util.Random;

public class Verification {

    private static void testerEvaluation(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(proposition));
        System.out.println(secret + " / " + proposition + " -> "
                + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    public static void main(String[] args) {
        // Jalon 1 : couleurs autorisées (attendu : R, M, 1, 5, -1)
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        // Jalon 1 : saisies valides (attendu : true, true, false, false, false, false)
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));

        // Jalon 1 : lire les positions (attendu : R B R V)
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        // Jalon 1 : tirage reproductible (attendu : true / true)
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                + Combinaison.estValide(t1.getCode()));

        // Jalon 2 : tableau de régression
        System.out.println("--- Jalon 2 ---");
        testerEvaluation("RBRV", "RBRV"); // 4 0
        testerEvaluation("RBRV", "JJOO"); // 0 0
        testerEvaluation("RBRV", "RRRR"); // 2 0
        testerEvaluation("RBRV", "BRRR"); // 1 2
        testerEvaluation("RBRV", "BRVR"); // 0 4
        testerEvaluation("RBVJ", "BBOO"); // 1 0
        testerEvaluation("RRBB", "BBRR"); // 0 4
        testerEvaluation("RRRR", "RBBB"); // 1 0
        testerEvaluation("RBVJ", "RBVM"); // 3 0
        testerEvaluation("RBVJ", "OBOO"); // 1 0
        testerEvaluation("RBRV", "BRRR"); // 1 2 (on réévalue : même résultat)

        // Jalon 4 : protéger le compteur et le secret
        System.out.println("--- Jalon 4 ---");
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println(p.getSecretRevele());
        System.out.println(p.proposer("XYZ") + " / " + p.getNombreEssais()); // false / 0
        System.out.println(p.proposer("b r r r") + " / " + p.getNombreEssais()); // true / 1

        // Jalon 4 : gagner au dixième essai
        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            g.proposer("JJOO");
        }
        g.proposer("RBRV");
        System.out.println(g.getEtat() + " / " + g.getNombreEssais() + " / " + g.getSecretRevele());
        System.out.println(g.proposer("JJOO") + " / " + g.getNombreEssais()); // false / 10

        // Jalon 4 : épuiser les essais
        Partie e = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            e.proposer("JJOO");
        }
        System.out.println(e.getEtat() + " / " + e.getNombreEssais() + " / " + e.getSecretRevele());
        System.out.println(e.getEssai(0).getProposition().getCode() + " "
                + e.getEssai(0).getResultat().getBienPlaces() + " "
                + e.getEssai(0).getResultat().getMalPlaces());
        System.out.println(e.getEssai(9).getProposition().getCode() + " "
                + e.getEssai(9).getResultat().getBienPlaces() + " "
                + e.getEssai(9).getResultat().getMalPlaces());
    }
}
