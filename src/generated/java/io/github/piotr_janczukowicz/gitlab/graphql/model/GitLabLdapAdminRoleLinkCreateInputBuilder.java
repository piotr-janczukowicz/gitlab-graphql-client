package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapAdminRoleLinkCreateInputBuilder {

    private String clientMutationId;
    private String adminMemberRoleId;
    private String provider;
    private String cn;
    private String filter;

    private GitLabLdapAdminRoleLinkCreateInputBuilder() {}

    public static GitLabLdapAdminRoleLinkCreateInputBuilder builder() {
        return new GitLabLdapAdminRoleLinkCreateInputBuilder();
    }

    public static GitLabLdapAdminRoleLinkCreateInputBuilder builder(final GitLabLdapAdminRoleLinkCreateInput from) {
        return new GitLabLdapAdminRoleLinkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .adminMemberRoleId(from.adminMemberRoleId())
                .provider(from.provider())
                .cn(from.cn())
                .filter(from.filter());
    }

    public GitLabLdapAdminRoleLinkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLdapAdminRoleLinkCreateInputBuilder adminMemberRoleId(final String adminMemberRoleId) {
        this.adminMemberRoleId = adminMemberRoleId;
        return this;
    }

    public GitLabLdapAdminRoleLinkCreateInputBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabLdapAdminRoleLinkCreateInputBuilder cn(final String cn) {
        this.cn = cn;
        return this;
    }

    public GitLabLdapAdminRoleLinkCreateInputBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabLdapAdminRoleLinkCreateInput build() {
        return new GitLabLdapAdminRoleLinkCreateInput(clientMutationId, adminMemberRoleId, provider, cn, filter);
    }
}
