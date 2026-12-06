package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemResolveDiscussionsInputBuilder {

    private String discussionId;
    private String noteableId;

    private GitLabWorkItemResolveDiscussionsInputBuilder() {}

    public static GitLabWorkItemResolveDiscussionsInputBuilder builder() {
        return new GitLabWorkItemResolveDiscussionsInputBuilder();
    }

    public static GitLabWorkItemResolveDiscussionsInputBuilder builder(final GitLabWorkItemResolveDiscussionsInput from) {
        return new GitLabWorkItemResolveDiscussionsInputBuilder()
                .discussionId(from.discussionId())
                .noteableId(from.noteableId());
    }

    public GitLabWorkItemResolveDiscussionsInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabWorkItemResolveDiscussionsInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWorkItemResolveDiscussionsInput build() {
        return new GitLabWorkItemResolveDiscussionsInput(discussionId, noteableId);
    }
}
