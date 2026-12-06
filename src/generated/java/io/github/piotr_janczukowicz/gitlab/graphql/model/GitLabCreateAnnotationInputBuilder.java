package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCreateAnnotationInputBuilder {

    private String clientMutationId;
    private String environmentId;
    private String clusterId;
    private Instant startingAt;
    private Instant endingAt;
    private String dashboardPath;
    private String description;

    private GitLabCreateAnnotationInputBuilder() {}

    public static GitLabCreateAnnotationInputBuilder builder() {
        return new GitLabCreateAnnotationInputBuilder();
    }

    public static GitLabCreateAnnotationInputBuilder builder(final GitLabCreateAnnotationInput from) {
        return new GitLabCreateAnnotationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .environmentId(from.environmentId())
                .clusterId(from.clusterId())
                .startingAt(from.startingAt())
                .endingAt(from.endingAt())
                .dashboardPath(from.dashboardPath())
                .description(from.description());
    }

    public GitLabCreateAnnotationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder clusterId(final String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder startingAt(final Instant startingAt) {
        this.startingAt = startingAt;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder endingAt(final Instant endingAt) {
        this.endingAt = endingAt;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder dashboardPath(final String dashboardPath) {
        this.dashboardPath = dashboardPath;
        return this;
    }

    public GitLabCreateAnnotationInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateAnnotationInput build() {
        return new GitLabCreateAnnotationInput(clientMutationId, environmentId, clusterId, startingAt, endingAt, dashboardPath, description);
    }
}
