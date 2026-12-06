package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProjectComplianceRequirementsStatusFilterBuilder {

    private GitLabGroupProjectRequirementComplianceStatusInput filters;
    private GitLabProjectComplianceRequirementStatusOrderBy orderBy;

    private GitLabGroupProjectComplianceRequirementsStatusFilterBuilder() {}

    public static GitLabGroupProjectComplianceRequirementsStatusFilterBuilder builder() {
        return new GitLabGroupProjectComplianceRequirementsStatusFilterBuilder();
    }

    public static GitLabGroupProjectComplianceRequirementsStatusFilterBuilder builder(final GitLabGroupProjectComplianceRequirementsStatusFilter from) {
        return new GitLabGroupProjectComplianceRequirementsStatusFilterBuilder()
                .filters(from.filters())
                .orderBy(from.orderBy());
    }

    public GitLabGroupProjectComplianceRequirementsStatusFilterBuilder filters(final GitLabGroupProjectRequirementComplianceStatusInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabGroupProjectComplianceRequirementsStatusFilterBuilder orderBy(final GitLabProjectComplianceRequirementStatusOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupProjectComplianceRequirementsStatusFilter build() {
        return new GitLabGroupProjectComplianceRequirementsStatusFilter(filters, orderBy);
    }
}
