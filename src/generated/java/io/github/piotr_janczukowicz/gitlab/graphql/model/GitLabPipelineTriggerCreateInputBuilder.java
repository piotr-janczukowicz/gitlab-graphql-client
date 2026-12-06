package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPipelineTriggerCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String description;
    private Instant expiresAt;

    private GitLabPipelineTriggerCreateInputBuilder() {}

    public static GitLabPipelineTriggerCreateInputBuilder builder() {
        return new GitLabPipelineTriggerCreateInputBuilder();
    }

    public static GitLabPipelineTriggerCreateInputBuilder builder(final GitLabPipelineTriggerCreateInput from) {
        return new GitLabPipelineTriggerCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .description(from.description())
                .expiresAt(from.expiresAt());
    }

    public GitLabPipelineTriggerCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineTriggerCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPipelineTriggerCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPipelineTriggerCreateInputBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPipelineTriggerCreateInput build() {
        return new GitLabPipelineTriggerCreateInput(clientMutationId, projectPath, description, expiresAt);
    }
}
