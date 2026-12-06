package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupEpicsFilterBuilder {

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

    private GitLabGroupEpicsFilterBuilder() {}

    public static GitLabGroupEpicsFilterBuilder builder() {
        return new GitLabGroupEpicsFilterBuilder();
    }

    public static GitLabGroupEpicsFilterBuilder builder(final GitLabGroupEpicsFilter from) {
        return new GitLabGroupEpicsFilterBuilder()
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

    public GitLabGroupEpicsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder state(final GitLabEpicState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder sort(final GitLabEpicSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder iidStartsWith(final String iidStartsWith) {
        this.iidStartsWith = iidStartsWith;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder not(final GitLabNegatedEpicFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder or(final GitLabUnionedEpicFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabGroupEpicsFilterBuilder topLevelHierarchyOnly(final Boolean topLevelHierarchyOnly) {
        this.topLevelHierarchyOnly = topLevelHierarchyOnly;
        return this;
    }

    public GitLabGroupEpicsFilter build() {
        return new GitLabGroupEpicsFilter(timeframe, search, in, iid, iids, state, sort, authorUsername, labelName, milestoneTitle, iidStartsWith, includeAncestorGroups, includeDescendantGroups, confidential, myReactionEmoji, subscribed, customField, createdAfter, createdBefore, updatedAfter, updatedBefore, not, or, topLevelHierarchyOnly);
    }
}
