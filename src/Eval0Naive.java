public class Eval0Naive extends Eval0{


    @Override
    public int eval0(Etat etat, Joueur joueur) {
        int j1 =0;
        int j2 = 0;
        if (joueur.getNom()=='N'){
            j1 = etat.getNombreDeCasesNoir();
            j2 = etat.getNombreDeCaseBlanc();
        }else {
            j2 = etat.getNombreDeCasesNoir();
            j1 = etat.getNombreDeCaseBlanc();
        }
        return j1-j2;
    }
    @Override
    public String getNom(){
        return "Eval0Naive";
    }
}
