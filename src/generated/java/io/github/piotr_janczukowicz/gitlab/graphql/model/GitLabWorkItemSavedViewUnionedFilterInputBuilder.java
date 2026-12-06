package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemSavedViewUnionedFilterInputBuilder {

    private List<String> assigneeUsernames;
    private List<String> authorUsernames;
    private List<String> labelNames;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabWorkItemSavedViewUnionedFilterInputBuilder() {}

    public static GitLabWorkItemSavedViewUnionedFilterInputBuilder builder() {
        return new GitLabWorkItemSavedViewUnionedFilterInputBuilder();
    }

    public static GitLabWorkItemSavedViewUnionedFilterInputBuilder builder(final GitLabWorkItemSavedViewUnionedFilterInput from) {
        return new GitLabWorkItemSavedViewUnionedFilterInputBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsernames(from.authorUsernames())
                .labelNames(from.labelNames())
                .customField(from.customField());
    }

    public GitLabWorkItemSavedViewUnionedFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabWorkItemSavedViewUnionedFilterInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabWorkItemSavedViewUnionedFilterInputBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabWorkItemSavedViewUnionedFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabWorkItemSavedViewUnionedFilterInput build() {
        return new GitLabWorkItemSavedViewUnionedFilterInput(assigneeUsernames, authorUsernames, labelNames, customField);
    }
}
