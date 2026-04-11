package net.vproject.check;

import java.util.*;
import java.util.logging.Logger;
import java.util.List;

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
import net.vproject.check.model.*;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@ApplicationScoped
@Path("/metriken")
@Schema(name = "API für Zugriff auf Metriken")
public class MetrikenApi {
    private static final Logger LOGGER = Logger.getLogger(MetrikenApi.class.getName());
    @Inject
    EntityManager em;
    private Set<Metriken> metriken = Collections.synchronizedSet(new LinkedHashSet<>());


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "liefert zu jeder Metrik den letzten Wert", description = "")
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
    @Operation(summary = "gibt alle Werte zu einer bestimmtem Metrik", description = "")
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
    @Operation(summary = "liefert alle verfügbaren Metriken, ohne Werte", description = "")
    public Response all() {
        List<Metriken> entities = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
        metriken.addAll(entities);
        return Response.ok(metriken).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/goals")
    @Operation(summary = "liefert alle Ziele zu allen Metriken", description = "zu jeder Metrik können mehrere  Ziele ,jeweils mit Zeitpunkt, definiert werden")
    public Response goals() {
        List<MetrGoals> entities = em.createNamedQuery("MetrGoals.findAll", MetrGoals.class).getResultList();
        Set<MetrGoals> goals = Collections.synchronizedSet(new LinkedHashSet<>());
        return Response.ok(goals).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/comments")
    @Operation(summary = "liefert alle Kommentare zu allen Metrikvalues", description = "manchmal ist es notwendig, einen metrikwert mit einem Kommentar zu versehen")
    public Response comments() {
        List<MetrComment> entities = em.createNamedQuery("MetrComment.findAll", MetrComment.class).getResultList();
        // metriken.addAll(entities);
        return Response.ok(entities).build();
    }
}
