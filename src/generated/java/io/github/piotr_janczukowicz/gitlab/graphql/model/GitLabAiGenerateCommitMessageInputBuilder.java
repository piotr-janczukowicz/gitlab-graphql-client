package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGenerateCommitMessageInputBuilder {

    private String resourceId;

    private GitLabAiGenerateCommitMessageInputBuilder() {}

    public static GitLabAiGenerateCommitMessageInputBuilder builder() {
        return new GitLabAiGenerateCommitMessageInputBuilder();
    }

    public static GitLabAiGenerateCommitMessageInputBuilder builder(final GitLabAiGenerateCommitMessageInput from) {
        return new GitLabAiGenerateCommitMessageInputBuilder()
                .resourceId(from.resourceId());
    }

    public GitLabAiGenerateCommitMessageInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiGenerateCommitMessageInput build() {
        return new GitLabAiGenerateCommitMessageInput(resourceId);
    }
}
