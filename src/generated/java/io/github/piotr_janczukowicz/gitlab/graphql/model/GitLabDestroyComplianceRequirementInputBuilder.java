package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyComplianceRequirementInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyComplianceRequirementInputBuilder() {}

    public static GitLabDestroyComplianceRequirementInputBuilder builder() {
        return new GitLabDestroyComplianceRequirementInputBuilder();
    }

    public static GitLabDestroyComplianceRequirementInputBuilder builder(final GitLabDestroyComplianceRequirementInput from) {
        return new GitLabDestroyComplianceRequirementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyComplianceRequirementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyComplianceRequirementInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyComplianceRequirementInput build() {
        return new GitLabDestroyComplianceRequirementInput(clientMutationId, id);
    }
}
