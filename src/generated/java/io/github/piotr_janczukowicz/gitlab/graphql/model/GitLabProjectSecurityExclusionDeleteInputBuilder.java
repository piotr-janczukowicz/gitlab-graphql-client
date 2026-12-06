package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityExclusionDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabProjectSecurityExclusionDeleteInputBuilder() {}

    public static GitLabProjectSecurityExclusionDeleteInputBuilder builder() {
        return new GitLabProjectSecurityExclusionDeleteInputBuilder();
    }

    public static GitLabProjectSecurityExclusionDeleteInputBuilder builder(final GitLabProjectSecurityExclusionDeleteInput from) {
        return new GitLabProjectSecurityExclusionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabProjectSecurityExclusionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecurityExclusionDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectSecurityExclusionDeleteInput build() {
        return new GitLabProjectSecurityExclusionDeleteInput(clientMutationId, id);
    }
}
