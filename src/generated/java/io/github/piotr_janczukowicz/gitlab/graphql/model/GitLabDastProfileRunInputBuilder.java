package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastProfileRunInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String id;

    private GitLabDastProfileRunInputBuilder() {}

    public static GitLabDastProfileRunInputBuilder builder() {
        return new GitLabDastProfileRunInputBuilder();
    }

    public static GitLabDastProfileRunInputBuilder builder(final GitLabDastProfileRunInput from) {
        return new GitLabDastProfileRunInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .id(from.id());
    }

    public GitLabDastProfileRunInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastProfileRunInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastProfileRunInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastProfileRunInput build() {
        return new GitLabDastProfileRunInput(clientMutationId, fullPath, id);
    }
}
