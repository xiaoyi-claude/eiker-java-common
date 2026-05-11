package com.eiker.common.dapr;

import io.dapr.client.DaprClient;
import io.dapr.client.domain.State;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

/**
 * Simplified wrapper around Dapr's state management API.
 * Hides the reactive {@link reactor.core.publisher.Mono} layer behind blocking calls
 * so servlet-based services can use it without Reactor knowledge.
 */
@Slf4j
@RequiredArgsConstructor
public class DaprStateService {

    /** Underlying Dapr client used for all state operations. */
    private final DaprClient daprClient;

    /**
     * Persist a value under the given key in the specified state store.
     *
     * @param storeName Dapr state store component name (must match a component YAML)
     * @param key       unique key within the store
     * @param value     object to persist; must be serializable by the Dapr SDK
     * @param <T>       value type
     */
    public <T> void save(String storeName, String key, T value) {
        daprClient.saveState(storeName, key, value).block();
        log.debug("Saved state: store={}, key={}", storeName, key);
    }

    /**
     * Retrieve a value from the state store, returning an empty {@link Optional} when absent.
     *
     * @param storeName Dapr state store component name
     * @param key       state key
     * @param clazz     expected value type for deserialization
     * @param <T>       value type
     * @return optional wrapping the stored value, or empty if not found
     */
    public <T> Optional<T> get(String storeName, String key, Class<T> clazz) {
        State<T> state = daprClient.getState(storeName, key, clazz).block();
        if (state == null || state.getValue() == null) {
            log.debug("State not found: store={}, key={}", storeName, key);
            return Optional.empty();
        }
        return Optional.of(state.getValue());
    }

    /**
     * Delete the value associated with the given key from the state store.
     *
     * @param storeName Dapr state store component name
     * @param key       state key to remove
     */
    public void delete(String storeName, String key) {
        daprClient.deleteState(storeName, key).block();
        log.debug("Deleted state: store={}, key={}", storeName, key);
    }
}
