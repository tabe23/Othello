import java.util.ArrayList;
import java.util.Scanner;
import java.time.*;
public class Main {

    /**
     * Jeu entre deux humaines
     * une assister par L'IA (le jouer noir)
     */
    public static void jeuEntreDeuxHumaines(){
        Jeu jeu = new Jeu();
        //jeu.afficherGrilleDuJeu();
        Scanner scanner = new Scanner(System.in);

        while(true){
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if(coups.isEmpty()){ // Quitte le jeu quand plus de successeurs
                break;
            }
            System.out.println("--------------Plateau de Jeu--------------------");
            jeu.afficherGrilleDuJeu();
            System.out.println("--------------Coup possibles-----------------");

            jeu.afficherCoupPossible();
            System.out.println();

            System.out.println("Tour de "+jeu.getTourJoueur());

            System.out.println("Entrez une ligne");
            int ligne = scanner.nextInt();
            System.out.println("Entrez une colonne");
            int colonne = scanner.nextInt();
            if(jeu.estIllicite(ligne, colonne)){
                System.out.println("Le coup joué est illicite! Réessayer!");
                continue;
            }
            jeu.modifGrille(ligne, colonne);
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : "+jeu.getGrille().getNombreDeCaseBlanc()+"| Score noir : "+jeu.getGrille().getNombreDeCasesNoir());
        if(jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()){
            System.out.println("Victoire du joueur noir");
        }else {
            System.out.println("Victoire du joueur blanc");
        }
        scanner.close();
    }


    /**
     * Jeu entre humaine et machine
     *  L'IA est autonome
     */
    public static void jeuEntreHumaineEtMachine(boolean elagage, int profondeur){
        Jeu jeu = new Jeu();
        Scanner scanner = new Scanner(System.in);

        int row = -1 ;
        int column = -1;

        while(true) {
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if (coups.isEmpty()) { // Quitte le jeu quand plus de successeurs
                break;
            }
            boolean estTourIA = (jeu.getTourJoueur() == 'N');

            if (estTourIA) {
                int[] mainIA;
                if(elagage){
                    mainIA = jeu.minimax_avec_elagage(profondeur);
                }
                else{
                     mainIA = jeu.minimax(profondeur);
                }

                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                jeu.modifGrille(mainIA[0], mainIA[1]);

            } else {
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();

                System.out.println();
                System.out.println("L'IA a joué: (" + row + "," + column + ")");
                System.out.println("C'EST A VOUS");


                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();

                System.out.println("Vous utiliser le Pion: " + jeu.getTourJoueur());

                System.out.println("Entrez une ligne");
                int ligne = scanner.nextInt();
                System.out.println("Entrez une colonne");
                int colonne = scanner.nextInt();
                if (jeu.estIllicite(ligne, colonne)) {
                    System.out.println("Le coup joué est illicite! Réessayer!");
                    continue;
                }
                jeu.modifGrille(ligne, colonne);
            }
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : " + jeu.getGrille().getNombreDeCaseBlanc() + "| Score noir : " + jeu.getGrille().getNombreDeCasesNoir());
        if (jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()) {
            System.out.println("Victoire du L'IA");
        } else {
            System.out.println("BRAVO VOUS AVEZ GAGNE !!!");
        }
        scanner.close();
    }


    /**
     * Jeu entre deux machines
     *  L'IA est autonome
     */
    public static void jeuEntreDeuxMachines(boolean elagage, int profondeur){

        Eval0 eval0Noir = new Eval0Naive();
        Eval0 eval0Blanc = new Eval0Naive();
        Jeu jeu = new Jeu(eval0Noir,eval0Blanc,4);
        int row = -1 ;
        int column = -1;

        while(true) {
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if (coups.isEmpty()) { // Quitte le jeu quand plus de successeurs
                break;
            }
            boolean estTourIA1 = (jeu.getTourJoueur() == 'N');


            if (estTourIA1) {
                System.out.println();
                Instant debut = Instant.now();
                int[] mainIA = elagage ? jeu.minimax_avec_elagage(profondeur) : jeu.minimax(profondeur);
                Instant fin = Instant.now();
                Duration tempsCalcul = Duration.between(debut, fin);
                System.out.println("Temps de calcul ia joueur noir : "+tempsCalcul.toMillis()+" ms");
                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();
                jeu.modifGrille(mainIA[0], mainIA[1]);

                try {
                    Thread.sleep(2000); // Sleep for 2000 milliseconds = 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }


                System.out.println("L'IA1 a joué: (" + row + "," + column + ")");

                System.out.println();
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();

            } else {
                System.out.println();
                Instant debut = Instant.now();
                int[] mainIA = elagage ? jeu.minimax_avec_elagage(profondeur) : jeu.minimax(profondeur);
                Instant fin = Instant.now();
                Duration tempsCalcul = Duration.between(debut, fin);
                System.out.println("temps de calcul ia blanc :" + tempsCalcul.toMillis()+" ms");
                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();

                jeu.modifGrille(mainIA[0], mainIA[1]);
                try {
                    Thread.sleep(2000); // Sleep for 2000 milliseconds = 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("L'IA2 a joué: (" + row + "," + column + ")");
                System.out.println();
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();
            }
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : " + jeu.getGrille().getNombreDeCaseBlanc() + "| Score noir : " + jeu.getGrille().getNombreDeCasesNoir());
        if (jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()) {
            System.out.println("Victoire du L'IA noir");
        } else {
            System.out.println("Victoire du L'IA blanc");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("    BIENVENUE AU JEU D'ORTHELLO    ");
        System.out.println("====================================");
        System.out.println("1. Humain vs Humain");
        System.out.println("2. Humain vs IA");
        System.out.println("3. IA vs IA");
        System.out.println("0. Quitter");
        System.out.print("Choisissez une option: ");

        int choix = scanner.nextInt();
        boolean elagage = false;
        int profondeur = 4;

        switch (choix) {
            case 1:
                jeuEntreDeuxHumaines();
                break;
            case 2:
                elagage = demanderElagage(scanner);
                profondeur = demanderProfondeur(scanner);
                jeuEntreHumaineEtMachine(elagage, profondeur);
                break;
            case 3:
                elagage = demanderElagage(scanner);
                profondeur = demanderProfondeur(scanner);
                jeuEntreDeuxMachines(elagage, profondeur);
                break;
            case 0:
                System.out.println("Au revoir, Merci d'avoir joué !");
                break;
            default:
                System.out.println("Option invalide. Relancez le programme.");
        }

        scanner.close();
    }


    public static boolean demanderElagage(Scanner scanner) {
        System.out.println("Souhaitez-vous que l'IA utilise l'élagage alpha-bêta ? (o/n)");
        char reponse = scanner.next().toLowerCase().charAt(0);
        return reponse == 'o';
    }

    public static int demanderProfondeur(Scanner scanner) {
        System.out.println("Quelle profondeur souhaitez-vous utiliser pour l'IA ?");
        System.out.print("👉 Entrez un entier positif (ex: 4): ");
        int profondeur = scanner.nextInt();
        while (profondeur <= 0) {
            System.out.print("Veuillez entrer un entier **positif** pour la profondeur: ");
            profondeur = scanner.nextInt();
        }
        return profondeur;
    }



}
