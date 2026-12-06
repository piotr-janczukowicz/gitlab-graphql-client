package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabEpicChildrenFilterBuilder {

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

    private GitLabEpicChildrenFilterBuilder() {}

    public static GitLabEpicChildrenFilterBuilder builder() {
        return new GitLabEpicChildrenFilterBuilder();
    }

    public static GitLabEpicChildrenFilterBuilder builder(final GitLabEpicChildrenFilter from) {
        return new GitLabEpicChildrenFilterBuilder()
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

    public GitLabEpicChildrenFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder state(final GitLabEpicState state) {
        this.state = state;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder sort(final GitLabEpicSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder iidStartsWith(final String iidStartsWith) {
        this.iidStartsWith = iidStartsWith;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder not(final GitLabNegatedEpicFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder or(final GitLabUnionedEpicFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabEpicChildrenFilterBuilder topLevelHierarchyOnly(final Boolean topLevelHierarchyOnly) {
        this.topLevelHierarchyOnly = topLevelHierarchyOnly;
        return this;
    }

    public GitLabEpicChildrenFilter build() {
        return new GitLabEpicChildrenFilter(timeframe, search, in, iid, iids, state, sort, authorUsername, labelName, milestoneTitle, iidStartsWith, includeAncestorGroups, includeDescendantGroups, confidential, myReactionEmoji, subscribed, customField, createdAfter, createdBefore, updatedAfter, updatedBefore, not, or, topLevelHierarchyOnly);
    }
}
