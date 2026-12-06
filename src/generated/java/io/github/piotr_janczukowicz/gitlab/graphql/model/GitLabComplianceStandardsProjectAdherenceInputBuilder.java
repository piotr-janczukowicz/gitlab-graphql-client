package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabComplianceStandardsProjectAdherenceInputBuilder {

    private GitLabComplianceStandardsAdherenceCheckName checkName;
    private GitLabComplianceStandardsAdherenceStandard standard;

    private GitLabComplianceStandardsProjectAdherenceInputBuilder() {}

    public static GitLabComplianceStandardsProjectAdherenceInputBuilder builder() {
        return new GitLabComplianceStandardsProjectAdherenceInputBuilder();
    }

    public static GitLabComplianceStandardsProjectAdherenceInputBuilder builder(final GitLabComplianceStandardsProjectAdherenceInput from) {
        return new GitLabComplianceStandardsProjectAdherenceInputBuilder()
                .checkName(from.checkName())
                .standard(from.standard());
    }

    public GitLabComplianceStandardsProjectAdherenceInputBuilder checkName(final GitLabComplianceStandardsAdherenceCheckName checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitLabComplianceStandardsProjectAdherenceInputBuilder standard(final GitLabComplianceStandardsAdherenceStandard standard) {
        this.standard = standard;
        return this;
    }

    public GitLabComplianceStandardsProjectAdherenceInput build() {
        return new GitLabComplianceStandardsProjectAdherenceInput(checkName, standard);
    }
}
