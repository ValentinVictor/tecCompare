package net.vproject.check;

import java.util.*;
import java.util.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import net.vproject.check.model.MValue;
import net.vproject.check.model.Metrik;
import net.vproject.check.model.Metriken;
import net.vproject.check.model.Metrvalues;

@ApplicationScoped
@Path("/metriken")
public class MetrikenApi {
    private static final Logger LOGGER = Logger.getLogger(MetrikenApi.class.getName());
    @Inject
    EntityManager em;
    private Set<Metriken> metriken = Collections.synchronizedSet(new LinkedHashSet<>());

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response last() {
        List<Metrik> lastMetrik = new ArrayList<>();
        List<Metriken> allMetrics = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
        for (Metriken one : allMetrics) {
            lastMetrik.add(one.getMetrik());
        }
        return Response.ok(lastMetrik).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/values")
    public Response getValues(@QueryParam("id") int id) {
        TypedQuery<Metrvalues> q = em.createNamedQuery("Metrvalues.getAll", Metrvalues.class);
        q.setParameter(1, id);
        List<Metrvalues> allValues = q.getResultList();
        Set<MValue> values = Collections.synchronizedSet(new LinkedHashSet<>());
        allValues.forEach(v -> values.add(new MValue(v.getPk().getMeasuretime(), v.getValue())));
        System.out.println(values.size() + " mvalue");
        return Response.ok(values).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/all")
    public Response all() {
        List<Metriken> entities = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
        metriken.addAll(entities);
        return Response.ok(metriken).build();
    }
}
