package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupIterationsFilterBuilder {

    private GitLabTimeframe timeframe;
    private GitLabIterationState state;
    private String title;
    private String search;
    private List<GitLabIterationSearchableField> in;
    private String id;
    private String iid;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private List<String> iterationCadenceIds;
    private GitLabIterationSort sort;

    private GitLabGroupIterationsFilterBuilder() {}

    public static GitLabGroupIterationsFilterBuilder builder() {
        return new GitLabGroupIterationsFilterBuilder();
    }

    public static GitLabGroupIterationsFilterBuilder builder(final GitLabGroupIterationsFilter from) {
        return new GitLabGroupIterationsFilterBuilder()
                .timeframe(from.timeframe())
                .state(from.state())
                .title(from.title())
                .search(from.search())
                .in(from.in())
                .id(from.id())
                .iid(from.iid())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants())
                .iterationCadenceIds(from.iterationCadenceIds())
                .sort(from.sort());
    }

    public GitLabGroupIterationsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder state(final GitLabIterationState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder in(final List<GitLabIterationSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder iterationCadenceIds(final List<String> iterationCadenceIds) {
        this.iterationCadenceIds = iterationCadenceIds;
        return this;
    }

    public GitLabGroupIterationsFilterBuilder sort(final GitLabIterationSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupIterationsFilter build() {
        return new GitLabGroupIterationsFilter(timeframe, state, title, search, in, id, iid, includeAncestors, includeDescendants, iterationCadenceIds, sort);
    }
}
