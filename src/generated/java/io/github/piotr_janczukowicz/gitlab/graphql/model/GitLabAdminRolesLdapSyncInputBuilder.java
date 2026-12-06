package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminRolesLdapSyncInputBuilder {

    private String clientMutationId;

    private GitLabAdminRolesLdapSyncInputBuilder() {}

    public static GitLabAdminRolesLdapSyncInputBuilder builder() {
        return new GitLabAdminRolesLdapSyncInputBuilder();
    }

    public static GitLabAdminRolesLdapSyncInputBuilder builder(final GitLabAdminRolesLdapSyncInput from) {
        return new GitLabAdminRolesLdapSyncInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabAdminRolesLdapSyncInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAdminRolesLdapSyncInput build() {
        return new GitLabAdminRolesLdapSyncInput(clientMutationId);
    }
}
