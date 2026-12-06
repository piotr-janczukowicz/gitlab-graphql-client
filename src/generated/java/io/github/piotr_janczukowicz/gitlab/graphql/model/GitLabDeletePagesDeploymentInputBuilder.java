package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeletePagesDeploymentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeletePagesDeploymentInputBuilder() {}

    public static GitLabDeletePagesDeploymentInputBuilder builder() {
        return new GitLabDeletePagesDeploymentInputBuilder();
    }

    public static GitLabDeletePagesDeploymentInputBuilder builder(final GitLabDeletePagesDeploymentInput from) {
        return new GitLabDeletePagesDeploymentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeletePagesDeploymentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeletePagesDeploymentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeletePagesDeploymentInput build() {
        return new GitLabDeletePagesDeploymentInput(clientMutationId, id);
    }
}
