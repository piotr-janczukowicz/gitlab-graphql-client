package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationUserUpdateInputBuilder {

    private String clientMutationId;
    private GitLabOrganizationUserAccessLevel accessLevel;
    private String id;

    private GitLabOrganizationUserUpdateInputBuilder() {}

    public static GitLabOrganizationUserUpdateInputBuilder builder() {
        return new GitLabOrganizationUserUpdateInputBuilder();
    }

    public static GitLabOrganizationUserUpdateInputBuilder builder(final GitLabOrganizationUserUpdateInput from) {
        return new GitLabOrganizationUserUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .accessLevel(from.accessLevel())
                .id(from.id());
    }

    public GitLabOrganizationUserUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationUserUpdateInputBuilder accessLevel(final GitLabOrganizationUserAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabOrganizationUserUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationUserUpdateInput build() {
        return new GitLabOrganizationUserUpdateInput(clientMutationId, accessLevel, id);
    }
}
