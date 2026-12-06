package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectObservabilityMetricsLinksFilterBuilder {

    private String name;
    private GitLabOpenTelemetryMetricType type;

    private GitLabProjectObservabilityMetricsLinksFilterBuilder() {}

    public static GitLabProjectObservabilityMetricsLinksFilterBuilder builder() {
        return new GitLabProjectObservabilityMetricsLinksFilterBuilder();
    }

    public static GitLabProjectObservabilityMetricsLinksFilterBuilder builder(final GitLabProjectObservabilityMetricsLinksFilter from) {
        return new GitLabProjectObservabilityMetricsLinksFilterBuilder()
                .name(from.name())
                .type(from.type());
    }

    public GitLabProjectObservabilityMetricsLinksFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectObservabilityMetricsLinksFilterBuilder type(final GitLabOpenTelemetryMetricType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectObservabilityMetricsLinksFilter build() {
        return new GitLabProjectObservabilityMetricsLinksFilter(name, type);
    }
}
