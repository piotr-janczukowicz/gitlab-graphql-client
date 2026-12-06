package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationUserCreateInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String username;
    private GitLabOrganizationUserType userType;

    private GitLabOrganizationUserCreateInputBuilder() {}

    public static GitLabOrganizationUserCreateInputBuilder builder() {
        return new GitLabOrganizationUserCreateInputBuilder();
    }

    public static GitLabOrganizationUserCreateInputBuilder builder(final GitLabOrganizationUserCreateInput from) {
        return new GitLabOrganizationUserCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .username(from.username())
                .userType(from.userType());
    }

    public GitLabOrganizationUserCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationUserCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabOrganizationUserCreateInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabOrganizationUserCreateInputBuilder userType(final GitLabOrganizationUserType userType) {
        this.userType = userType;
        return this;
    }

    public GitLabOrganizationUserCreateInput build() {
        return new GitLabOrganizationUserCreateInput(clientMutationId, organizationId, username, userType);
    }
}
