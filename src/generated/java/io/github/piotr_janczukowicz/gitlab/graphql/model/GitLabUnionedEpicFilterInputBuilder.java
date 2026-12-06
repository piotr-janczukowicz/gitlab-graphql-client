package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUnionedEpicFilterInputBuilder {

    private List<String> labelName;
    private List<String> labelNames;
    private List<String> authorUsername;
    private List<String> authorUsernames;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabUnionedEpicFilterInputBuilder() {}

    public static GitLabUnionedEpicFilterInputBuilder builder() {
        return new GitLabUnionedEpicFilterInputBuilder();
    }

    public static GitLabUnionedEpicFilterInputBuilder builder(final GitLabUnionedEpicFilterInput from) {
        return new GitLabUnionedEpicFilterInputBuilder()
                .labelName(from.labelName())
                .labelNames(from.labelNames())
                .authorUsername(from.authorUsername())
                .authorUsernames(from.authorUsernames())
                .customField(from.customField());
    }

    public GitLabUnionedEpicFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabUnionedEpicFilterInputBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabUnionedEpicFilterInputBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabUnionedEpicFilterInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabUnionedEpicFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabUnionedEpicFilterInput build() {
        return new GitLabUnionedEpicFilterInput(labelName, labelNames, authorUsername, authorUsernames, customField);
    }
}
