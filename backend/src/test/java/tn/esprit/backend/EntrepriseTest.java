
package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class EntrepriseTest {

    @Test
    void testCreationEntreprise() {
        Entreprise entreprise = new Entreprise();
        assertNotNull(entreprise);
    }

    @Test
    void testId() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        assertEquals(1L, entreprise.getId());
    }

    @Test
    void testNom() {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Esprit");
        assertEquals("Esprit", entreprise.getNom());
    }

    @Test
    void testAdresse() {
        Entreprise entreprise = new Entreprise();
        entreprise.setAdresse("Tunis");
        assertEquals("Tunis", entreprise.getAdresse());
    }

    @Test
    void testModificationNom() {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Ancienne entreprise");
        entreprise.setNom("Nouvelle entreprise");

        assertEquals("Nouvelle entreprise", entreprise.getNom());
    }

    @Test
    void testModificationAdresse() {
        Entreprise entreprise = new Entreprise();
        entreprise.setAdresse("Tunis");
        entreprise.setAdresse("Ariana");

        assertEquals("Ariana", entreprise.getAdresse());
    }

    @Test
    void testInitialisationEquipes() {
        Entreprise entreprise = new Entreprise();

        assertNotNull(entreprise.getEquipes());
        assertTrue(entreprise.getEquipes().isEmpty());
    }

    @Test
    void testAjoutEquipe() {
        Entreprise entreprise = new Entreprise();
        Equipe equipe = new Equipe();

        entreprise.getEquipes().add(equipe);

        assertEquals(1, entreprise.getEquipes().size());
        assertTrue(entreprise.getEquipes().contains(equipe));
    }

    @Test
    void testSuppressionEquipe() {
        Entreprise entreprise = new Entreprise();
        Equipe equipe = new Equipe();

        entreprise.getEquipes().add(equipe);
        entreprise.getEquipes().remove(equipe);

        assertTrue(entreprise.getEquipes().isEmpty());
    }

    @Test
    void testBuilder() {
        Entreprise entreprise = Entreprise.builder()
                .id(1L)
                .nom("Esprit")
                .adresse("Tunis")
                .equipes(new ArrayList<>())
                .build();

        assertEquals(1L, entreprise.getId());
        assertEquals("Esprit", entreprise.getNom());
        assertEquals("Tunis", entreprise.getAdresse());
        assertTrue(entreprise.getEquipes().isEmpty());
    }
}
