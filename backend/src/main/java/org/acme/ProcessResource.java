package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestSseElementType;
import io.smallrye.mutiny.Multi;

@Path("/process")
public class ProcessResource {

    @Inject
    ProcessService service;

    @GET
    @Path("/{id}/stream")
    @Produces(MediaType.SERVER_SENT_EVENTS)
    @RestSseElementType("application/json")
    public Multi<ProcessStatus> stream(@PathParam("id") String processId) {
        return service.streamProcess(processId);
    }
}

