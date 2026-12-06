package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnthropicComplianceIntegrationDeleteInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabAnthropicComplianceIntegrationDeleteInputBuilder() {}

    public static GitLabAnthropicComplianceIntegrationDeleteInputBuilder builder() {
        return new GitLabAnthropicComplianceIntegrationDeleteInputBuilder();
    }

    public static GitLabAnthropicComplianceIntegrationDeleteInputBuilder builder(final GitLabAnthropicComplianceIntegrationDeleteInput from) {
        return new GitLabAnthropicComplianceIntegrationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabAnthropicComplianceIntegrationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationDeleteInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationDeleteInput build() {
        return new GitLabAnthropicComplianceIntegrationDeleteInput(clientMutationId, groupPath);
    }
}
