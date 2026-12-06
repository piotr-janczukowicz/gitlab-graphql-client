package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastProfileDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDastProfileDeleteInputBuilder() {}

    public static GitLabDastProfileDeleteInputBuilder builder() {
        return new GitLabDastProfileDeleteInputBuilder();
    }

    public static GitLabDastProfileDeleteInputBuilder builder(final GitLabDastProfileDeleteInput from) {
        return new GitLabDastProfileDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDastProfileDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastProfileDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastProfileDeleteInput build() {
        return new GitLabDastProfileDeleteInput(clientMutationId, id);
    }
}
