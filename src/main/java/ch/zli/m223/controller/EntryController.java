package ch.zli.m223.controller;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import ch.zli.m223.dto.EntryDTO;
import ch.zli.m223.model.Entry;
import ch.zli.m223.service.EntryService;

import jakarta.ws.rs.PUT;
import jakarta.ws.rs.PathParam;

@Path("/entries")
@Tag(name = "Entries", description = "Handling of entries")
public class EntryController {

    @Inject
    EntryService entryService;

   @GET
@Produces(MediaType.APPLICATION_JSON)
@Operation(summary = "Index all Entries.", description = "Returns a list of all entries.")
public List<EntryDTO> index() {
    return entryService.findAll();
}

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Creates a new entry.", description = "Creates a new entry and returns the newly added entry.")
    public Entry create(@Valid EntryDTO entryDTO) {
        return entryService.createEntry(entryDTO);
    }

        @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Entry update(@PathParam("id") Long id, @Valid EntryDTO entryDTO) {
        return entryService.updateEntry(id, entryDTO);
    }
}