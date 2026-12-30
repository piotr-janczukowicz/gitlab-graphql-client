package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabNamespaceMilestonesFilterBuilder {

    private GitLabTimeframe timeframe;
    private List<String> ids;
    private GitLabMilestoneStateEnum state;
    private String title;
    private String searchTitle;
    private Instant containingDate;
    private GitLabMilestoneSort sort;
    private Boolean includeAncestors;
    private Boolean includeDescendants;

    private GitLabNamespaceMilestonesFilterBuilder() {}

    public static GitLabNamespaceMilestonesFilterBuilder builder() {
        return new GitLabNamespaceMilestonesFilterBuilder();
    }

    public static GitLabNamespaceMilestonesFilterBuilder builder(final GitLabNamespaceMilestonesFilter from) {
        return new GitLabNamespaceMilestonesFilterBuilder()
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

    public GitLabNamespaceMilestonesFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder state(final GitLabMilestoneStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder searchTitle(final String searchTitle) {
        this.searchTitle = searchTitle;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder containingDate(final Instant containingDate) {
        this.containingDate = containingDate;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder sort(final GitLabMilestoneSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabNamespaceMilestonesFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabNamespaceMilestonesFilter build() {
        return new GitLabNamespaceMilestonesFilter(timeframe, ids, state, title, searchTitle, containingDate, sort, includeAncestors, includeDescendants);
    }
}
