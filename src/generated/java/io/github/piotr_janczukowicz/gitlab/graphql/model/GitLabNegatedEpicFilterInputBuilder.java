package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedEpicFilterInputBuilder {

    private List<String> labelName;
    private String authorUsername;
    private String myReactionEmoji;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabNegatedEpicFilterInputBuilder() {}

    public static GitLabNegatedEpicFilterInputBuilder builder() {
        return new GitLabNegatedEpicFilterInputBuilder();
    }

    public static GitLabNegatedEpicFilterInputBuilder builder(final GitLabNegatedEpicFilterInput from) {
        return new GitLabNegatedEpicFilterInputBuilder()
                .labelName(from.labelName())
                .authorUsername(from.authorUsername())
                .myReactionEmoji(from.myReactionEmoji())
                .customField(from.customField());
    }

    public GitLabNegatedEpicFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNegatedEpicFilterInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNegatedEpicFilterInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNegatedEpicFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNegatedEpicFilterInput build() {
        return new GitLabNegatedEpicFilterInput(labelName, authorUsername, myReactionEmoji, customField);
    }
}
