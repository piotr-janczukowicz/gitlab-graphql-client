package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateComplianceFrameworkInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private GitLabComplianceFrameworkInput params;

    private GitLabCreateComplianceFrameworkInputBuilder() {}

    public static GitLabCreateComplianceFrameworkInputBuilder builder() {
        return new GitLabCreateComplianceFrameworkInputBuilder();
    }

    public static GitLabCreateComplianceFrameworkInputBuilder builder(final GitLabCreateComplianceFrameworkInput from) {
        return new GitLabCreateComplianceFrameworkInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .params(from.params());
    }

    public GitLabCreateComplianceFrameworkInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateComplianceFrameworkInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabCreateComplianceFrameworkInputBuilder params(final GitLabComplianceFrameworkInput params) {
        this.params = params;
        return this;
    }

    public GitLabCreateComplianceFrameworkInput build() {
        return new GitLabCreateComplianceFrameworkInput(clientMutationId, namespacePath, params);
    }
}
