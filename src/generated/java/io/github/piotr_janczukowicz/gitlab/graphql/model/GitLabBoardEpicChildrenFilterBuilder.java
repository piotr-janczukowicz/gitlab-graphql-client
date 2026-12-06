package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabBoardEpicChildrenFilterBuilder {

    private GitLabTimeframe timeframe;
    private String search;
    private List<GitLabIssuableSearchableField> in;
    private String iid;
    private List<String> iids;
    private GitLabEpicState state;
    private GitLabEpicSort sort;
    private String authorUsername;
    private List<String> labelName;
    private String milestoneTitle;
    private String iidStartsWith;
    private Boolean includeAncestorGroups;
    private Boolean includeDescendantGroups;
    private Boolean confidential;
    private String myReactionEmoji;
    private GitLabSubscriptionStatus subscribed;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private GitLabNegatedEpicFilterInput not;
    private GitLabUnionedEpicFilterInput or;
    private Boolean topLevelHierarchyOnly;

    private GitLabBoardEpicChildrenFilterBuilder() {}

    public static GitLabBoardEpicChildrenFilterBuilder builder() {
        return new GitLabBoardEpicChildrenFilterBuilder();
    }

    public static GitLabBoardEpicChildrenFilterBuilder builder(final GitLabBoardEpicChildrenFilter from) {
        return new GitLabBoardEpicChildrenFilterBuilder()
                .timeframe(from.timeframe())
                .search(from.search())
                .in(from.in())
                .iid(from.iid())
                .iids(from.iids())
                .state(from.state())
                .sort(from.sort())
                .authorUsername(from.authorUsername())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .iidStartsWith(from.iidStartsWith())
                .includeAncestorGroups(from.includeAncestorGroups())
                .includeDescendantGroups(from.includeDescendantGroups())
                .confidential(from.confidential())
                .myReactionEmoji(from.myReactionEmoji())
                .subscribed(from.subscribed())
                .customField(from.customField())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .not(from.not())
                .or(from.or())
                .topLevelHierarchyOnly(from.topLevelHierarchyOnly());
    }

    public GitLabBoardEpicChildrenFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder state(final GitLabEpicState state) {
        this.state = state;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder sort(final GitLabEpicSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder iidStartsWith(final String iidStartsWith) {
        this.iidStartsWith = iidStartsWith;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder not(final GitLabNegatedEpicFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder or(final GitLabUnionedEpicFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabBoardEpicChildrenFilterBuilder topLevelHierarchyOnly(final Boolean topLevelHierarchyOnly) {
        this.topLevelHierarchyOnly = topLevelHierarchyOnly;
        return this;
    }

    public GitLabBoardEpicChildrenFilter build() {
        return new GitLabBoardEpicChildrenFilter(timeframe, search, in, iid, iids, state, sort, authorUsername, labelName, milestoneTitle, iidStartsWith, includeAncestorGroups, includeDescendantGroups, confidential, myReactionEmoji, subscribed, customField, createdAfter, createdBefore, updatedAfter, updatedBefore, not, or, topLevelHierarchyOnly);
    }
}
