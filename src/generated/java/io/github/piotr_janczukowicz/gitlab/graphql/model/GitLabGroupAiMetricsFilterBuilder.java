package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupAiMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;

    private GitLabGroupAiMetricsFilterBuilder() {}

    public static GitLabGroupAiMetricsFilterBuilder builder() {
        return new GitLabGroupAiMetricsFilterBuilder();
    }

    public static GitLabGroupAiMetricsFilterBuilder builder(final GitLabGroupAiMetricsFilter from) {
        return new GitLabGroupAiMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate());
    }

    public GitLabGroupAiMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupAiMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupAiMetricsFilter build() {
        return new GitLabGroupAiMetricsFilter(startDate, endDate);
    }
}
