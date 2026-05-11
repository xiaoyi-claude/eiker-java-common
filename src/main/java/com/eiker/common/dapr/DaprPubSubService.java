package com.eiker.common.dapr;

import io.dapr.client.DaprClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * Simplified wrapper around Dapr's publish/subscribe API.
 * Subscribers declare their topics via Dapr's {@code @Topic} annotation on controller methods.
 */
@Slf4j
@RequiredArgsConstructor
public class DaprPubSubService {

    /** Underlying Dapr client used for event publishing. */
    private final DaprClient daprClient;

    /**
     * Publish an event to the specified topic.
     *
     * @param pubSubName name of the Dapr pub/sub component (must match a component YAML)
     * @param topic      destination topic name
     * @param data       event payload; must be serializable by the Dapr SDK
     * @param <T>        payload type
     */
    public <T> void publish(String pubSubName, String topic, T data) {
        daprClient.publishEvent(pubSubName, topic, data).block();
        log.debug("Published event: pubSub={}, topic={}", pubSubName, topic);
    }

    /**
     * Publish an event with additional metadata headers forwarded to the broker.
     *
     * @param pubSubName name of the Dapr pub/sub component
     * @param topic      destination topic name
     * @param data       event payload
     * @param metadata   extra key-value pairs passed to the underlying broker
     * @param <T>        payload type
     */
    public <T> void publish(String pubSubName, String topic, T data, Map<String, String> metadata) {
        daprClient.publishEvent(pubSubName, topic, data, metadata).block();
        log.debug("Published event: pubSub={}, topic={}, metadata={}", pubSubName, topic, metadata);
    }
}
