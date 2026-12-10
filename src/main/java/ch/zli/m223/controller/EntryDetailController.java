package ch.zli.m223.controller;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import ch.zli.m223.dto.EntryDetailDto;
import ch.zli.m223.service.EntryService;

@Path("/entry-details")
@Produces(MediaType.APPLICATION_JSON)
public class EntryDetailController {

    @Inject
    EntryService entryService;

    @GET
    public List<EntryDetailDto> index() {
        return entryService.findAllDetails();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        EntryDetailDto entry = entryService.findDetailById(id);

        if (entry == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(entry).build();
    }
}