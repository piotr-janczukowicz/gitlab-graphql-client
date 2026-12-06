package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetPagesForceHttpsInputBuilder {

    private String clientMutationId;
    private Boolean value;
    private String projectPath;

    private GitLabSetPagesForceHttpsInputBuilder() {}

    public static GitLabSetPagesForceHttpsInputBuilder builder() {
        return new GitLabSetPagesForceHttpsInputBuilder();
    }

    public static GitLabSetPagesForceHttpsInputBuilder builder(final GitLabSetPagesForceHttpsInput from) {
        return new GitLabSetPagesForceHttpsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .value(from.value())
                .projectPath(from.projectPath());
    }

    public GitLabSetPagesForceHttpsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetPagesForceHttpsInputBuilder value(final Boolean value) {
        this.value = value;
        return this;
    }

    public GitLabSetPagesForceHttpsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetPagesForceHttpsInput build() {
        return new GitLabSetPagesForceHttpsInput(clientMutationId, value, projectPath);
    }
}
