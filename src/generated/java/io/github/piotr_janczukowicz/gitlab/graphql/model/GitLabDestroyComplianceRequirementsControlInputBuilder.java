package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyComplianceRequirementsControlInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyComplianceRequirementsControlInputBuilder() {}

    public static GitLabDestroyComplianceRequirementsControlInputBuilder builder() {
        return new GitLabDestroyComplianceRequirementsControlInputBuilder();
    }

    public static GitLabDestroyComplianceRequirementsControlInputBuilder builder(final GitLabDestroyComplianceRequirementsControlInput from) {
        return new GitLabDestroyComplianceRequirementsControlInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyComplianceRequirementsControlInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyComplianceRequirementsControlInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyComplianceRequirementsControlInput build() {
        return new GitLabDestroyComplianceRequirementsControlInput(clientMutationId, id);
    }
}
