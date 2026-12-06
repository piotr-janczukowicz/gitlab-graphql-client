package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPushAccessLevelInputBuilder {

    private Integer accessLevel;
    private String userId;
    private String groupId;
    private String memberRoleId;
    private String deployKeyId;

    private GitLabPushAccessLevelInputBuilder() {}

    public static GitLabPushAccessLevelInputBuilder builder() {
        return new GitLabPushAccessLevelInputBuilder();
    }

    public static GitLabPushAccessLevelInputBuilder builder(final GitLabPushAccessLevelInput from) {
        return new GitLabPushAccessLevelInputBuilder()
                .accessLevel(from.accessLevel())
                .userId(from.userId())
                .groupId(from.groupId())
                .memberRoleId(from.memberRoleId())
                .deployKeyId(from.deployKeyId());
    }

    public GitLabPushAccessLevelInputBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabPushAccessLevelInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabPushAccessLevelInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabPushAccessLevelInputBuilder memberRoleId(final String memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabPushAccessLevelInputBuilder deployKeyId(final String deployKeyId) {
        this.deployKeyId = deployKeyId;
        return this;
    }

    public GitLabPushAccessLevelInput build() {
        return new GitLabPushAccessLevelInput(accessLevel, userId, groupId, memberRoleId, deployKeyId);
    }
}
