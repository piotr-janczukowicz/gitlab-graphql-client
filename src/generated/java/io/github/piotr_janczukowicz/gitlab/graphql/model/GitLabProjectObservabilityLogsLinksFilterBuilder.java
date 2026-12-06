package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectObservabilityLogsLinksFilterBuilder {

    private String serviceName;
    private Integer severityNumber;
    private Instant timestamp;
    private String traceIdentifier;
    private String fingerprint;

    private GitLabProjectObservabilityLogsLinksFilterBuilder() {}

    public static GitLabProjectObservabilityLogsLinksFilterBuilder builder() {
        return new GitLabProjectObservabilityLogsLinksFilterBuilder();
    }

    public static GitLabProjectObservabilityLogsLinksFilterBuilder builder(final GitLabProjectObservabilityLogsLinksFilter from) {
        return new GitLabProjectObservabilityLogsLinksFilterBuilder()
                .serviceName(from.serviceName())
                .severityNumber(from.severityNumber())
                .timestamp(from.timestamp())
                .traceIdentifier(from.traceIdentifier())
                .fingerprint(from.fingerprint());
    }

    public GitLabProjectObservabilityLogsLinksFilterBuilder serviceName(final String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

    public GitLabProjectObservabilityLogsLinksFilterBuilder severityNumber(final Integer severityNumber) {
        this.severityNumber = severityNumber;
        return this;
    }

    public GitLabProjectObservabilityLogsLinksFilterBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitLabProjectObservabilityLogsLinksFilterBuilder traceIdentifier(final String traceIdentifier) {
        this.traceIdentifier = traceIdentifier;
        return this;
    }

    public GitLabProjectObservabilityLogsLinksFilterBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabProjectObservabilityLogsLinksFilter build() {
        return new GitLabProjectObservabilityLogsLinksFilter(serviceName, severityNumber, timestamp, traceIdentifier, fingerprint);
    }
}
