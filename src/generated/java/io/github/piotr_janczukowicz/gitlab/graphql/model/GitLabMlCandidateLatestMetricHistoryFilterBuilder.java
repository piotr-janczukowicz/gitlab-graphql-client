package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlCandidateLatestMetricHistoryFilterBuilder {

    private Integer first;

    private GitLabMlCandidateLatestMetricHistoryFilterBuilder() {}

    public static GitLabMlCandidateLatestMetricHistoryFilterBuilder builder() {
        return new GitLabMlCandidateLatestMetricHistoryFilterBuilder();
    }

    public static GitLabMlCandidateLatestMetricHistoryFilterBuilder builder(final GitLabMlCandidateLatestMetricHistoryFilter from) {
        return new GitLabMlCandidateLatestMetricHistoryFilterBuilder()
                .first(from.first());
    }

    public GitLabMlCandidateLatestMetricHistoryFilterBuilder first(final Integer first) {
        this.first = first;
        return this;
    }

    public GitLabMlCandidateLatestMetricHistoryFilter build() {
        return new GitLabMlCandidateLatestMetricHistoryFilter(first);
    }
}
