package org.epstesige.controller;

import org.epstesige.models.AnnuaireResponse;
import org.epstesige.repository.AnnuaireRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/annuaire-esige")
public class AnnuaireController {

    private final AnnuaireRepository annuaireRepository;

    @Inject
    public AnnuaireController(AnnuaireRepository annuaireRepository) {
        this.annuaireRepository = annuaireRepository;
    }

    @GET
    @Path("/filtreAnnuaire")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response getAnnuaireData(
            @QueryParam("provinceId") Long provinceId,
            @QueryParam("provedId") Long provedId,
            @QueryParam("sousProvedId") Long sousProvedId,
            @QueryParam("anneeId") Long anneeId) {

        try {
            AnnuaireResponse response = annuaireRepository.getAnnuaireData(provinceId, provedId, sousProvedId, anneeId);
            return Response.ok(response).build();
        } catch (WebApplicationException e) {
            return Response.status(e.getResponse().getStatus())
                    .entity(e.getMessage())
                    .build();
        }
    }
}