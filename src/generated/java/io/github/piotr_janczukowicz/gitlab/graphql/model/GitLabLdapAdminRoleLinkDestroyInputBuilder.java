package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapAdminRoleLinkDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabLdapAdminRoleLinkDestroyInputBuilder() {}

    public static GitLabLdapAdminRoleLinkDestroyInputBuilder builder() {
        return new GitLabLdapAdminRoleLinkDestroyInputBuilder();
    }

    public static GitLabLdapAdminRoleLinkDestroyInputBuilder builder(final GitLabLdapAdminRoleLinkDestroyInput from) {
        return new GitLabLdapAdminRoleLinkDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabLdapAdminRoleLinkDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLdapAdminRoleLinkDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabLdapAdminRoleLinkDestroyInput build() {
        return new GitLabLdapAdminRoleLinkDestroyInput(clientMutationId, id);
    }
}
