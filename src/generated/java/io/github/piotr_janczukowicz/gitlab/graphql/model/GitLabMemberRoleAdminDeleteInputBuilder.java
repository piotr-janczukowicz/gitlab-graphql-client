package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMemberRoleAdminDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMemberRoleAdminDeleteInputBuilder() {}

    public static GitLabMemberRoleAdminDeleteInputBuilder builder() {
        return new GitLabMemberRoleAdminDeleteInputBuilder();
    }

    public static GitLabMemberRoleAdminDeleteInputBuilder builder(final GitLabMemberRoleAdminDeleteInput from) {
        return new GitLabMemberRoleAdminDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMemberRoleAdminDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleAdminDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMemberRoleAdminDeleteInput build() {
        return new GitLabMemberRoleAdminDeleteInput(clientMutationId, id);
    }
}
