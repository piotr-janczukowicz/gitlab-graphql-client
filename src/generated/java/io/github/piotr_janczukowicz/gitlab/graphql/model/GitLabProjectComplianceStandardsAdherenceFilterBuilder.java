package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceStandardsAdherenceFilterBuilder {

    private GitLabComplianceStandardsProjectAdherenceInput filters;

    private GitLabProjectComplianceStandardsAdherenceFilterBuilder() {}

    public static GitLabProjectComplianceStandardsAdherenceFilterBuilder builder() {
        return new GitLabProjectComplianceStandardsAdherenceFilterBuilder();
    }

    public static GitLabProjectComplianceStandardsAdherenceFilterBuilder builder(final GitLabProjectComplianceStandardsAdherenceFilter from) {
        return new GitLabProjectComplianceStandardsAdherenceFilterBuilder()
                .filters(from.filters());
    }

    public GitLabProjectComplianceStandardsAdherenceFilterBuilder filters(final GitLabComplianceStandardsProjectAdherenceInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabProjectComplianceStandardsAdherenceFilter build() {
        return new GitLabProjectComplianceStandardsAdherenceFilter(filters);
    }
}
