package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetAssigneesInputBuilder {

    private List<String> assigneeIds;

    private GitLabWorkItemWidgetAssigneesInputBuilder() {}

    public static GitLabWorkItemWidgetAssigneesInputBuilder builder() {
        return new GitLabWorkItemWidgetAssigneesInputBuilder();
    }

    public static GitLabWorkItemWidgetAssigneesInputBuilder builder(final GitLabWorkItemWidgetAssigneesInput from) {
        return new GitLabWorkItemWidgetAssigneesInputBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabWorkItemWidgetAssigneesInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabWorkItemWidgetAssigneesInput build() {
        return new GitLabWorkItemWidgetAssigneesInput(assigneeIds);
    }
}
