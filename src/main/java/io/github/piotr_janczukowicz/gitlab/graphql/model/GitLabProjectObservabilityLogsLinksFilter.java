package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectObservabilityLogsLinksFilter(
        @Nullable String serviceName,
        @Nullable Integer severityNumber,
        @Nullable Instant timestamp,
        @Nullable String traceIdentifier,
        @Nullable String fingerprint) {}
