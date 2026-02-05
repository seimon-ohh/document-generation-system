package com.corporate.docgen.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventPublisher {
    
    private final StreamBridge streamBridge;
    
    public void publishDocumentGeneratedEvent(DocumentGeneratedEvent event) {
        log.info("Publishing document generated event for document: {}", event.getDocumentId());
        streamBridge.send("documentGenerated-out-0", event);
    }
}
