public class Eval0Parametrable extends Eval0{
    private double[] poids;

    public Eval0Parametrable(double[] poids) {
        this.poids = poids;
    }

    /**
     * Calcule l'évaluation de l'état pour le joueur selon un coefficient au hasard dans poids
     * @param etat
     * @param joueur
     * @return
     */
    @Override
    public int eval0(Etat etat, Joueur joueur) {
        char nomJoueur1 = joueur.getNom();
        char nomJoueur2 = ' ';
        if(nomJoueur1=='B'){
            nomJoueur2 = 'N';
        }else{
            nomJoueur2 = 'B';
        }
        double somme = 0; // Evaluation to total de l'état actuel
        int indiceCoeff = 0;
        for (int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++){
                if(etat.getEtat()[i][j]==nomJoueur1){
                    somme+=poids[indiceCoeff]; //on ajoute le coefficient pour le joueur comme dans les jeux à deux joueur dans le cours
                }else if(etat.getEtat()[i][j]==nomJoueur2){
                    somme -=poids[indiceCoeff]; //On soustrait le coefficient si c'est l'adversaire
                }
                indiceCoeff++;
            }
        }
        int arrondi = (int)somme;
        return arrondi; //On renvoie l'évaluation totale en entier
    }

    @Override
    public String getNom() {
        return "Eval0Parametrable";
    }
}
