package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetEscalationStatusSelector {

    @Nullable GitLabIssueEscalationStatus escalationStatus();

    @Nullable GitLabWorkItemWidgetType type();
}
