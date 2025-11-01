package org.epstesige.controller;

import java.net.URI;
import java.util.List;

import org.epstesige.models.NiveauEnseignement;
import org.epstesige.repositories.NiveauRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

public class NiveauResource {
    @Inject
    NiveauRepository repo;

    @GET
    public List<NiveauEnseignement> getAll() {
        return repo.listAll();
    }

    @GET
    @Path("{id}")
    public NiveauEnseignement getOne(@PathParam("id") Long id) {
        NiveauEnseignement n = repo.findById(id);
        if (n == null) throw new NotFoundException();
        return n;
    }

    @POST
    public Response create(NiveauEnseignement niveau, @Context UriInfo uriInfo) {
        repo.persist(niveau);
        URI uri = uriInfo.getAbsolutePathBuilder().path(String.valueOf(niveau.id)).build();
        return Response.created(uri).entity(niveau).build();
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = repo.deleteById(id);
        if (!deleted) throw new NotFoundException();
        return Response.noContent().build();
    }   
}
