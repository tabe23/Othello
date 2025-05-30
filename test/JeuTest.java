import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JeuTest {

    private Jeu jeu;

    @BeforeEach
    public void setUp() {
        jeu = new Jeu();
    }

    @Test
    public void testInitialGridSetup() {
        assertEquals('B', jeu.getGrille().getEtat()[3][3]);
        assertEquals('N', jeu.getGrille().getEtat()[3][4]);
        assertEquals('N', jeu.getGrille().getEtat()[4][3]);
        assertEquals('B', jeu.getGrille().getEtat()[4][4]);
        jeu.afficherGrilleDuJeu();
    }

    @Test
    public void testCaseVide() {
        assertTrue(jeu.estCaseVide(0, 0));
        assertFalse(jeu.estCaseVide(3, 3)); //B
        assertFalse(jeu.estCaseVide(3, 4)); //N
    }

    @Test
    public void testIlliciteMoveOnOccupiedOrOutOfBounds() {
        assertTrue(jeu.estIllicite(3, 3)); // déjà occupé
        assertTrue(jeu.estIllicite(-1, 0)); //hors grille
        assertTrue(jeu.estIllicite(8, 8)); //hors grille
    }

    @Test
    public void testValidMoveReturnsFalseIllicite() {
        assertFalse(jeu.estIllicite(2, 3)); //devrait être licite pour noir
    }

    @Test
    public void testSwitchPionChangesAdjacent() {

        // Place temporairement un pion pour test
        assertTrue(jeu.estCaseVide(2, 3));
        jeu.modifGrille(2, 3);
        jeu.switchPion(2, 3);

        //le pion blanc adjacent (3,3) doit devenir noir
        assertEquals('N', jeu.getGrille().getEtat()[3][3]);
    }

    @Test
    public void testGetCoupsPossiblesInitial() {
        ArrayList<int[]> coups = jeu.getCoupsPossibles();

        //4 coups possibles à letat initial
        assertEquals(4, coups.size());

        // Vérifie que (2,3) est bien dedans
        boolean contient23 = coups.stream().anyMatch(c -> c[0] == 2 && c[1] == 3);
        assertTrue(contient23);
    }
}
