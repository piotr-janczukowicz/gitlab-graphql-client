package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityAttributeDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabSecurityAttributeDestroyInputBuilder() {}

    public static GitLabSecurityAttributeDestroyInputBuilder builder() {
        return new GitLabSecurityAttributeDestroyInputBuilder();
    }

    public static GitLabSecurityAttributeDestroyInputBuilder builder(final GitLabSecurityAttributeDestroyInput from) {
        return new GitLabSecurityAttributeDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabSecurityAttributeDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityAttributeDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityAttributeDestroyInput build() {
        return new GitLabSecurityAttributeDestroyInput(clientMutationId, id);
    }
}
