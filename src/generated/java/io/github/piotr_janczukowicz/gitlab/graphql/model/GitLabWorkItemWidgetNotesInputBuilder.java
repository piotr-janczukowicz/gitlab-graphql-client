package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetNotesInputBuilder {

    private Boolean discussionLocked;

    private GitLabWorkItemWidgetNotesInputBuilder() {}

    public static GitLabWorkItemWidgetNotesInputBuilder builder() {
        return new GitLabWorkItemWidgetNotesInputBuilder();
    }

    public static GitLabWorkItemWidgetNotesInputBuilder builder(final GitLabWorkItemWidgetNotesInput from) {
        return new GitLabWorkItemWidgetNotesInputBuilder()
                .discussionLocked(from.discussionLocked());
    }

    public GitLabWorkItemWidgetNotesInputBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabWorkItemWidgetNotesInput build() {
        return new GitLabWorkItemWidgetNotesInput(discussionLocked);
    }
}
