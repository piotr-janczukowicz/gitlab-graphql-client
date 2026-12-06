package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabProjectSetComplianceFrameworkInputBuilder {

    private String clientMutationId;
    private String projectId;
    private OptionalNull<String> complianceFrameworkId;

    private GitLabProjectSetComplianceFrameworkInputBuilder() {}

    public static GitLabProjectSetComplianceFrameworkInputBuilder builder() {
        return new GitLabProjectSetComplianceFrameworkInputBuilder();
    }

    public static GitLabProjectSetComplianceFrameworkInputBuilder builder(final GitLabProjectSetComplianceFrameworkInput from) {
        return new GitLabProjectSetComplianceFrameworkInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .complianceFrameworkId(from.complianceFrameworkId());
    }

    public GitLabProjectSetComplianceFrameworkInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSetComplianceFrameworkInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectSetComplianceFrameworkInputBuilder complianceFrameworkId(final OptionalNull<String> complianceFrameworkId) {
        this.complianceFrameworkId = complianceFrameworkId;
        return this;
    }

    public GitLabProjectSetComplianceFrameworkInput build() {
        return new GitLabProjectSetComplianceFrameworkInput(clientMutationId, projectId, complianceFrameworkId);
    }
}
