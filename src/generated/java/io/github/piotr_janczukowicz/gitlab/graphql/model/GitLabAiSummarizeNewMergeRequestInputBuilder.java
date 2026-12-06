package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSummarizeNewMergeRequestInputBuilder {

    private String resourceId;
    private String sourceProjectId;
    private String sourceBranch;
    private String targetBranch;

    private GitLabAiSummarizeNewMergeRequestInputBuilder() {}

    public static GitLabAiSummarizeNewMergeRequestInputBuilder builder() {
        return new GitLabAiSummarizeNewMergeRequestInputBuilder();
    }

    public static GitLabAiSummarizeNewMergeRequestInputBuilder builder(final GitLabAiSummarizeNewMergeRequestInput from) {
        return new GitLabAiSummarizeNewMergeRequestInputBuilder()
                .resourceId(from.resourceId())
                .sourceProjectId(from.sourceProjectId())
                .sourceBranch(from.sourceBranch())
                .targetBranch(from.targetBranch());
    }

    public GitLabAiSummarizeNewMergeRequestInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiSummarizeNewMergeRequestInputBuilder sourceProjectId(final String sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabAiSummarizeNewMergeRequestInputBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabAiSummarizeNewMergeRequestInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabAiSummarizeNewMergeRequestInput build() {
        return new GitLabAiSummarizeNewMergeRequestInput(resourceId, sourceProjectId, sourceBranch, targetBranch);
    }
}
