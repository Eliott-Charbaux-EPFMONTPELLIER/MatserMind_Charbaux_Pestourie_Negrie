# Mastermind

Projet Java de CPO (EPF Montpellier, 1re année).
Jeu de Mastermind : l'ordinateur cache 4 pions choisis parmi 6 couleurs
(R, B, V, J, O, M), le joueur dispose de 10 essais. Chaque essai est
évalué en BP (bien placés) et MP (mal placés).
Le jeu se joue en console puis avec une interface graphique (Swing).

## Membres du groupe

| Rôle | Nom             | Identifiant GitHub |
|------|-----------------|--------------------|
| A    | Eliott Charbaux | IDENTIFIANT_A      |
| B    | Prénom Pestourie | IDENTIFIANT_B     |
| C    | Prénom Negrie   | IDENTIFIANT_C      |

## Environnement

- JDK : version XX (à vérifier dans NetBeans)
- IDE : Apache NetBeans XX, projet Java with Ant

## Organisation du code

- `mastermind.modele` : couleurs, combinaisons, évaluation, essais, état de la partie
- `mastermind.console` : saisie au clavier et affichage texte du plateau (`MainConsole`)
- `mastermind.ihm` : fenêtre de jeu (`FenetreJeu`, `MainGraphique`)

## Lancement

1. Cloner le dépôt, puis dans NetBeans : File > Open Project, et choisir
   le dossier qui contient build.xml et nbproject.
2. Version console : clic droit sur `MainConsole.java` > Run File.
   Mode démonstration (secret fixé à RBRV) : ajouter l'argument `-demo`
   dans Project Properties > Run > Arguments.
3. Version graphique : clic droit sur `MainGraphique.java` > Run File.

## Répartition des tâches

- A : ...
- B : ...
- C : ...