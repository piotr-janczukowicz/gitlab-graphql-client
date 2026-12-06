package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectAiMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;

    private GitLabProjectAiMetricsFilterBuilder() {}

    public static GitLabProjectAiMetricsFilterBuilder builder() {
        return new GitLabProjectAiMetricsFilterBuilder();
    }

    public static GitLabProjectAiMetricsFilterBuilder builder(final GitLabProjectAiMetricsFilter from) {
        return new GitLabProjectAiMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate());
    }

    public GitLabProjectAiMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectAiMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabProjectAiMetricsFilter build() {
        return new GitLabProjectAiMetricsFilter(startDate, endDate);
    }
}
