package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabItemConsumerTargetInputBuilder {

    private String groupId;
    private String projectId;

    private GitLabItemConsumerTargetInputBuilder() {}

    public static GitLabItemConsumerTargetInputBuilder builder() {
        return new GitLabItemConsumerTargetInputBuilder();
    }

    public static GitLabItemConsumerTargetInputBuilder builder(final GitLabItemConsumerTargetInput from) {
        return new GitLabItemConsumerTargetInputBuilder()
                .groupId(from.groupId())
                .projectId(from.projectId());
    }

    public GitLabItemConsumerTargetInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabItemConsumerTargetInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabItemConsumerTargetInput build() {
        return new GitLabItemConsumerTargetInput(groupId, projectId);
    }
}
