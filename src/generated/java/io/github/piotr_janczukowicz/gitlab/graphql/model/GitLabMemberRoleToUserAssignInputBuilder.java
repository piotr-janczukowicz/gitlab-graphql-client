package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabMemberRoleToUserAssignInputBuilder {

    private String clientMutationId;
    private String userId;
    private OptionalNull<String> memberRoleId;

    private GitLabMemberRoleToUserAssignInputBuilder() {}

    public static GitLabMemberRoleToUserAssignInputBuilder builder() {
        return new GitLabMemberRoleToUserAssignInputBuilder();
    }

    public static GitLabMemberRoleToUserAssignInputBuilder builder(final GitLabMemberRoleToUserAssignInput from) {
        return new GitLabMemberRoleToUserAssignInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabMemberRoleToUserAssignInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleToUserAssignInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMemberRoleToUserAssignInputBuilder memberRoleId(final OptionalNull<String> memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabMemberRoleToUserAssignInput build() {
        return new GitLabMemberRoleToUserAssignInput(clientMutationId, userId, memberRoleId);
    }
}
