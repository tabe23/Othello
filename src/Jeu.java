import java.util.ArrayList;

public class Jeu {
    private Etat grille = new Etat(); ;
    private Joueur noir;
    private Joueur blanc;
    private ArrayList<int[]> CoupsPossibles;
    private Eval0 eval0Noir;
    private Eval0 eval0Blanc;
    private int profondeur;



    /**
     * Constructeur
     */
    public Jeu() {
        initGrille();
        this.noir = new JoueurNoir();
        this.blanc =new JoueurBlanc();
        CoupsPossibles = new ArrayList<>();
        noir.setJoueurQuiJoue(true);
        blanc.setJoueurQuiJoue(false);
    }


    /**
     * Constructeur copie
     */
    public Jeu(Jeu autre) {
        // Copy the Etat
        this.grille = new Etat(autre.grille);

        // Copy the players
        this.noir = (autre.noir != null) ? new JoueurNoir((JoueurNoir) autre.noir) : null;
        this.blanc = (autre.blanc != null) ? new JoueurBlanc((JoueurBlanc) autre.blanc) : null;

        // Deep copy of the list of possible moves
        this.CoupsPossibles = new ArrayList<>();
        for (int[] move : autre.CoupsPossibles) {
            this.CoupsPossibles.add(new int[]{move[0], move[1]});
        }
    }


    public Jeu(Eval0 iaNoir,Eval0 iaBlanc, int profondeur){
        this(); //Appel constructeur par défaut
        this.eval0Blanc = iaBlanc;
        this.profondeur = profondeur;
        this.eval0Noir = iaNoir;

    }
    /**
     * Function pour afficher le grille
     */
    public void afficherGrilleDuJeu(){
        grille.afficherEtat();
    }

    public Etat getGrille() {
        return grille;
    }

    public Joueur getNoir() {
        return noir;
    }

    public Joueur getBlanc() {
        return blanc;
    }

    /**
     * Function pour initialiser le grille
     */
    private void initGrille(){
        grille.modifEtat(3,3,'B');
        grille.modifEtat(3,4,'N');
        grille.modifEtat(4,3,'N');
        grille.modifEtat(4,4,'B');
    }

    /**
     * Function pour modifier une case du grille
     */
    public void modifGrille(int ligne,int column){
       grille.setNombreDeSucc(getNbCoupsPossibles());
        grille.setNombreDeSuccAdv(simulerEtatPourAvoirnombreDeSuccesurs(this));
        if (estIllicite(ligne, column)) { // Cas où on veut joueur un coup illicite
            return;
        }
        char caractere= getTourJoueur();
        grille.modifEtat(ligne, column, caractere);
        switchPion(ligne, column);

        switchTour(); //switch tour du joueur
    }

    /**
     * Function pour determiner si un cas est vide ou pas
     */
    public boolean estCaseVide(int l, int c) {
        return grille.getEtat()[l][c] == '.';
    }

    /**
     * Vérifie si un coup est non valide selon le joueur courant.
     * Retourne true si le coup est illicite, false sinon.
     */
    public boolean estIllicite(int l, int c) {
        // Case hors matrice ou déjà occupée
        if (l < 0 || l >= 8 || c < 0 || c >= 8 || !estCaseVide(l, c)) {
            return true;
        }

        char couleur = (getTourJoueur() == 'N') ? 'N' : 'B';
        char adversaire = (couleur == 'N') ? 'B' : 'N';

        // Gauche
        for (int i = 1; i < 8; i++) {
            if (c - i < 0) break;  // Cas où on arrive a la fin de la matrice
            char curr = grille.getEtat()[l][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;  // cas ou on a pas de pion de couleur opposé
            if (curr == couleur) {  // cas où on revient sur un pion de notre couleur
                if (i > 1) return false; //Cas où il y a au moins une pièce adverse
                else break;
            }
        }

        // Droite
        for (int i = 1; i < 8; i++) {
            if (c + i > 7) break;
            char curr = grille.getEtat()[l][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas
        for (int i = 1; i < 8; i++) {
            if (l + i > 7) break;
            char curr = grille.getEtat()[l + i][c];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut
        for (int i = 1; i < 8; i++) {
            if (l - i < 0) break;
            char curr = grille.getEtat()[l - i][c];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut à gauche
        for (int i = 1; i < 8; i++) {
            if (l - i < 0 || c - i < 0) break;
            char curr = grille.getEtat()[l - i][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut à droite
        for (int i = 1; i < 8; i++) {
            if (l - i < 0 || c + i > 7) break;
            char curr = grille.getEtat()[l - i][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas à gauche
        for (int i = 1; i < 8; i++) {
            if (l + i > 7 || c - i < 0) break;
            char curr = grille.getEtat()[l + i][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas à droite
        for (int i = 1; i < 8; i++) {
            if (l + i > 7 || c + i > 7) break;
            char curr = grille.getEtat()[l + i][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        return true;
    }


    /**
     * Change les pions adverses encerclés par le pion placé en (l, c)
     * selon la règle d'encerclement simple (un pion adverse adjacent
     * suivi par un pion du joueur courant dans la même direction).
     */
    public void switchPion(int l, int c) {
        char joueur;
        char adversaire;
        if (getTourJoueur() == 'N') {
            joueur = 'N';
            adversaire = 'B';
        } else {
            joueur = 'B';
            adversaire = 'N';
        }

        ArrayList<int[]> aSwitcher = new ArrayList<>();

        // Gauche
        for (int i = 1; i < 8; i++) {
            int col = c - i;
            if (col < 0) break;
            if (grille.getEtat()[l][col] == adversaire) {
                aSwitcher.add(new int[]{l, col});
            } else if (grille.getEtat()[l][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Droite
        for (int i = 1; i < 8; i++) {
            int col = c + i;
            if (col > 7) break;
            if (grille.getEtat()[l][col] == adversaire) {
                aSwitcher.add(new int[]{l, col});
            } else if (grille.getEtat()[l][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            if (row < 0) break;
            if (grille.getEtat()[row][c] == adversaire) {
                aSwitcher.add(new int[]{row, c});
            } else if (grille.getEtat()[row][c] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            if (row > 7) break;
            if (grille.getEtat()[row][c] == adversaire) {
                aSwitcher.add(new int[]{row, c});
            } else if (grille.getEtat()[row][c] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut àGauche
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            int col = c - i;
            if (row < 0 || col < 0) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut à Droite
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            int col = c + i;
            if (row < 0 || col > 7) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas à Gauche
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            int col = c - i;
            if (row > 7 || col < 0) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas à Droite
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            int col = c + i;
            if (row > 7 || col > 7) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
    }



    /**
     * Parcours toute la matrice stock tous les coups possibles pour le joueur actuel
     *sous la forme d'un couple 2D (l,c)
     */
    private void calculCoupPossibles(){
        CoupsPossibles.clear();
        for (int l=0; l<8 ; l++){
            for (int c=0; c<8; c++){
                if(!estIllicite(l,c)){ // Si coup licite on stock (l,c) dans coup
                    CoupsPossibles.add(new int[]{l,c});
                }
            }
        }
    }

    /**
     * Calcul les coups possible et les renvoie
     * @return tableau 2D des coups possibles
     */
    public ArrayList<int[]> getCoupsPossibles() {
        calculCoupPossibles();
        return CoupsPossibles;
    }

    /**
     * Calcul le nombre d'ensemble de successeurs
     */
    public int getNbCoupsPossibles() {
        calculCoupPossibles();
        return CoupsPossibles.size();
    }


    /**
     * Function to string pour agfficher les successeurs
     */
    public void afficherCoupPossible(){
        System.out.print("Coups Possibles à jouer: ");
        for(int[] c : getCoupsPossibles()){
            System.out.print("(" + c[0] + "," +c[1] + ")");
            //grille[c[0]][c[1]] = '*';
        }
    }

    /**
     * Fonction pour avoir le joueur qui jour(son tour)
     * @return
     */
    public char getTourJoueur() {
        if(noir.isJoueurQuiJoue()){
            return 'N';
        }
        else{
            return 'B';
        }
    }

    /**
     * Fonction pour changer le tour du joueur.
     * Inverse les états de isJoueurQuiJoue() pour noir et blanc.
     */
    private void switchTour() {
        if (noir.isJoueurQuiJoue()) {
            noir.setJoueurQuiJoue(false);
            blanc.setJoueurQuiJoue(true);
        } else if (blanc.isJoueurQuiJoue()) {
            blanc.setJoueurQuiJoue(false);
            noir.setJoueurQuiJoue(true);
        }
    }

    /**
     * Eval0 renvoie un score évaluant l'état actuel
     * @param etat l'état du jeu
     * @param player le joueur actuel
     * @return la différence de score entre le joueur et son adversaire
     */
    private int eval0(Etat etat, Joueur player) {
        int pionJoueur;
        int pionAdversaire;

        if (player.getNom() == 'N') {
            pionJoueur = etat.getNombreDeCasesNoir();
            pionAdversaire = etat.getNombreDeCaseBlanc();
        } else {
            pionJoueur = etat.getNombreDeCaseBlanc();
            pionAdversaire = etat.getNombreDeCasesNoir();
        }

        return pionJoueur - pionAdversaire;
    }

    /**
     * Fonction qui renvoie le meilleur coup a jouer selon un etat du jeu
     * @param profondeur le nombre de coups en avance
     * @return
     */
    public int[] minimax(int profondeur) {
        ArrayList<int[]> successeurs = getCoupsPossibles();
        int scoreMax = Integer.MIN_VALUE;
        int[] meilleurEtat = new int[0];

        for (int[] coord : successeurs) {
            Jeu copie = simulerEtat(this,coord);
            int score = evaluation(profondeur, copie);
            if (score >= scoreMax) {
                meilleurEtat = new int[]{coord[0], coord[1]};
                scoreMax = score;
            }
        }
        return meilleurEtat;
    }


    /**
     * applique un coup sur un état (Jeu) donné et renvoie le nouvel état(jeu) résultant.
     * @param jeu L'état de départ
     * @param coord Les coordonnées du coup
     * @return Un nouvel état résultant après avoir joué le coup
     */
    private Jeu simulerEtat(Jeu jeu, int[] coord) {
        // Copier l'état pour ne pas modifier l'original
        Jeu nouvelEtat = new Jeu(jeu);

        int ligne = coord[0];
        int colonne = coord[1];

        // Appliquer le coup
        nouvelEtat.modifGrille(ligne, colonne);

        return nouvelEtat;
    }

    /**
     * Fonction pour simuler un etat pour avoir le nombre de successeurs de jouer adversaire
     */
    private int simulerEtatPourAvoirnombreDeSuccesurs(Jeu jeu) {
        // modifier le joueur qui joue
        jeu.switchTour();
        Jeu nouvelEtat = new Jeu(jeu);

        return nouvelEtat.getNbCoupsPossibles();
    }

    /**
     * Évalue récursivement un jeu
     * @param profondeur La profondeur maximale de recherche
     * @param jeu Le jeu actuel à évaluer
     * @return Le score d'évaluation
     */
    public int evaluation(int profondeur, Jeu jeu) {
        Etat etat = jeu.getGrille();

        // Cas terminal : victoire, défaite ou nul
        if (jeu.getTourJoueur() == 'N' && jeu.getNbCoupsPossibles() == 0 ) {
            if (etat.getNombreDeCasesNoir() > etat.getNombreDeCaseBlanc()) {
                return Integer.MAX_VALUE;
            } else if (etat.getNombreDeCasesNoir() < etat.getNombreDeCaseBlanc()) {
                return Integer.MIN_VALUE;
            } else {
                return 0;
            }
        }

        // cas de base
        if (profondeur == 0) {
            if(getTourJoueur()=='N'){
                return eval0Noir.eval0(etat,noir);
            }else {
                return eval0Blanc.eval0(etat,blanc);
            }
        }

        ArrayList<int[]> successeurs = jeu.getCoupsPossibles();
        int bestScore;

        if (jeu.getTourJoueur() == 'N') {
            // Tour du joueur machine : maximiser
            bestScore = Integer.MIN_VALUE;
            for (int[] coord : successeurs) {
                Jeu nouveauJeu = simulerEtat(jeu, coord); // simuler le jeu
                int score = evaluation(profondeur - 1, nouveauJeu);
                bestScore = Math.max(bestScore, score);
            }
        } else {
            // Tour de l'adversaire : minimiser
            bestScore = Integer.MAX_VALUE;
            for (int[] coord : successeurs) {
                Jeu nouveauJeu = simulerEtat(jeu, coord); // simuler le jeu
                int score = evaluation(profondeur - 1, nouveauJeu);
                bestScore = Math.min(bestScore, score);
            }
        }

        return bestScore;
    }

    /**
     * Function pour afficher le meilleur coup possible
     * admettons le joueur Noir est assisté(IA)
     */
    public void afficherBestCoup(){
        int[] best = minimax(4);
        if (getTourJoueur() == 'N'){
            System.out.println("Meilleure Coup possible de jouer est: (" + best[0] + "," + best[1] + ")");
        }
    }

    /**
     * Function pour afficher le meilleur coup possible
     * admettons le joueur Noir est assisté(IA)
     */
    public void afficherBestCoupAvecElagage(){
        int[] best = minimax_avec_elagage(4);
        if (getTourJoueur() == 'N'){
            System.out.println("Meilleure Coup(avec Elagage) possible de jouer est: (" + best[0] + "," + best[1] + ")");
        }
    }

    public int evaluation_alpha_beta(int profondeur, Jeu jeu, int alpha, int beta) {
        Etat etat = jeu.getGrille();

        // Cas terminal : victoire, défaite ou nul
        if (jeu.getTourJoueur() == 'N' && jeu.getNbCoupsPossibles() == 0) {
            if (etat.getNombreDeCasesNoir() > etat.getNombreDeCaseBlanc()) return Integer.MAX_VALUE;
            if (etat.getNombreDeCasesNoir() < etat.getNombreDeCaseBlanc()) return Integer.MIN_VALUE;
            return 0;
        }

        if (profondeur == 0) {
            if(getTourJoueur()=='N'){
                return eval0Noir.eval0(etat,noir);
            }else {
                return eval0Blanc.eval0(etat,blanc);
            }
        }

        ArrayList<int[]> successeurs = jeu.getCoupsPossibles();

        if (jeu.getTourJoueur() == 'N') {
            int scoreMax = Integer.MIN_VALUE;
            for (int[] coord : successeurs) {
                Jeu copie = simulerEtat(jeu, coord);
                int score = evaluation_alpha_beta(profondeur - 1, copie, alpha, beta);
                scoreMax = Math.max(scoreMax, score);
                alpha = Math.max(alpha, scoreMax);
                if (alpha >= beta) break; // coupure bêta
            }
            return scoreMax;
        } else {
            int scoreMin = Integer.MAX_VALUE;
            for (int[] coord : successeurs) {
                Jeu copie = simulerEtat(jeu, coord);
                int score = evaluation_alpha_beta(profondeur - 1, copie, alpha, beta);
                scoreMin = Math.min(scoreMin, score);
                beta = Math.min(beta, scoreMin);
                if (beta <= alpha) break; // coupure alpha
            }
            return scoreMin;
        }
    }

    public int[] minimax_avec_elagage(int profondeur) {
        ArrayList<int[]> successeurs = getCoupsPossibles();
        int scoreMax = Integer.MIN_VALUE;
        int[] meilleurCoup = new int[0];
        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        for (int[] coord : successeurs) {
            Jeu copie = simulerEtat(this, coord);
            int score = evaluation_alpha_beta(profondeur, copie, alpha, beta);
            if (score > scoreMax) {
                scoreMax = score;
                meilleurCoup = new int[]{coord[0], coord[1]};
            }
            alpha = Math.max(alpha, scoreMax);
        }

        return meilleurCoup;
    }

    /**
     * Simule le jeu entre 2 IA avec eval0 chosit dans le constructeur
     */
    public void jouerIa(){
       while (true){
           ArrayList<int[]> successeurs = getCoupsPossibles();
           if(successeurs.isEmpty()) {break;} //0 successeurs = partie finie
           else {
               int[] coup = minimax_avec_elagage(profondeur);
               if (coup.length == 0) {break;} //Si minimax renvoie un tableau vide on quitte
               modifGrille(coup[0], coup[1]);
           }
       }

    }

    /**
     * Renvoie si le jeu est terminé
     */
    public boolean jeuTermine(){
        return getCoupsPossibles().isEmpty();
    }

}
