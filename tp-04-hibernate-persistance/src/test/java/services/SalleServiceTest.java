package services;

import entities.Salle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SalleServiceTest {
    @Test
    public void testCreateSalle() {
        SalleService salleService = new SalleService();
        Salle salle = new Salle("S2", "Salle Réseau");
        boolean result = salleService.create(salle);
        Assertions.assertTrue(result, "La création de la salle doit réussir");
    }
}
