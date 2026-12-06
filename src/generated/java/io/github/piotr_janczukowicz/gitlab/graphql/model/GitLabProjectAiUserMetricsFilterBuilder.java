package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectAiUserMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabAiUserMetricsSort sort;

    private GitLabProjectAiUserMetricsFilterBuilder() {}

    public static GitLabProjectAiUserMetricsFilterBuilder builder() {
        return new GitLabProjectAiUserMetricsFilterBuilder();
    }

    public static GitLabProjectAiUserMetricsFilterBuilder builder(final GitLabProjectAiUserMetricsFilter from) {
        return new GitLabProjectAiUserMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .sort(from.sort());
    }

    public GitLabProjectAiUserMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectAiUserMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabProjectAiUserMetricsFilterBuilder sort(final GitLabAiUserMetricsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAiUserMetricsFilter build() {
        return new GitLabProjectAiUserMetricsFilter(startDate, endDate, sort);
    }
}
