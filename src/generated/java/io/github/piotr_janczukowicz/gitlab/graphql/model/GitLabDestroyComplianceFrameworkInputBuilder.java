package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyComplianceFrameworkInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyComplianceFrameworkInputBuilder() {}

    public static GitLabDestroyComplianceFrameworkInputBuilder builder() {
        return new GitLabDestroyComplianceFrameworkInputBuilder();
    }

    public static GitLabDestroyComplianceFrameworkInputBuilder builder(final GitLabDestroyComplianceFrameworkInput from) {
        return new GitLabDestroyComplianceFrameworkInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyComplianceFrameworkInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyComplianceFrameworkInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyComplianceFrameworkInput build() {
        return new GitLabDestroyComplianceFrameworkInput(clientMutationId, id);
    }
}
