package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabQuerySubscriptionUsageFilterBuilder {

    private String namespacePath;
    private String organizationId;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> flowTypes;

    private GitLabQuerySubscriptionUsageFilterBuilder() {}

    public static GitLabQuerySubscriptionUsageFilterBuilder builder() {
        return new GitLabQuerySubscriptionUsageFilterBuilder();
    }

    public static GitLabQuerySubscriptionUsageFilterBuilder builder(final GitLabQuerySubscriptionUsageFilter from) {
        return new GitLabQuerySubscriptionUsageFilterBuilder()
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .flowTypes(from.flowTypes());
    }

    public GitLabQuerySubscriptionUsageFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabQuerySubscriptionUsageFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabQuerySubscriptionUsageFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabQuerySubscriptionUsageFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabQuerySubscriptionUsageFilterBuilder flowTypes(final List<String> flowTypes) {
        this.flowTypes = flowTypes;
        return this;
    }

    public GitLabQuerySubscriptionUsageFilter build() {
        return new GitLabQuerySubscriptionUsageFilter(namespacePath, organizationId, startDate, endDate, flowTypes);
    }
}
