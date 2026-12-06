package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupMemberBulkUpdateInputBuilder {

    private String clientMutationId;
    private List<String> userIds;
    private GitLabMemberAccessLevel accessLevel;
    private Instant expiresAt;
    private String groupId;

    private GitLabGroupMemberBulkUpdateInputBuilder() {}

    public static GitLabGroupMemberBulkUpdateInputBuilder builder() {
        return new GitLabGroupMemberBulkUpdateInputBuilder();
    }

    public static GitLabGroupMemberBulkUpdateInputBuilder builder(final GitLabGroupMemberBulkUpdateInput from) {
        return new GitLabGroupMemberBulkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userIds(from.userIds())
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .groupId(from.groupId());
    }

    public GitLabGroupMemberBulkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupMemberBulkUpdateInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabGroupMemberBulkUpdateInputBuilder accessLevel(final GitLabMemberAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupMemberBulkUpdateInputBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupMemberBulkUpdateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupMemberBulkUpdateInput build() {
        return new GitLabGroupMemberBulkUpdateInput(clientMutationId, userIds, accessLevel, expiresAt, groupId);
    }
}
