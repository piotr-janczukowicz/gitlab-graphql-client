package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder {

    private GitLabWorkItemAwardEmojiUpdateAction action;
    private String name;

    private GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder builder(final GitLabWorkItemWidgetAwardEmojiUpdateInput from) {
        return new GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder()
                .action(from.action())
                .name(from.name());
    }

    public GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder action(final GitLabWorkItemAwardEmojiUpdateAction action) {
        this.action = action;
        return this;
    }

    public GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemWidgetAwardEmojiUpdateInput build() {
        return new GitLabWorkItemWidgetAwardEmojiUpdateInput(action, name);
    }
}
