package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUnionedIssueFilterInputBuilder {

    private List<String> assigneeUsernames;
    private List<String> authorUsernames;
    private List<String> labelNames;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabUnionedIssueFilterInputBuilder() {}

    public static GitLabUnionedIssueFilterInputBuilder builder() {
        return new GitLabUnionedIssueFilterInputBuilder();
    }

    public static GitLabUnionedIssueFilterInputBuilder builder(final GitLabUnionedIssueFilterInput from) {
        return new GitLabUnionedIssueFilterInputBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsernames(from.authorUsernames())
                .labelNames(from.labelNames())
                .customField(from.customField());
    }

    public GitLabUnionedIssueFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabUnionedIssueFilterInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabUnionedIssueFilterInputBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabUnionedIssueFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabUnionedIssueFilterInput build() {
        return new GitLabUnionedIssueFilterInput(assigneeUsernames, authorUsernames, labelNames, customField);
    }
}
