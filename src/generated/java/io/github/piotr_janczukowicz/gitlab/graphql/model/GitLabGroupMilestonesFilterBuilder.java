package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupMilestonesFilterBuilder {

    private GitLabTimeframe timeframe;
    private List<String> ids;
    private GitLabMilestoneStateEnum state;
    private String title;
    private String searchTitle;
    private Instant containingDate;
    private GitLabMilestoneSort sort;
    private Boolean includeAncestors;
    private Boolean includeDescendants;

    private GitLabGroupMilestonesFilterBuilder() {}

    public static GitLabGroupMilestonesFilterBuilder builder() {
        return new GitLabGroupMilestonesFilterBuilder();
    }

    public static GitLabGroupMilestonesFilterBuilder builder(final GitLabGroupMilestonesFilter from) {
        return new GitLabGroupMilestonesFilterBuilder()
                .timeframe(from.timeframe())
                .ids(from.ids())
                .state(from.state())
                .title(from.title())
                .searchTitle(from.searchTitle())
                .containingDate(from.containingDate())
                .sort(from.sort())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants());
    }

    public GitLabGroupMilestonesFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder state(final GitLabMilestoneStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder searchTitle(final String searchTitle) {
        this.searchTitle = searchTitle;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder containingDate(final Instant containingDate) {
        this.containingDate = containingDate;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder sort(final GitLabMilestoneSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupMilestonesFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupMilestonesFilter build() {
        return new GitLabGroupMilestonesFilter(timeframe, ids, state, title, searchTitle, containingDate, sort, includeAncestors, includeDescendants);
    }
}
