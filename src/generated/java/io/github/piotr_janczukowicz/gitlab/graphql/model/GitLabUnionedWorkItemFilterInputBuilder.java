package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUnionedWorkItemFilterInputBuilder {

    private List<String> assigneeUsernames;
    private List<String> authorUsernames;
    private List<String> labelNames;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabUnionedWorkItemFilterInputBuilder() {}

    public static GitLabUnionedWorkItemFilterInputBuilder builder() {
        return new GitLabUnionedWorkItemFilterInputBuilder();
    }

    public static GitLabUnionedWorkItemFilterInputBuilder builder(final GitLabUnionedWorkItemFilterInput from) {
        return new GitLabUnionedWorkItemFilterInputBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsernames(from.authorUsernames())
                .labelNames(from.labelNames())
                .customField(from.customField());
    }

    public GitLabUnionedWorkItemFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabUnionedWorkItemFilterInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabUnionedWorkItemFilterInputBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabUnionedWorkItemFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabUnionedWorkItemFilterInput build() {
        return new GitLabUnionedWorkItemFilterInput(assigneeUsernames, authorUsernames, labelNames, customField);
    }
}
