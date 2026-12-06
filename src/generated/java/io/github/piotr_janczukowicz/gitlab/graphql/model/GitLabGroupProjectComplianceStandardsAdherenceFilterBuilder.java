package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder {

    private GitLabComplianceStandardsAdherenceInput filters;

    private GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder() {}

    public static GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder builder() {
        return new GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder();
    }

    public static GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder builder(final GitLabGroupProjectComplianceStandardsAdherenceFilter from) {
        return new GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder()
                .filters(from.filters());
    }

    public GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder filters(final GitLabComplianceStandardsAdherenceInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabGroupProjectComplianceStandardsAdherenceFilter build() {
        return new GitLabGroupProjectComplianceStandardsAdherenceFilter(filters);
    }
}
