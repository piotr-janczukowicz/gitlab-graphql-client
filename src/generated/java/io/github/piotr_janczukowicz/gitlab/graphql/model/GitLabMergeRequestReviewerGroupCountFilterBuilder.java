package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerGroupCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestReviewerGroupCountFilterBuilder() {}

    public static GitLabMergeRequestReviewerGroupCountFilterBuilder builder() {
        return new GitLabMergeRequestReviewerGroupCountFilterBuilder();
    }

    public static GitLabMergeRequestReviewerGroupCountFilterBuilder builder(final GitLabMergeRequestReviewerGroupCountFilter from) {
        return new GitLabMergeRequestReviewerGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestReviewerGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestReviewerGroupCountFilter build() {
        return new GitLabMergeRequestReviewerGroupCountFilter(organizationId);
    }
}
