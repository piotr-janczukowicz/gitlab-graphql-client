package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceControlStatusInputBuilder {

    private String complianceRequirementId;

    private GitLabProjectComplianceControlStatusInputBuilder() {}

    public static GitLabProjectComplianceControlStatusInputBuilder builder() {
        return new GitLabProjectComplianceControlStatusInputBuilder();
    }

    public static GitLabProjectComplianceControlStatusInputBuilder builder(final GitLabProjectComplianceControlStatusInput from) {
        return new GitLabProjectComplianceControlStatusInputBuilder()
                .complianceRequirementId(from.complianceRequirementId());
    }

    public GitLabProjectComplianceControlStatusInputBuilder complianceRequirementId(final String complianceRequirementId) {
        this.complianceRequirementId = complianceRequirementId;
        return this;
    }

    public GitLabProjectComplianceControlStatusInput build() {
        return new GitLabProjectComplianceControlStatusInput(complianceRequirementId);
    }
}
