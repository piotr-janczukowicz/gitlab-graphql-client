package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerRereviewInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String userId;
    private GitLabDuoCodeReviewLevel duoCodeReviewLevel;

    private GitLabMergeRequestReviewerRereviewInputBuilder() {}

    public static GitLabMergeRequestReviewerRereviewInputBuilder builder() {
        return new GitLabMergeRequestReviewerRereviewInputBuilder();
    }

    public static GitLabMergeRequestReviewerRereviewInputBuilder builder(final GitLabMergeRequestReviewerRereviewInput from) {
        return new GitLabMergeRequestReviewerRereviewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .userId(from.userId())
                .duoCodeReviewLevel(from.duoCodeReviewLevel());
    }

    public GitLabMergeRequestReviewerRereviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestReviewerRereviewInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestReviewerRereviewInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestReviewerRereviewInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMergeRequestReviewerRereviewInputBuilder duoCodeReviewLevel(final GitLabDuoCodeReviewLevel duoCodeReviewLevel) {
        this.duoCodeReviewLevel = duoCodeReviewLevel;
        return this;
    }

    public GitLabMergeRequestReviewerRereviewInput build() {
        return new GitLabMergeRequestReviewerRereviewInput(clientMutationId, projectPath, iid, userId, duoCodeReviewLevel);
    }
}
