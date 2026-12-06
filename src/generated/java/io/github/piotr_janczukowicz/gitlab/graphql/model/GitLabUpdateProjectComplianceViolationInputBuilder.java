package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateProjectComplianceViolationInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabComplianceViolationStatus status;

    private GitLabUpdateProjectComplianceViolationInputBuilder() {}

    public static GitLabUpdateProjectComplianceViolationInputBuilder builder() {
        return new GitLabUpdateProjectComplianceViolationInputBuilder();
    }

    public static GitLabUpdateProjectComplianceViolationInputBuilder builder(final GitLabUpdateProjectComplianceViolationInput from) {
        return new GitLabUpdateProjectComplianceViolationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .status(from.status());
    }

    public GitLabUpdateProjectComplianceViolationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateProjectComplianceViolationInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateProjectComplianceViolationInputBuilder status(final GitLabComplianceViolationStatus status) {
        this.status = status;
        return this;
    }

    public GitLabUpdateProjectComplianceViolationInput build() {
        return new GitLabUpdateProjectComplianceViolationInput(clientMutationId, id, status);
    }
}
