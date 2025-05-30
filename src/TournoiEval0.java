import java.util.ArrayList;
import java.util.List;

public class TournoiEval0 {

    private int n;
    private int p;
    private int profondeur;

    public TournoiEval0(int n, int p, int profondeur) {
        this.n = n;
        this.p = p;
        this.profondeur = profondeur;
    }

    /**
     * Génère une liste de p tableau de taille n remplie de valeur aléatoire entre [-1,1]
     * @return liste de tableau de coefficient
     */
    public List<double[]> genererCoeffHasard(){
        List<double[]> coeffs = new ArrayList<>(p);
        for (int i = 0; i < p; i++) {
            double[] lambda = new double[n];
            for (int j = 0; j < n; j++) {
                lambda[j] = (Math.random()*2)-1; //Coeff au hasard entre -1 et 1
            }
            coeffs.add(lambda);
        }
        return coeffs;
        }

    /**
     * Simule un tournoir entre p tableau de n valeurs aléatoire entre [-1,1] pour savoir lequel est le meilleur
     * @return
     */
    public double[] tournoiEval(){
        List<double[]> listLambda = genererCoeffHasard(); //genere le tableau
        while (listLambda.size() > 1){ //Parcours tant qu'il y a plus d'un joueur (tableau)
            List<double[]> tourSuivant = new ArrayList<>(); //Liste des tableaux qui passent au tour suivant
            for (int i = 0; i < listLambda.size(); i+=2) {
                double[] lamda1 = listLambda.get(i);
                double[] lamda2 = listLambda.get(i+1);
                Eval0 ia1 = new Eval0Parametrable(lamda1);
                Eval0 ia2 = new Eval0Parametrable(lamda2);
                ComparaisonEvaluation0 comparer = new ComparaisonEvaluation0(); //Simulation des partie entre les 2 tableaux choisi
                int resultat =  comparer.comparaison(ia1,ia2,profondeur);
                if(resultat >= 0 ){
                    tourSuivant.add(lamda1);
                } else {
                    tourSuivant.add(lamda2);
                }
            }
            listLambda = tourSuivant; //Celui qui gagne passe au tour suivant
        }
        return listLambda.getFirst(); //renvoie le dernier tableau restant donc le gagnant
        }


}
