package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabQueryRunnerUsageByProjectFilterBuilder {

    private GitLabCiRunnerType runnerType;
    private String fullPath;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer projectsLimit;

    private GitLabQueryRunnerUsageByProjectFilterBuilder() {}

    public static GitLabQueryRunnerUsageByProjectFilterBuilder builder() {
        return new GitLabQueryRunnerUsageByProjectFilterBuilder();
    }

    public static GitLabQueryRunnerUsageByProjectFilterBuilder builder(final GitLabQueryRunnerUsageByProjectFilter from) {
        return new GitLabQueryRunnerUsageByProjectFilterBuilder()
                .runnerType(from.runnerType())
                .fullPath(from.fullPath())
                .fromDate(from.fromDate())
                .toDate(from.toDate())
                .projectsLimit(from.projectsLimit());
    }

    public GitLabQueryRunnerUsageByProjectFilterBuilder runnerType(final GitLabCiRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabQueryRunnerUsageByProjectFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabQueryRunnerUsageByProjectFilterBuilder fromDate(final LocalDate fromDate) {
        this.fromDate = fromDate;
        return this;
    }

    public GitLabQueryRunnerUsageByProjectFilterBuilder toDate(final LocalDate toDate) {
        this.toDate = toDate;
        return this;
    }

    public GitLabQueryRunnerUsageByProjectFilterBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabQueryRunnerUsageByProjectFilter build() {
        return new GitLabQueryRunnerUsageByProjectFilter(runnerType, fullPath, fromDate, toDate, projectsLimit);
    }
}
