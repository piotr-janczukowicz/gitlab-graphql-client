package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabCurrentUserCreditsUsageFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> flowTypes;

    private GitLabCurrentUserCreditsUsageFilterBuilder() {}

    public static GitLabCurrentUserCreditsUsageFilterBuilder builder() {
        return new GitLabCurrentUserCreditsUsageFilterBuilder();
    }

    public static GitLabCurrentUserCreditsUsageFilterBuilder builder(final GitLabCurrentUserCreditsUsageFilter from) {
        return new GitLabCurrentUserCreditsUsageFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .flowTypes(from.flowTypes());
    }

    public GitLabCurrentUserCreditsUsageFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabCurrentUserCreditsUsageFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabCurrentUserCreditsUsageFilterBuilder flowTypes(final List<String> flowTypes) {
        this.flowTypes = flowTypes;
        return this;
    }

    public GitLabCurrentUserCreditsUsageFilter build() {
        return new GitLabCurrentUserCreditsUsageFilter(startDate, endDate, flowTypes);
    }
}
