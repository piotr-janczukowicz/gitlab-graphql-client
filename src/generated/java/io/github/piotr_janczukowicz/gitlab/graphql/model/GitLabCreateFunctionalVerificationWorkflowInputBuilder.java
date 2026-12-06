package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateFunctionalVerificationWorkflowInputBuilder {

    private String clientMutationId;
    private GitLabFunctionalVerificationCheckType checkType;
    private String fullPath;

    private GitLabCreateFunctionalVerificationWorkflowInputBuilder() {}

    public static GitLabCreateFunctionalVerificationWorkflowInputBuilder builder() {
        return new GitLabCreateFunctionalVerificationWorkflowInputBuilder();
    }

    public static GitLabCreateFunctionalVerificationWorkflowInputBuilder builder(final GitLabCreateFunctionalVerificationWorkflowInput from) {
        return new GitLabCreateFunctionalVerificationWorkflowInputBuilder()
                .clientMutationId(from.clientMutationId())
                .checkType(from.checkType())
                .fullPath(from.fullPath());
    }

    public GitLabCreateFunctionalVerificationWorkflowInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateFunctionalVerificationWorkflowInputBuilder checkType(final GitLabFunctionalVerificationCheckType checkType) {
        this.checkType = checkType;
        return this;
    }

    public GitLabCreateFunctionalVerificationWorkflowInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCreateFunctionalVerificationWorkflowInput build() {
        return new GitLabCreateFunctionalVerificationWorkflowInput(clientMutationId, checkType, fullPath);
    }
}
