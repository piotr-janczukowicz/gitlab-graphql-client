package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMemberBulkUpdateInputBuilder {

    private String clientMutationId;
    private List<String> userIds;
    private GitLabMemberAccessLevel accessLevel;
    private Instant expiresAt;
    private String projectId;

    private GitLabProjectMemberBulkUpdateInputBuilder() {}

    public static GitLabProjectMemberBulkUpdateInputBuilder builder() {
        return new GitLabProjectMemberBulkUpdateInputBuilder();
    }

    public static GitLabProjectMemberBulkUpdateInputBuilder builder(final GitLabProjectMemberBulkUpdateInput from) {
        return new GitLabProjectMemberBulkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userIds(from.userIds())
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .projectId(from.projectId());
    }

    public GitLabProjectMemberBulkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectMemberBulkUpdateInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectMemberBulkUpdateInputBuilder accessLevel(final GitLabMemberAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectMemberBulkUpdateInputBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectMemberBulkUpdateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectMemberBulkUpdateInput build() {
        return new GitLabProjectMemberBulkUpdateInput(clientMutationId, userIds, accessLevel, expiresAt, projectId);
    }
}
