package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabStarProjectInputBuilder {

    private String clientMutationId;
    private String projectId;
    private Boolean starred;

    private GitLabStarProjectInputBuilder() {}

    public static GitLabStarProjectInputBuilder builder() {
        return new GitLabStarProjectInputBuilder();
    }

    public static GitLabStarProjectInputBuilder builder(final GitLabStarProjectInput from) {
        return new GitLabStarProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .starred(from.starred());
    }

    public GitLabStarProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabStarProjectInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabStarProjectInputBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabStarProjectInput build() {
        return new GitLabStarProjectInput(clientMutationId, projectId, starred);
    }
}
