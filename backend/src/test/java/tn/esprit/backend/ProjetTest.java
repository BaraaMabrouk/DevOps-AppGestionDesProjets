package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.*;

class ProjetTest {

    @Test
    void testCreationProjet() {
        Projet projet = new Projet();

        projet.setId(1L);
        projet.setSujet("Projet DevOps");

        assertEquals(1L, projet.getId());
        assertEquals("Projet DevOps", projet.getSujet());
    }

    @Test
    void testModificationSujet() {
        Projet projet = new Projet();

        projet.setSujet("Ancien sujet");
        projet.setSujet("Nouveau sujet");

        assertEquals("Nouveau sujet", projet.getSujet());
    }

    @Test
    void testInitialisationListes() {
        Projet projet = new Projet();

        assertNotNull(projet.getEquipes());
        assertNotNull(projet.getProjetsDetailles());

        assertTrue(projet.getEquipes().isEmpty());
        assertTrue(projet.getProjetsDetailles().isEmpty());
    }
}