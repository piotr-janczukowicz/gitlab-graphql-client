package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectIterationsFilterBuilder {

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

    private GitLabProjectIterationsFilterBuilder() {}

    public static GitLabProjectIterationsFilterBuilder builder() {
        return new GitLabProjectIterationsFilterBuilder();
    }

    public static GitLabProjectIterationsFilterBuilder builder(final GitLabProjectIterationsFilter from) {
        return new GitLabProjectIterationsFilterBuilder()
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

    public GitLabProjectIterationsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder state(final GitLabIterationState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder in(final List<GitLabIterationSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder iterationCadenceIds(final List<String> iterationCadenceIds) {
        this.iterationCadenceIds = iterationCadenceIds;
        return this;
    }

    public GitLabProjectIterationsFilterBuilder sort(final GitLabIterationSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectIterationsFilter build() {
        return new GitLabProjectIterationsFilter(timeframe, state, title, search, in, id, iid, includeAncestors, includeDescendants, iterationCadenceIds, sort);
    }
}
