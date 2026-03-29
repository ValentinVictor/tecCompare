package net.vproject.check.model;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@QuarkusTest
public class TestMetrikenIT {
    @Inject
    EntityManager em;
@Test
public void metriken(){
    List<Metriken> entities = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
    assertTrue(entities.size() > 0);
}
@Test
public void metrik(){
    List<Metriken> entities = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
    for(Metriken one: entities) {
        System.out.println(one.getMetrik());
    }
    assertTrue(entities.size() > 0);
}
    @Test
    public void showValues() {
        List<Metriken> entities = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
        assertTrue(entities.size() > 0);
        Metriken one = entities.get(0);
        List<Metrvalues> values = one.getMetrvaluesList();
        for (Metrvalues val : values) {
            System.out.println(val);
        }
    }
}
