package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCreateComplianceRequirementInputBuilder {

    private String clientMutationId;
    private String complianceFrameworkId;
    private GitLabComplianceRequirementInput params;
    private List<GitLabComplianceRequirementsControlInput> controls;

    private GitLabCreateComplianceRequirementInputBuilder() {}

    public static GitLabCreateComplianceRequirementInputBuilder builder() {
        return new GitLabCreateComplianceRequirementInputBuilder();
    }

    public static GitLabCreateComplianceRequirementInputBuilder builder(final GitLabCreateComplianceRequirementInput from) {
        return new GitLabCreateComplianceRequirementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .complianceFrameworkId(from.complianceFrameworkId())
                .params(from.params())
                .controls(from.controls());
    }

    public GitLabCreateComplianceRequirementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateComplianceRequirementInputBuilder complianceFrameworkId(final String complianceFrameworkId) {
        this.complianceFrameworkId = complianceFrameworkId;
        return this;
    }

    public GitLabCreateComplianceRequirementInputBuilder params(final GitLabComplianceRequirementInput params) {
        this.params = params;
        return this;
    }

    public GitLabCreateComplianceRequirementInputBuilder controls(final List<GitLabComplianceRequirementsControlInput> controls) {
        this.controls = controls;
        return this;
    }

    public GitLabCreateComplianceRequirementInput build() {
        return new GitLabCreateComplianceRequirementInput(clientMutationId, complianceFrameworkId, params, controls);
    }
}
