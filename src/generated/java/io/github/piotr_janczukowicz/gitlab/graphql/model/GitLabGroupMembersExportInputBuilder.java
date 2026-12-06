package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMembersExportInputBuilder {

    private String clientMutationId;
    private String groupId;

    private GitLabGroupMembersExportInputBuilder() {}

    public static GitLabGroupMembersExportInputBuilder builder() {
        return new GitLabGroupMembersExportInputBuilder();
    }

    public static GitLabGroupMembersExportInputBuilder builder(final GitLabGroupMembersExportInput from) {
        return new GitLabGroupMembersExportInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId());
    }

    public GitLabGroupMembersExportInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupMembersExportInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupMembersExportInput build() {
        return new GitLabGroupMembersExportInput(clientMutationId, groupId);
    }
}
