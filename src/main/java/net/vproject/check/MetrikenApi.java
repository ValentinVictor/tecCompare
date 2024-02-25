package net.vproject.check;

import java.util.*;
import java.util.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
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
	public Response last()
	{
	    List<Metrik> lastMetrik= new ArrayList<>();
		List<Metriken> allMetrics = em.createNamedQuery("Metriken.findAll", Metriken.class).getResultList();
		for(Metriken one: allMetrics)
		{
			lastMetrik.add(one.getMetrik());
		}
		return Response.ok(lastMetrik).build();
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
