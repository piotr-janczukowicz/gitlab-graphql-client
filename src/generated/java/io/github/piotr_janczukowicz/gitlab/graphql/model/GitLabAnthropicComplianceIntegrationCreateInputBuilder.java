package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnthropicComplianceIntegrationCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String apiKey;

    private GitLabAnthropicComplianceIntegrationCreateInputBuilder() {}

    public static GitLabAnthropicComplianceIntegrationCreateInputBuilder builder() {
        return new GitLabAnthropicComplianceIntegrationCreateInputBuilder();
    }

    public static GitLabAnthropicComplianceIntegrationCreateInputBuilder builder(final GitLabAnthropicComplianceIntegrationCreateInput from) {
        return new GitLabAnthropicComplianceIntegrationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .apiKey(from.apiKey());
    }

    public GitLabAnthropicComplianceIntegrationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationCreateInputBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationCreateInput build() {
        return new GitLabAnthropicComplianceIntegrationCreateInput(clientMutationId, groupPath, apiKey);
    }
}
