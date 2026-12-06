package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetSeverityInputBuilder {

    private GitLabIssuableSeverity severity;

    private GitLabWorkItemWidgetSeverityInputBuilder() {}

    public static GitLabWorkItemWidgetSeverityInputBuilder builder() {
        return new GitLabWorkItemWidgetSeverityInputBuilder();
    }

    public static GitLabWorkItemWidgetSeverityInputBuilder builder(final GitLabWorkItemWidgetSeverityInput from) {
        return new GitLabWorkItemWidgetSeverityInputBuilder()
                .severity(from.severity());
    }

    public GitLabWorkItemWidgetSeverityInputBuilder severity(final GitLabIssuableSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabWorkItemWidgetSeverityInput build() {
        return new GitLabWorkItemWidgetSeverityInput(severity);
    }
}
