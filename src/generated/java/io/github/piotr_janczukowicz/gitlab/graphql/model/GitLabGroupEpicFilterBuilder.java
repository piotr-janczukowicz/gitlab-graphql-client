package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupEpicFilterBuilder {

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

    private GitLabGroupEpicFilterBuilder() {}

    public static GitLabGroupEpicFilterBuilder builder() {
        return new GitLabGroupEpicFilterBuilder();
    }

    public static GitLabGroupEpicFilterBuilder builder(final GitLabGroupEpicFilter from) {
        return new GitLabGroupEpicFilterBuilder()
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

    public GitLabGroupEpicFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupEpicFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEpicFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupEpicFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupEpicFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupEpicFilterBuilder state(final GitLabEpicState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupEpicFilterBuilder sort(final GitLabEpicSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupEpicFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupEpicFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupEpicFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupEpicFilterBuilder iidStartsWith(final String iidStartsWith) {
        this.iidStartsWith = iidStartsWith;
        return this;
    }

    public GitLabGroupEpicFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupEpicFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupEpicFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupEpicFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupEpicFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabGroupEpicFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEpicFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEpicFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupEpicFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupEpicFilterBuilder not(final GitLabNegatedEpicFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupEpicFilterBuilder or(final GitLabUnionedEpicFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabGroupEpicFilterBuilder topLevelHierarchyOnly(final Boolean topLevelHierarchyOnly) {
        this.topLevelHierarchyOnly = topLevelHierarchyOnly;
        return this;
    }

    public GitLabGroupEpicFilter build() {
        return new GitLabGroupEpicFilter(timeframe, search, in, iid, iids, state, sort, authorUsername, labelName, milestoneTitle, iidStartsWith, includeAncestorGroups, includeDescendantGroups, confidential, myReactionEmoji, subscribed, customField, createdAfter, createdBefore, updatedAfter, updatedBefore, not, or, topLevelHierarchyOnly);
    }
}
