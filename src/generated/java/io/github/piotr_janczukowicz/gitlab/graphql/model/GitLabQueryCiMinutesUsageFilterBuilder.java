package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabQueryCiMinutesUsageFilterBuilder {

    private String namespaceId;
    private LocalDate date;

    private GitLabQueryCiMinutesUsageFilterBuilder() {}

    public static GitLabQueryCiMinutesUsageFilterBuilder builder() {
        return new GitLabQueryCiMinutesUsageFilterBuilder();
    }

    public static GitLabQueryCiMinutesUsageFilterBuilder builder(final GitLabQueryCiMinutesUsageFilter from) {
        return new GitLabQueryCiMinutesUsageFilterBuilder()
                .namespaceId(from.namespaceId())
                .date(from.date());
    }

    public GitLabQueryCiMinutesUsageFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryCiMinutesUsageFilterBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitLabQueryCiMinutesUsageFilter build() {
        return new GitLabQueryCiMinutesUsageFilter(namespaceId, date);
    }
}
