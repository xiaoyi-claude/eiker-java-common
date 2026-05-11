package com.eiker.common.dapr;

import io.dapr.client.DaprClient;
import io.dapr.client.domain.HttpExtension;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Simplified wrapper around Dapr's service invocation API.
 * Allows one Dapr-enabled service to call another by logical app ID
 * without hard-coding host/port or load-balancer addresses.
 */
@Slf4j
@RequiredArgsConstructor
public class DaprInvokeService {

    /** Underlying Dapr client used for service invocation. */
    private final DaprClient daprClient;

    /**
     * Invoke a method on a remote Dapr application using HTTP GET.
     *
     * @param appId         Dapr application ID of the target service
     * @param method        method name / URL path on the target service
     * @param responseClass expected response type for deserialization
     * @param <T>           response type
     * @return deserialized response object, or {@code null} if the target returned no body
     */
    public <T> T get(String appId, String method, Class<T> responseClass) {
        T result = daprClient.invokeMethod(appId, method, null, HttpExtension.GET, responseClass).block();
        log.debug("Invoked GET: appId={}, method={}", appId, method);
        return result;
    }

    /**
     * Invoke a method on a remote Dapr application using HTTP POST.
     *
     * @param appId         Dapr application ID of the target service
     * @param method        method name / URL path on the target service
     * @param body          request body; serialized by the Dapr SDK
     * @param responseClass expected response type for deserialization
     * @param <T>           response type
     * @return deserialized response object, or {@code null} if the target returned no body
     */
    public <T> T post(String appId, String method, Object body, Class<T> responseClass) {
        T result = daprClient.invokeMethod(appId, method, body, HttpExtension.POST, responseClass).block();
        log.debug("Invoked POST: appId={}, method={}", appId, method);
        return result;
    }

    /**
     * Invoke a method on a remote Dapr application using HTTP PUT.
     *
     * @param appId         Dapr application ID of the target service
     * @param method        method name / URL path on the target service
     * @param body          request body; serialized by the Dapr SDK
     * @param responseClass expected response type for deserialization
     * @param <T>           response type
     * @return deserialized response object, or {@code null} if the target returned no body
     */
    public <T> T put(String appId, String method, Object body, Class<T> responseClass) {
        T result = daprClient.invokeMethod(appId, method, body, HttpExtension.PUT, responseClass).block();
        log.debug("Invoked PUT: appId={}, method={}", appId, method);
        return result;
    }

    /**
     * Invoke a method on a remote Dapr application using HTTP DELETE.
     *
     * @param appId         Dapr application ID of the target service
     * @param method        method name / URL path on the target service
     * @param responseClass expected response type for deserialization
     * @param <T>           response type
     * @return deserialized response object, or {@code null} if the target returned no body
     */
    public <T> T delete(String appId, String method, Class<T> responseClass) {
        T result = daprClient.invokeMethod(appId, method, null, HttpExtension.DELETE, responseClass).block();
        log.debug("Invoked DELETE: appId={}, method={}", appId, method);
        return result;
    }
}
