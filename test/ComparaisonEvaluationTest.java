import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComparaisonEvaluationTest {

    @Test
    public void test() {

        Eval0 eval0A = new Eval0Coefficient();
        Eval0 eval0B = new Eval0PotentielCoup();
        ComparaisonEvaluation0 comparer = new ComparaisonEvaluation0();
        comparer.comparaisonParProfondeur(eval0A,  eval0B,4);

    }

}