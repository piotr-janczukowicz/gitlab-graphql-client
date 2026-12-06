package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeAccessLevelInputBuilder {

    private Integer accessLevel;
    private String userId;
    private String groupId;
    private String memberRoleId;

    private GitLabMergeAccessLevelInputBuilder() {}

    public static GitLabMergeAccessLevelInputBuilder builder() {
        return new GitLabMergeAccessLevelInputBuilder();
    }

    public static GitLabMergeAccessLevelInputBuilder builder(final GitLabMergeAccessLevelInput from) {
        return new GitLabMergeAccessLevelInputBuilder()
                .accessLevel(from.accessLevel())
                .userId(from.userId())
                .groupId(from.groupId())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabMergeAccessLevelInputBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabMergeAccessLevelInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMergeAccessLevelInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeAccessLevelInputBuilder memberRoleId(final String memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabMergeAccessLevelInput build() {
        return new GitLabMergeAccessLevelInput(accessLevel, userId, groupId, memberRoleId);
    }
}
