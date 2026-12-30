package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryDuoChatUnavailableReasonFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabQueryDuoChatUnavailableReasonFilterBuilder() {}

    public static GitLabQueryDuoChatUnavailableReasonFilterBuilder builder() {
        return new GitLabQueryDuoChatUnavailableReasonFilterBuilder();
    }

    public static GitLabQueryDuoChatUnavailableReasonFilterBuilder builder(final GitLabQueryDuoChatUnavailableReasonFilter from) {
        return new GitLabQueryDuoChatUnavailableReasonFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabQueryDuoChatUnavailableReasonFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryDuoChatUnavailableReasonFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabQueryDuoChatUnavailableReasonFilter build() {
        return new GitLabQueryDuoChatUnavailableReasonFilter(projectId, groupId);
    }
}
