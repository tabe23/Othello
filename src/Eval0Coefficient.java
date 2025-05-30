import static java.lang.Math.abs;

public class Eval0Coefficient extends Eval0{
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

        for (int l = 0 ; l<8 ; l++ ){
            for (int c = 0 ; c<8 ; c++ ){
                int coeff = 1 + abs(l - 3) + abs(c - 3); // Plus on est loin du centre plus de coefficient est grand
                if (etat.getEtat()[l][c]==nomJoueur1){
                    j1 += coeff;
                }else if (etat.getEtat()[l][c] == nomJoueur2){
                    j2 += coeff;
                }
            }
        }
        return j1-j2;
    }

    @Override
    public String getNom() {
        return "Eval0Coefficient";
    }
}
