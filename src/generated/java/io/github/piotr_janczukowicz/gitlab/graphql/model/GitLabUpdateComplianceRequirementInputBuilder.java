package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateComplianceRequirementInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabComplianceRequirementInput params;
    private List<GitLabComplianceRequirementsControlInput> controls;

    private GitLabUpdateComplianceRequirementInputBuilder() {}

    public static GitLabUpdateComplianceRequirementInputBuilder builder() {
        return new GitLabUpdateComplianceRequirementInputBuilder();
    }

    public static GitLabUpdateComplianceRequirementInputBuilder builder(final GitLabUpdateComplianceRequirementInput from) {
        return new GitLabUpdateComplianceRequirementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .params(from.params())
                .controls(from.controls());
    }

    public GitLabUpdateComplianceRequirementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateComplianceRequirementInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateComplianceRequirementInputBuilder params(final GitLabComplianceRequirementInput params) {
        this.params = params;
        return this;
    }

    public GitLabUpdateComplianceRequirementInputBuilder controls(final List<GitLabComplianceRequirementsControlInput> controls) {
        this.controls = controls;
        return this;
    }

    public GitLabUpdateComplianceRequirementInput build() {
        return new GitLabUpdateComplianceRequirementInput(clientMutationId, id, params, controls);
    }
}
