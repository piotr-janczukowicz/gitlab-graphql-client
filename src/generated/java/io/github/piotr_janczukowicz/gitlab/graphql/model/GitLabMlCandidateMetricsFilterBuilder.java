package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlCandidateMetricsFilterBuilder {

    private String name;

    private GitLabMlCandidateMetricsFilterBuilder() {}

    public static GitLabMlCandidateMetricsFilterBuilder builder() {
        return new GitLabMlCandidateMetricsFilterBuilder();
    }

    public static GitLabMlCandidateMetricsFilterBuilder builder(final GitLabMlCandidateMetricsFilter from) {
        return new GitLabMlCandidateMetricsFilterBuilder()
                .name(from.name());
    }

    public GitLabMlCandidateMetricsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlCandidateMetricsFilter build() {
        return new GitLabMlCandidateMetricsFilter(name);
    }
}
