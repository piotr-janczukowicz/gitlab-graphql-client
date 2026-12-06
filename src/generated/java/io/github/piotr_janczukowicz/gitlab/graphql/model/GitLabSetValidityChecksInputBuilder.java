package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetValidityChecksInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Boolean enable;

    private GitLabSetValidityChecksInputBuilder() {}

    public static GitLabSetValidityChecksInputBuilder builder() {
        return new GitLabSetValidityChecksInputBuilder();
    }

    public static GitLabSetValidityChecksInputBuilder builder(final GitLabSetValidityChecksInput from) {
        return new GitLabSetValidityChecksInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .enable(from.enable());
    }

    public GitLabSetValidityChecksInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetValidityChecksInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetValidityChecksInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetValidityChecksInput build() {
        return new GitLabSetValidityChecksInput(clientMutationId, namespacePath, enable);
    }
}
