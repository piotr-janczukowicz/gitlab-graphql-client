package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEpicFiltersBuilder {

    private List<String> labelName;
    private String authorUsername;
    private String myReactionEmoji;
    private GitLabNegatedEpicBoardIssueInput not;
    private GitLabUnionedEpicFilterInput or;
    private String search;
    private Boolean confidential;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabEpicFiltersBuilder() {}

    public static GitLabEpicFiltersBuilder builder() {
        return new GitLabEpicFiltersBuilder();
    }

    public static GitLabEpicFiltersBuilder builder(final GitLabEpicFilters from) {
        return new GitLabEpicFiltersBuilder()
                .labelName(from.labelName())
                .authorUsername(from.authorUsername())
                .myReactionEmoji(from.myReactionEmoji())
                .not(from.not())
                .or(from.or())
                .search(from.search())
                .confidential(from.confidential())
                .customField(from.customField());
    }

    public GitLabEpicFiltersBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabEpicFiltersBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabEpicFiltersBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabEpicFiltersBuilder not(final GitLabNegatedEpicBoardIssueInput not) {
        this.not = not;
        return this;
    }

    public GitLabEpicFiltersBuilder or(final GitLabUnionedEpicFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabEpicFiltersBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabEpicFiltersBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabEpicFiltersBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabEpicFilters build() {
        return new GitLabEpicFilters(labelName, authorUsername, myReactionEmoji, not, or, search, confidential, customField);
    }
}
