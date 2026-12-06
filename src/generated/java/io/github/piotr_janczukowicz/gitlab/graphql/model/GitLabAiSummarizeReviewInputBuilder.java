package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSummarizeReviewInputBuilder {

    private String resourceId;

    private GitLabAiSummarizeReviewInputBuilder() {}

    public static GitLabAiSummarizeReviewInputBuilder builder() {
        return new GitLabAiSummarizeReviewInputBuilder();
    }

    public static GitLabAiSummarizeReviewInputBuilder builder(final GitLabAiSummarizeReviewInput from) {
        return new GitLabAiSummarizeReviewInputBuilder()
                .resourceId(from.resourceId());
    }

    public GitLabAiSummarizeReviewInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiSummarizeReviewInput build() {
        return new GitLabAiSummarizeReviewInput(resourceId);
    }
}
