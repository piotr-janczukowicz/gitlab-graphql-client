package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabQueryRunnerUsageFilterBuilder {

    private GitLabCiRunnerType runnerType;
    private String fullPath;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer runnersLimit;

    private GitLabQueryRunnerUsageFilterBuilder() {}

    public static GitLabQueryRunnerUsageFilterBuilder builder() {
        return new GitLabQueryRunnerUsageFilterBuilder();
    }

    public static GitLabQueryRunnerUsageFilterBuilder builder(final GitLabQueryRunnerUsageFilter from) {
        return new GitLabQueryRunnerUsageFilterBuilder()
                .runnerType(from.runnerType())
                .fullPath(from.fullPath())
                .fromDate(from.fromDate())
                .toDate(from.toDate())
                .runnersLimit(from.runnersLimit());
    }

    public GitLabQueryRunnerUsageFilterBuilder runnerType(final GitLabCiRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabQueryRunnerUsageFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabQueryRunnerUsageFilterBuilder fromDate(final LocalDate fromDate) {
        this.fromDate = fromDate;
        return this;
    }

    public GitLabQueryRunnerUsageFilterBuilder toDate(final LocalDate toDate) {
        this.toDate = toDate;
        return this;
    }

    public GitLabQueryRunnerUsageFilterBuilder runnersLimit(final Integer runnersLimit) {
        this.runnersLimit = runnersLimit;
        return this;
    }

    public GitLabQueryRunnerUsageFilter build() {
        return new GitLabQueryRunnerUsageFilter(runnerType, fullPath, fromDate, toDate, runnersLimit);
    }
}
