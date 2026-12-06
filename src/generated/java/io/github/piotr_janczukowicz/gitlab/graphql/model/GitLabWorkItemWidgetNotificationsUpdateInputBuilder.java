package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetNotificationsUpdateInputBuilder {

    private Boolean subscribed;

    private GitLabWorkItemWidgetNotificationsUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetNotificationsUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetNotificationsUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetNotificationsUpdateInputBuilder builder(final GitLabWorkItemWidgetNotificationsUpdateInput from) {
        return new GitLabWorkItemWidgetNotificationsUpdateInputBuilder()
                .subscribed(from.subscribed());
    }

    public GitLabWorkItemWidgetNotificationsUpdateInputBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemWidgetNotificationsUpdateInput build() {
        return new GitLabWorkItemWidgetNotificationsUpdateInput(subscribed);
    }
}
