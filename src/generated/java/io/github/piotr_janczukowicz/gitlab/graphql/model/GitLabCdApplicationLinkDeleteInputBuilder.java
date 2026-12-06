package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationLinkDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabCdApplicationLinkDeleteInputBuilder() {}

    public static GitLabCdApplicationLinkDeleteInputBuilder builder() {
        return new GitLabCdApplicationLinkDeleteInputBuilder();
    }

    public static GitLabCdApplicationLinkDeleteInputBuilder builder(final GitLabCdApplicationLinkDeleteInput from) {
        return new GitLabCdApplicationLinkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabCdApplicationLinkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationLinkDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdApplicationLinkDeleteInput build() {
        return new GitLabCdApplicationLinkDeleteInput(clientMutationId, id);
    }
}
