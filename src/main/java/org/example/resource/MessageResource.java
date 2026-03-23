package org.example.resource;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.example.dto.MessageResponse;
import org.example.model.MessageRequest;
import org.example.service.MessagePublisherService;
import io.smallrye.common.annotation.RunOnVirtualThread;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

@Path("/api/messages")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RunOnVirtualThread
public class MessageResource {

    private static final Logger LOG = Logger.getLogger(MessageResource.class);

    @Inject
    MessagePublisherService publisherService;
    @POST
    public Response publishMessage(@NotNull @Valid MessageRequest request) {
        LOG.infof("Received request on virtual thread: %s", Thread.currentThread());
        MessageResponse response = publisherService.publishMessage(request);

        if (response.isSuccess()) {
            return Response.status(Response.Status.OK)
                    .entity(response)
                    .build();
        } else {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(response)
                    .build();
        }
    }
}