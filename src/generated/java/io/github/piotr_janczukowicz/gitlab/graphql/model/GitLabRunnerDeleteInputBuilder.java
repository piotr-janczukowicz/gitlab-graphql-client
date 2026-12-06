package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabRunnerDeleteInputBuilder() {}

    public static GitLabRunnerDeleteInputBuilder builder() {
        return new GitLabRunnerDeleteInputBuilder();
    }

    public static GitLabRunnerDeleteInputBuilder builder(final GitLabRunnerDeleteInput from) {
        return new GitLabRunnerDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabRunnerDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRunnerDeleteInput build() {
        return new GitLabRunnerDeleteInput(clientMutationId, id);
    }
}
