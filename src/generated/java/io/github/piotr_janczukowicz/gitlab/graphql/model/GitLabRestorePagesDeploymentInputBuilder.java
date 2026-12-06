package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRestorePagesDeploymentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabRestorePagesDeploymentInputBuilder() {}

    public static GitLabRestorePagesDeploymentInputBuilder builder() {
        return new GitLabRestorePagesDeploymentInputBuilder();
    }

    public static GitLabRestorePagesDeploymentInputBuilder builder(final GitLabRestorePagesDeploymentInput from) {
        return new GitLabRestorePagesDeploymentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabRestorePagesDeploymentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRestorePagesDeploymentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRestorePagesDeploymentInput build() {
        return new GitLabRestorePagesDeploymentInput(clientMutationId, id);
    }
}
