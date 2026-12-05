
package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.ProjetDetaille;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ProjetTest {

    @Test
    void testCreationProjet() {
        Projet projet = new Projet();
        assertNotNull(projet);
    }

    @Test
    void testId() {
        Projet projet = new Projet();
        projet.setId(1L);
        assertEquals(1L, projet.getId());
    }

    @Test
    void testSujet() {
        Projet projet = new Projet();
        projet.setSujet("Projet DevOps");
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
    void testModificationId() {
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setId(2L);
        assertEquals(2L, projet.getId());
    }

    @Test
    void testInitialisationEquipes() {
        Projet projet = new Projet();
        assertNotNull(projet.getEquipes());
        assertTrue(projet.getEquipes().isEmpty());
    }

    @Test
    void testInitialisationProjetsDetailles() {
        Projet projet = new Projet();
        assertNotNull(projet.getProjetsDetailles());
        assertTrue(projet.getProjetsDetailles().isEmpty());
    }

    @Test
    void testAjoutEquipe() {
        Projet projet = new Projet();
        Equipe equipe = new Equipe();

        projet.getEquipes().add(equipe);

        assertEquals(1, projet.getEquipes().size());
        assertTrue(projet.getEquipes().contains(equipe));
    }

    @Test
    void testSuppressionEquipe() {
        Projet projet = new Projet();
        Equipe equipe = new Equipe();

        projet.getEquipes().add(equipe);
        projet.getEquipes().remove(equipe);

        assertTrue(projet.getEquipes().isEmpty());
    }

    @Test
    void testAjoutProjetDetaille() {
        Projet projet = new Projet();
        ProjetDetaille detail = new ProjetDetaille();

        projet.getProjetsDetailles().add(detail);

        assertEquals(1, projet.getProjetsDetailles().size());
        assertTrue(projet.getProjetsDetailles().contains(detail));
    }

    @Test
    void testSuppressionProjetDetaille() {
        Projet projet = new Projet();
        ProjetDetaille detail = new ProjetDetaille();

        projet.getProjetsDetailles().add(detail);
        projet.getProjetsDetailles().remove(detail);

        assertTrue(projet.getProjetsDetailles().isEmpty());
    }

    @Test
    void testBuilder() {
        Projet projet = Projet.builder()
                .id(1L)
                .sujet("Projet Jenkins")
                .equipes(new ArrayList<>())
                .projetsDetailles(new ArrayList<>())
                .build();

        assertEquals(1L, projet.getId());
        assertEquals("Projet Jenkins", projet.getSujet());
        assertTrue(projet.getEquipes().isEmpty());
        assertTrue(projet.getProjetsDetailles().isEmpty());
    }
}
