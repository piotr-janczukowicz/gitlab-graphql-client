package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPagesMarkOnboardingCompleteInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabPagesMarkOnboardingCompleteInputBuilder() {}

    public static GitLabPagesMarkOnboardingCompleteInputBuilder builder() {
        return new GitLabPagesMarkOnboardingCompleteInputBuilder();
    }

    public static GitLabPagesMarkOnboardingCompleteInputBuilder builder(final GitLabPagesMarkOnboardingCompleteInput from) {
        return new GitLabPagesMarkOnboardingCompleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabPagesMarkOnboardingCompleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPagesMarkOnboardingCompleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPagesMarkOnboardingCompleteInput build() {
        return new GitLabPagesMarkOnboardingCompleteInput(clientMutationId, projectPath);
    }
}
