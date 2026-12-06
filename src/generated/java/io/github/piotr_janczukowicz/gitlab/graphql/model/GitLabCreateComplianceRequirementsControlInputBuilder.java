package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateComplianceRequirementsControlInputBuilder {

    private String clientMutationId;
    private String complianceRequirementId;
    private GitLabComplianceRequirementsControlInput params;

    private GitLabCreateComplianceRequirementsControlInputBuilder() {}

    public static GitLabCreateComplianceRequirementsControlInputBuilder builder() {
        return new GitLabCreateComplianceRequirementsControlInputBuilder();
    }

    public static GitLabCreateComplianceRequirementsControlInputBuilder builder(final GitLabCreateComplianceRequirementsControlInput from) {
        return new GitLabCreateComplianceRequirementsControlInputBuilder()
                .clientMutationId(from.clientMutationId())
                .complianceRequirementId(from.complianceRequirementId())
                .params(from.params());
    }

    public GitLabCreateComplianceRequirementsControlInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateComplianceRequirementsControlInputBuilder complianceRequirementId(final String complianceRequirementId) {
        this.complianceRequirementId = complianceRequirementId;
        return this;
    }

    public GitLabCreateComplianceRequirementsControlInputBuilder params(final GitLabComplianceRequirementsControlInput params) {
        this.params = params;
        return this;
    }

    public GitLabCreateComplianceRequirementsControlInput build() {
        return new GitLabCreateComplianceRequirementsControlInput(clientMutationId, complianceRequirementId, params);
    }
}
