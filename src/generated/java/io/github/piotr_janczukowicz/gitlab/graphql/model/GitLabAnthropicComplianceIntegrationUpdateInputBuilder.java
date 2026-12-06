package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnthropicComplianceIntegrationUpdateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String apiKey;
    private Boolean enabled;

    private GitLabAnthropicComplianceIntegrationUpdateInputBuilder() {}

    public static GitLabAnthropicComplianceIntegrationUpdateInputBuilder builder() {
        return new GitLabAnthropicComplianceIntegrationUpdateInputBuilder();
    }

    public static GitLabAnthropicComplianceIntegrationUpdateInputBuilder builder(final GitLabAnthropicComplianceIntegrationUpdateInput from) {
        return new GitLabAnthropicComplianceIntegrationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .apiKey(from.apiKey())
                .enabled(from.enabled());
    }

    public GitLabAnthropicComplianceIntegrationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationUpdateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationUpdateInputBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationUpdateInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabAnthropicComplianceIntegrationUpdateInput build() {
        return new GitLabAnthropicComplianceIntegrationUpdateInput(clientMutationId, groupPath, apiKey, enabled);
    }
}
