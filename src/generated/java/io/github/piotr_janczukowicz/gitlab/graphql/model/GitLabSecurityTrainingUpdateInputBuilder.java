package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityTrainingUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String providerId;
    private Boolean isEnabled;
    private Boolean isPrimary;

    private GitLabSecurityTrainingUpdateInputBuilder() {}

    public static GitLabSecurityTrainingUpdateInputBuilder builder() {
        return new GitLabSecurityTrainingUpdateInputBuilder();
    }

    public static GitLabSecurityTrainingUpdateInputBuilder builder(final GitLabSecurityTrainingUpdateInput from) {
        return new GitLabSecurityTrainingUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .providerId(from.providerId())
                .isEnabled(from.isEnabled())
                .isPrimary(from.isPrimary());
    }

    public GitLabSecurityTrainingUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityTrainingUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityTrainingUpdateInputBuilder providerId(final String providerId) {
        this.providerId = providerId;
        return this;
    }

    public GitLabSecurityTrainingUpdateInputBuilder isEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitLabSecurityTrainingUpdateInputBuilder isPrimary(final Boolean isPrimary) {
        this.isPrimary = isPrimary;
        return this;
    }

    public GitLabSecurityTrainingUpdateInput build() {
        return new GitLabSecurityTrainingUpdateInput(clientMutationId, projectPath, providerId, isEnabled, isPrimary);
    }
}
