package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetNotificationsSelector {

    boolean subscribed();

    @Nullable GitLabWorkItemWidgetType type();
}
