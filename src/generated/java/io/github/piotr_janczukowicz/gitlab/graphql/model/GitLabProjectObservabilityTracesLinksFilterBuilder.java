package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectObservabilityTracesLinksFilterBuilder {

    private String traceIdentifier;

    private GitLabProjectObservabilityTracesLinksFilterBuilder() {}

    public static GitLabProjectObservabilityTracesLinksFilterBuilder builder() {
        return new GitLabProjectObservabilityTracesLinksFilterBuilder();
    }

    public static GitLabProjectObservabilityTracesLinksFilterBuilder builder(final GitLabProjectObservabilityTracesLinksFilter from) {
        return new GitLabProjectObservabilityTracesLinksFilterBuilder()
                .traceIdentifier(from.traceIdentifier());
    }

    public GitLabProjectObservabilityTracesLinksFilterBuilder traceIdentifier(final String traceIdentifier) {
        this.traceIdentifier = traceIdentifier;
        return this;
    }

    public GitLabProjectObservabilityTracesLinksFilter build() {
        return new GitLabProjectObservabilityTracesLinksFilter(traceIdentifier);
    }
}
