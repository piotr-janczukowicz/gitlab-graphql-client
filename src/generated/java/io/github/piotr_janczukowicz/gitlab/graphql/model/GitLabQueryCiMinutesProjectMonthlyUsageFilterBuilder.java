package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder {

    private String namespaceId;
    private LocalDate date;

    private GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder() {}

    public static GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder builder() {
        return new GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder();
    }

    public static GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder builder(final GitLabQueryCiMinutesProjectMonthlyUsageFilter from) {
        return new GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder()
                .namespaceId(from.namespaceId())
                .date(from.date());
    }

    public GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitLabQueryCiMinutesProjectMonthlyUsageFilter build() {
        return new GitLabQueryCiMinutesProjectMonthlyUsageFilter(namespaceId, date);
    }
}
