package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMilestonesFilterBuilder {

    private GitLabTimeframe timeframe;
    private List<String> ids;
    private GitLabMilestoneStateEnum state;
    private String title;
    private String searchTitle;
    private Instant containingDate;
    private GitLabMilestoneSort sort;
    private Boolean includeAncestors;

    private GitLabProjectMilestonesFilterBuilder() {}

    public static GitLabProjectMilestonesFilterBuilder builder() {
        return new GitLabProjectMilestonesFilterBuilder();
    }

    public static GitLabProjectMilestonesFilterBuilder builder(final GitLabProjectMilestonesFilter from) {
        return new GitLabProjectMilestonesFilterBuilder()
                .timeframe(from.timeframe())
                .ids(from.ids())
                .state(from.state())
                .title(from.title())
                .searchTitle(from.searchTitle())
                .containingDate(from.containingDate())
                .sort(from.sort())
                .includeAncestors(from.includeAncestors());
    }

    public GitLabProjectMilestonesFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder state(final GitLabMilestoneStateEnum state) {
        this.state = state;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder searchTitle(final String searchTitle) {
        this.searchTitle = searchTitle;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder containingDate(final Instant containingDate) {
        this.containingDate = containingDate;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder sort(final GitLabMilestoneSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMilestonesFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabProjectMilestonesFilter build() {
        return new GitLabProjectMilestonesFilter(timeframe, ids, state, title, searchTitle, containingDate, sort, includeAncestors);
    }
}
