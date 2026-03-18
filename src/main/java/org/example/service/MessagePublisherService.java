package org.example.service;

import org.example.dto.MessageResponse;
import org.example.model.MessageRequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.jboss.logging.Logger;

import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class MessagePublisherService {

    private static final Logger LOG = Logger.getLogger(MessagePublisherService.class);

    @Inject
    @Channel("message-out")
    Emitter<MessageRequest> messageEmitter;

    public MessageResponse publishMessage(MessageRequest request) {
        long startTime = System.currentTimeMillis();

        try {
            LOG.infof("Publishing message with ID: %s", request.getId());

            CompletionStage<Void> sendFuture = messageEmitter.send(request)
                    .thenAccept(result -> {
                        LOG.debugf("Message %s sent successfully", request.getId());
                    })
                    .exceptionally(throwable -> {
                        LOG.errorf("Failed to send message %s: %s",
                                request.getId(), throwable.getMessage());
                        throw new RuntimeException("Failed to send message", throwable);
                    });

            sendFuture.toCompletableFuture().join();

            long processingTime = System.currentTimeMillis() - startTime;
            return MessageResponse.success(request.getId(), processingTime);

        } catch (Exception e) {
            LOG.errorf("Error publishing message %s: %s", request.getId(), e.getMessage());
            return MessageResponse.error("Failed to publish message: " + e.getMessage());
        }
    }
}