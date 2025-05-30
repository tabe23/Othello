public class Eval0PotentielCoup extends  Eval0{
    @Override
    public int eval0(Etat etat, Joueur joueur) {
        char nomJoueur1 = joueur.getNom();
        char nomJoueur2 = ' ';
        if(nomJoueur1=='B'){
            nomJoueur2 = 'N';
        }else{
            nomJoueur2 = 'B';
        }
        int j1 = 0;
        int j2 = 0;
        boolean[][] parcourus = new boolean[8][8]; //Stock les coups déjà joués
        for(int i=0; i<8; i++){
            for(int j=0; j<8; j++){
                if(etat.getEtat()[i][j]==nomJoueur1){
                    j1 += caseLibre(etat,i,j,parcourus);
                } else if (etat.getEtat()[i][j]==nomJoueur2) {
                    j2 += caseLibre(etat,i,j,parcourus);
                }
            }
        }
        return j1-j2;
    }

    /**
     * Compte les cases vides autour de (i,j)
     * @param etat etat plateau
     * @param i ligne
     * @param j colonne
     * @param parcourus cases déjà visitées
     * @return nombre de cases vide autour de (i,j)
     */
    private int caseLibre(Etat etat, int i, int j, boolean[][] parcourus){
        int compteur = 0;
        //On parcours toutes les cases auteur de (i,j) donc (i-1,j-1),(i-1,j)...
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                if(x==0 && y==0){ //On ne vérifie pas la case (i,j) car c'est une déjà jouées
                    continue;
                }
                int borneHorizontale = i+x;
                int borneVerticale = j+y;
                if(borneHorizontale <0 || borneHorizontale>=8 || borneVerticale<0 || borneVerticale>=8){ //Si on arrive au borde on skip aussi
                    continue;
                }
                if(etat.getEtat()[borneHorizontale][borneVerticale]=='.' && !parcourus[borneHorizontale][borneVerticale]){
                    compteur++;
                    parcourus[borneHorizontale][borneVerticale] = true;
                }
            }
        }
        return compteur;
    }

    @Override
    public String getNom() {
        return "Eval 0 Potentiel Coup";
    }
}
