package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedEpicBoardIssueInputBuilder {

    private List<String> labelName;
    private String authorUsername;
    private String myReactionEmoji;
    private List<String> authorUsernames;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabNegatedEpicBoardIssueInputBuilder() {}

    public static GitLabNegatedEpicBoardIssueInputBuilder builder() {
        return new GitLabNegatedEpicBoardIssueInputBuilder();
    }

    public static GitLabNegatedEpicBoardIssueInputBuilder builder(final GitLabNegatedEpicBoardIssueInput from) {
        return new GitLabNegatedEpicBoardIssueInputBuilder()
                .labelName(from.labelName())
                .authorUsername(from.authorUsername())
                .myReactionEmoji(from.myReactionEmoji())
                .authorUsernames(from.authorUsernames())
                .customField(from.customField());
    }

    public GitLabNegatedEpicBoardIssueInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNegatedEpicBoardIssueInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNegatedEpicBoardIssueInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNegatedEpicBoardIssueInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabNegatedEpicBoardIssueInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNegatedEpicBoardIssueInput build() {
        return new GitLabNegatedEpicBoardIssueInput(labelName, authorUsername, myReactionEmoji, authorUsernames, customField);
    }
}
