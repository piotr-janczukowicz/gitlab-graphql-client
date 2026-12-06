package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementPrometheusIntegrationSelector {

    @Nullable Boolean active();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    @Nullable String apiUrl();

    String id();

    @Nullable String name();

    @Nullable String token();

    GitLabAlertManagementIntegrationType type();

    @Nullable String url();
}
