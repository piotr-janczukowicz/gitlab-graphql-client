package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetEscalationStatusInputBuilder {

    private GitLabIssueEscalationStatus escalationStatus;

    private GitLabWorkItemWidgetEscalationStatusInputBuilder() {}

    public static GitLabWorkItemWidgetEscalationStatusInputBuilder builder() {
        return new GitLabWorkItemWidgetEscalationStatusInputBuilder();
    }

    public static GitLabWorkItemWidgetEscalationStatusInputBuilder builder(final GitLabWorkItemWidgetEscalationStatusInput from) {
        return new GitLabWorkItemWidgetEscalationStatusInputBuilder()
                .escalationStatus(from.escalationStatus());
    }

    public GitLabWorkItemWidgetEscalationStatusInputBuilder escalationStatus(final GitLabIssueEscalationStatus escalationStatus) {
        this.escalationStatus = escalationStatus;
        return this;
    }

    public GitLabWorkItemWidgetEscalationStatusInput build() {
        return new GitLabWorkItemWidgetEscalationStatusInput(escalationStatus);
    }
}
