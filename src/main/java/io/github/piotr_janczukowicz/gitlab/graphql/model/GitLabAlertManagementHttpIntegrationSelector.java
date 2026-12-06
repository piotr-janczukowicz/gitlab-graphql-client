package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementHttpIntegrationSelector {

    @Nullable Boolean active();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    @Nullable String apiUrl();

    String id();

    @Nullable String name();

    <R extends @Nullable Object> List<R> payloadAlertFields(
            Function<GitLabAlertManagementPayloadAlertFieldSelector, R> selection);

    <R extends @Nullable Object> List<R> payloadAttributeMappings(
            Function<GitLabAlertManagementPayloadAlertMappingFieldSelector, R> selection);

    @Nullable String payloadExample();

    @Nullable String token();

    GitLabAlertManagementIntegrationType type();

    @Nullable String url();
}
