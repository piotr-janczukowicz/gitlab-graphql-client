package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIterationCadenceDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabIterationCadenceDestroyInputBuilder() {}

    public static GitLabIterationCadenceDestroyInputBuilder builder() {
        return new GitLabIterationCadenceDestroyInputBuilder();
    }

    public static GitLabIterationCadenceDestroyInputBuilder builder(final GitLabIterationCadenceDestroyInput from) {
        return new GitLabIterationCadenceDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabIterationCadenceDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIterationCadenceDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabIterationCadenceDestroyInput build() {
        return new GitLabIterationCadenceDestroyInput(clientMutationId, id);
    }
}
