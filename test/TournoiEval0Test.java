import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TournoiEval0Test {
    @Test
    void tournoiEval0() {
        int nbCoeff = 64; // 1 par case
        int p = 2048 ; // 8 joueurs
        int profondeur = 2 ;

        TournoiEval0 tournoi = new TournoiEval0(nbCoeff, p, profondeur);
        double[]  gagnant = tournoi.tournoiEval();
        System.out.println(Arrays.toString(gagnant));
    }
}