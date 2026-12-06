package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestSetReviewersInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> reviewerUsernames;
    private GitLabMutationOperationMode operationMode;

    private GitLabMergeRequestSetReviewersInputBuilder() {}

    public static GitLabMergeRequestSetReviewersInputBuilder builder() {
        return new GitLabMergeRequestSetReviewersInputBuilder();
    }

    public static GitLabMergeRequestSetReviewersInputBuilder builder(final GitLabMergeRequestSetReviewersInput from) {
        return new GitLabMergeRequestSetReviewersInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .reviewerUsernames(from.reviewerUsernames())
                .operationMode(from.operationMode());
    }

    public GitLabMergeRequestSetReviewersInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetReviewersInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetReviewersInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetReviewersInputBuilder reviewerUsernames(final List<String> reviewerUsernames) {
        this.reviewerUsernames = reviewerUsernames;
        return this;
    }

    public GitLabMergeRequestSetReviewersInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabMergeRequestSetReviewersInput build() {
        return new GitLabMergeRequestSetReviewersInput(clientMutationId, projectPath, iid, reviewerUsernames, operationMode);
    }
}
