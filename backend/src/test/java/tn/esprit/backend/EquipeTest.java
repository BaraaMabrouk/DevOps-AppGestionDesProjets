
package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Projet;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class EquipeTest {

    @Test
    void testCreationEquipe() {
        Equipe equipe = new Equipe();
        assertNotNull(equipe);
    }

    @Test
    void testId() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        assertEquals(1L, equipe.getId());
    }

    @Test
    void testNom() {
        Equipe equipe = new Equipe();
        equipe.setNom("Equipe DevOps");
        assertEquals("Equipe DevOps", equipe.getNom());
    }

    @Test
    void testSpecialite() {
        Equipe equipe = new Equipe();
        equipe.setSpecialite("Informatique");
        assertEquals("Informatique", equipe.getSpecialite());
    }

    @Test
    void testModificationNom() {
        Equipe equipe = new Equipe();
        equipe.setNom("Equipe A");
        equipe.setNom("Equipe B");

        assertEquals("Equipe B", equipe.getNom());
    }

    @Test
    void testModificationSpecialite() {
        Equipe equipe = new Equipe();
        equipe.setSpecialite("Web");
        equipe.setSpecialite("DevOps");

        assertEquals("DevOps", equipe.getSpecialite());
    }

    @Test
    void testAffectationEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        equipe.setEntreprise(entreprise);

        assertSame(entreprise, equipe.getEntreprise());
    }

    @Test
    void testModificationEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise1 = new Entreprise();
        Entreprise entreprise2 = new Entreprise();

        equipe.setEntreprise(entreprise1);
        equipe.setEntreprise(entreprise2);

        assertSame(entreprise2, equipe.getEntreprise());
    }

    @Test
    void testInitialisationProjets() {
        Equipe equipe = new Equipe();

        assertNotNull(equipe.getProjets());
        assertTrue(equipe.getProjets().isEmpty());
    }

    @Test
    void testAjoutProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();

        equipe.getProjets().add(projet);

        assertEquals(1, equipe.getProjets().size());
        assertTrue(equipe.getProjets().contains(projet));
    }

    @Test
    void testSuppressionProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();

        equipe.getProjets().add(projet);
        equipe.getProjets().remove(projet);

        assertTrue(equipe.getProjets().isEmpty());
    }

    @Test
    void testBuilder() {
        Entreprise entreprise = new Entreprise();

        Equipe equipe = Equipe.builder()
                .id(1L)
                .nom("Equipe DevOps")
                .specialite("Informatique")
                .entreprise(entreprise)
                .projets(new ArrayList<>())
                .build();

        assertEquals(1L, equipe.getId());
        assertEquals("Equipe DevOps", equipe.getNom());
        assertEquals("Informatique", equipe.getSpecialite());
        assertSame(entreprise, equipe.getEntreprise());
        assertTrue(equipe.getProjets().isEmpty());
    }
}
