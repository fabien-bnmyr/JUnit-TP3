
package champollion;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

class EnseignantTest {

    @Test
    void testHeuresPrevues() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 2, 3, 4);

        assertEquals(9, e.heuresPrevues());
    }

    @Test
    void testHeuresPrevuesPourUE() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 2, 3, 4);

        assertEquals(9, e.heuresPrevuesPourUE(ue));
        assertEquals(0, e.heuresPrevuesPourUE(new UE("BDD")));
    }

    @Test
    void testAjouteEnseignement() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 2, 3, 4);
        e.ajouteEnseignement(ue, 1, 2, 0);

        assertEquals(13, e.heuresPrevuesPourUE(ue));
    }

    @Test
    void testEnSousService() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 0, 191, 0);
        assertTrue(e.enSousService());

        e.ajouteEnseignement(ue, 0, 1, 0);
        assertFalse(e.enSousService());
    }

    @Test
    void testAjouteIntervention() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 0, 10, 0);

        Intervention i = new Intervention(
            new Date(), 4, 8, ue,
            TypeIntervention.TD, new Salle("A101", 30)
        );

        e.ajouteIntervention(i);

        assertEquals(6, e.resteAPlanifier(ue, TypeIntervention.TD));
    }

    @Test
    void testAjouteInterventionDepassement() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 0, 5, 0);

        Intervention i = new Intervention(
            new Date(), 6, 8, ue,
            TypeIntervention.TD, new Salle("A101", 30)
        );

        assertThrows(IllegalArgumentException.class,
            () -> e.ajouteIntervention(i));
    }

    @Test
    void testResteAPlanifierInterventionAnnulee() {
        Enseignant e = new Enseignant("Dupont", "dupont@test.fr");
        UE ue = new UE("UML");

        e.ajouteEnseignement(ue, 0, 10, 0);

        Intervention i = new Intervention(
            new Date(), 4, 8, ue,
            TypeIntervention.TD, new Salle("A101", 30)
        );

        i.setAnnulee();
        e.ajouteIntervention(i);

        assertEquals(10, e.resteAPlanifier(ue, TypeIntervention.TD));
    }
}