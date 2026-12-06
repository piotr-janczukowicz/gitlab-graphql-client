package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMemberRoleDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMemberRoleDeleteInputBuilder() {}

    public static GitLabMemberRoleDeleteInputBuilder builder() {
        return new GitLabMemberRoleDeleteInputBuilder();
    }

    public static GitLabMemberRoleDeleteInputBuilder builder(final GitLabMemberRoleDeleteInput from) {
        return new GitLabMemberRoleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMemberRoleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMemberRoleDeleteInput build() {
        return new GitLabMemberRoleDeleteInput(clientMutationId, id);
    }
}
