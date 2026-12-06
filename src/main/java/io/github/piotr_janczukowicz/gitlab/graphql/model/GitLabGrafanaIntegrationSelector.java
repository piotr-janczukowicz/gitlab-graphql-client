package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabGrafanaIntegrationSelector {

    Instant createdAt();

    boolean enabled();

    String grafanaUrl();

    String id();

    Instant updatedAt();
}
