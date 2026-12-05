
package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ProjetDetailleTest {

    @Test
    void testCreationProjetDetaille() {
        ProjetDetaille detail = new ProjetDetaille();
        assertNotNull(detail);
    }

    @Test
    void testId() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        assertEquals(1L, detail.getId());
    }

    @Test
    void testDescription() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setDescription("Application de gestion");

        assertEquals("Application de gestion", detail.getDescription());
    }

    @Test
    void testTechnologie() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setTechnologie("Spring Boot");

        assertEquals("Spring Boot", detail.getTechnologie());
    }

    @Test
    void testCoutProvisoire() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setCoutProvisoire(5000.0);

        assertEquals(5000.0, detail.getCoutProvisoire(), 0.001);
    }

    @Test
    void testDateDebut() {
        ProjetDetaille detail = new ProjetDetaille();
        LocalDate date = LocalDate.of(2026, 12, 1);

        detail.setDateDebut(date);

        assertEquals(date, detail.getDateDebut());
    }

    @Test
    void testModificationDescription() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setDescription("Ancienne description");
        detail.setDescription("Nouvelle description");

        assertEquals("Nouvelle description", detail.getDescription());
    }

    @Test
    void testModificationTechnologie() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setTechnologie("Java");
        detail.setTechnologie("Spring Boot");

        assertEquals("Spring Boot", detail.getTechnologie());
    }

    @Test
    void testModificationCoutProvisoire() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setCoutProvisoire(5000.0);
        detail.setCoutProvisoire(7500.0);

        assertEquals(7500.0, detail.getCoutProvisoire(), 0.001);
    }

    @Test
    void testModificationDateDebut() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setDateDebut(LocalDate.of(2026, 12, 1));
        detail.setDateDebut(LocalDate.of(2026, 12, 15));

        assertEquals(
                LocalDate.of(2026, 12, 15),
                detail.getDateDebut()
        );
    }

    @Test
    void testAffectationProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();

        detail.setProjet(projet);

        assertSame(projet, detail.getProjet());
    }

    @Test
    void testModificationProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet1 = new Projet();
        Projet projet2 = new Projet();

        detail.setProjet(projet1);
        detail.setProjet(projet2);

        assertSame(projet2, detail.getProjet());
    }

    @Test
    void testBuilder() {
        Projet projet = new Projet();
        LocalDate date = LocalDate.of(2026, 12, 1);

        ProjetDetaille detail = ProjetDetaille.builder()
                .id(1L)
                .description("Application DevOps")
                .technologie("Spring Boot")
                .coutProvisoire(5000.0)
                .dateDebut(date)
                .projet(projet)
                .build();

        assertEquals(1L, detail.getId());
        assertEquals("Application DevOps", detail.getDescription());
        assertEquals("Spring Boot", detail.getTechnologie());
        assertEquals(5000.0, detail.getCoutProvisoire(), 0.001);
        assertEquals(date, detail.getDateDebut());
        assertSame(projet, detail.getProjet());
    }
}
