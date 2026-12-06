package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRequirementComplianceStatusInputBuilder {

    private String requirementId;
    private String frameworkId;

    private GitLabProjectRequirementComplianceStatusInputBuilder() {}

    public static GitLabProjectRequirementComplianceStatusInputBuilder builder() {
        return new GitLabProjectRequirementComplianceStatusInputBuilder();
    }

    public static GitLabProjectRequirementComplianceStatusInputBuilder builder(final GitLabProjectRequirementComplianceStatusInput from) {
        return new GitLabProjectRequirementComplianceStatusInputBuilder()
                .requirementId(from.requirementId())
                .frameworkId(from.frameworkId());
    }

    public GitLabProjectRequirementComplianceStatusInputBuilder requirementId(final String requirementId) {
        this.requirementId = requirementId;
        return this;
    }

    public GitLabProjectRequirementComplianceStatusInputBuilder frameworkId(final String frameworkId) {
        this.frameworkId = frameworkId;
        return this;
    }

    public GitLabProjectRequirementComplianceStatusInput build() {
        return new GitLabProjectRequirementComplianceStatusInput(requirementId, frameworkId);
    }
}
