package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetDescriptionInputBuilder {

    private String description;
    private GitLabTaskListToggleInput taskListToggle;

    private GitLabWorkItemWidgetDescriptionInputBuilder() {}

    public static GitLabWorkItemWidgetDescriptionInputBuilder builder() {
        return new GitLabWorkItemWidgetDescriptionInputBuilder();
    }

    public static GitLabWorkItemWidgetDescriptionInputBuilder builder(final GitLabWorkItemWidgetDescriptionInput from) {
        return new GitLabWorkItemWidgetDescriptionInputBuilder()
                .description(from.description())
                .taskListToggle(from.taskListToggle());
    }

    public GitLabWorkItemWidgetDescriptionInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemWidgetDescriptionInputBuilder taskListToggle(final GitLabTaskListToggleInput taskListToggle) {
        this.taskListToggle = taskListToggle;
        return this;
    }

    public GitLabWorkItemWidgetDescriptionInput build() {
        return new GitLabWorkItemWidgetDescriptionInput(description, taskListToggle);
    }
}
