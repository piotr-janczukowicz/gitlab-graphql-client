package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceRequirementStatusesFilterBuilder {

    private GitLabProjectRequirementComplianceStatusInput filters;
    private GitLabProjectComplianceRequirementStatusOrderBy orderBy;

    private GitLabProjectComplianceRequirementStatusesFilterBuilder() {}

    public static GitLabProjectComplianceRequirementStatusesFilterBuilder builder() {
        return new GitLabProjectComplianceRequirementStatusesFilterBuilder();
    }

    public static GitLabProjectComplianceRequirementStatusesFilterBuilder builder(final GitLabProjectComplianceRequirementStatusesFilter from) {
        return new GitLabProjectComplianceRequirementStatusesFilterBuilder()
                .filters(from.filters())
                .orderBy(from.orderBy());
    }

    public GitLabProjectComplianceRequirementStatusesFilterBuilder filters(final GitLabProjectRequirementComplianceStatusInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabProjectComplianceRequirementStatusesFilterBuilder orderBy(final GitLabProjectComplianceRequirementStatusOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectComplianceRequirementStatusesFilter build() {
        return new GitLabProjectComplianceRequirementStatusesFilter(filters, orderBy);
    }
}
