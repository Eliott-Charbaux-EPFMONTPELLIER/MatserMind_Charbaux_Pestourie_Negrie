package mastermind.modele;

public class Evaluateur {

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        // Premier passage : on compare les positions
        for (int i = 0; i < 4; i++) {
            String lettreSecret = secret.couleurA(i);
            String lettreProposee = proposition.couleurA(i);
            if (lettreSecret.equals(lettreProposee)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(lettreSecret)]++;
                resteProposition[Combinaison.COULEURS.indexOf(lettreProposee)]++;
            }
        }

        // Second passage : couleur par couleur, on prend le minimum
        for (int c = 0; c < 6; c++) {
            malPlaces = malPlaces + Math.min(resteSecret[c], resteProposition[c]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}