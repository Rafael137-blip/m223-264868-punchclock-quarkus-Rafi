package ch.zli.m223.controller;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import ch.zli.m223.model.Tag;
import ch.zli.m223.service.TagService;

@Path("/tags")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TagController {

    @Inject
    TagService tagService;

    @GET
    public List<Tag> index() {
        return tagService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Tag tag = tagService.findById(id);

        if (tag == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(tag).build();
    }

    @POST
    public Tag create(Tag tag) {
        return tagService.createTag(tag);
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Tag updatedTag) {
        Tag tag = tagService.updateTag(id, updatedTag);

        if (tag == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(tag).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = tagService.deleteTag(id);

        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();
    }
}