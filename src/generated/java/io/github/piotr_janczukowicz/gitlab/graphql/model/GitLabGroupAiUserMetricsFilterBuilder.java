package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupAiUserMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabAiUserMetricsSort sort;

    private GitLabGroupAiUserMetricsFilterBuilder() {}

    public static GitLabGroupAiUserMetricsFilterBuilder builder() {
        return new GitLabGroupAiUserMetricsFilterBuilder();
    }

    public static GitLabGroupAiUserMetricsFilterBuilder builder(final GitLabGroupAiUserMetricsFilter from) {
        return new GitLabGroupAiUserMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .sort(from.sort());
    }

    public GitLabGroupAiUserMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupAiUserMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupAiUserMetricsFilterBuilder sort(final GitLabAiUserMetricsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAiUserMetricsFilter build() {
        return new GitLabGroupAiUserMetricsFilter(startDate, endDate, sort);
    }
}
