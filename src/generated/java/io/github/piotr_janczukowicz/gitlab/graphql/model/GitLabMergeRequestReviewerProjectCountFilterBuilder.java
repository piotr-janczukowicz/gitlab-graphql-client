package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerProjectCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestReviewerProjectCountFilterBuilder() {}

    public static GitLabMergeRequestReviewerProjectCountFilterBuilder builder() {
        return new GitLabMergeRequestReviewerProjectCountFilterBuilder();
    }

    public static GitLabMergeRequestReviewerProjectCountFilterBuilder builder(final GitLabMergeRequestReviewerProjectCountFilter from) {
        return new GitLabMergeRequestReviewerProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestReviewerProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestReviewerProjectCountFilter build() {
        return new GitLabMergeRequestReviewerProjectCountFilter(organizationId);
    }
}
