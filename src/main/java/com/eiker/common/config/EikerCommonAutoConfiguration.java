package com.eiker.common.config;

import com.eiker.common.dapr.DaprInvokeService;
import com.eiker.common.dapr.DaprPubSubService;
import com.eiker.common.dapr.DaprStateService;
import com.eiker.common.exception.GlobalExceptionHandler;
import io.dapr.client.DaprClient;
import io.dapr.client.DaprClientBuilder;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Boot auto-configuration entry point for {@code eiker-java-common}.
 * Registers the global exception handler and, when Dapr is on the classpath,
 * the Dapr client and its service wrappers.
 */
@AutoConfiguration
public class EikerCommonAutoConfiguration {

    /**
     * Register the global REST exception handler when running in a web context.
     *
     * @return GlobalExceptionHandler bean
     */
    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnWebApplication
    public GlobalExceptionHandler globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

    /**
     * Inner configuration activated only when Dapr SDK classes are present on the classpath.
     */
    @Configuration
    @ConditionalOnClass(DaprClient.class)
    static class DaprConfiguration {

        /**
         * Build a default {@link DaprClient} unless the application provides its own.
         *
         * @return DaprClient bean
         */
        @Bean
        @ConditionalOnMissingBean
        public DaprClient daprClient() {
            return new DaprClientBuilder().build();
        }

        /**
         * Register the Dapr state management wrapper bean.
         *
         * @param daprClient injected Dapr client
         * @return DaprStateService bean
         */
        @Bean
        @ConditionalOnMissingBean
        public DaprStateService daprStateService(DaprClient daprClient) {
            return new DaprStateService(daprClient);
        }

        /**
         * Register the Dapr pub/sub wrapper bean.
         *
         * @param daprClient injected Dapr client
         * @return DaprPubSubService bean
         */
        @Bean
        @ConditionalOnMissingBean
        public DaprPubSubService daprPubSubService(DaprClient daprClient) {
            return new DaprPubSubService(daprClient);
        }

        /**
         * Register the Dapr service invocation wrapper bean.
         *
         * @param daprClient injected Dapr client
         * @return DaprInvokeService bean
         */
        @Bean
        @ConditionalOnMissingBean
        public DaprInvokeService daprInvokeService(DaprClient daprClient) {
            return new DaprInvokeService(daprClient);
        }
    }
}
