package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSelfHostedModelCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabAiAcceptedSelfHostedModels model;
    private String endpoint;
    private String apiToken;
    private String identifier;
    private String iamRole;
    private GitLabAiSelfHostedModelProvider provider;

    private GitLabAiSelfHostedModelCreateInputBuilder() {}

    public static GitLabAiSelfHostedModelCreateInputBuilder builder() {
        return new GitLabAiSelfHostedModelCreateInputBuilder();
    }

    public static GitLabAiSelfHostedModelCreateInputBuilder builder(final GitLabAiSelfHostedModelCreateInput from) {
        return new GitLabAiSelfHostedModelCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .model(from.model())
                .endpoint(from.endpoint())
                .apiToken(from.apiToken())
                .identifier(from.identifier())
                .iamRole(from.iamRole())
                .provider(from.provider());
    }

    public GitLabAiSelfHostedModelCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder model(final GitLabAiAcceptedSelfHostedModels model) {
        this.model = model;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder iamRole(final String iamRole) {
        this.iamRole = iamRole;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInputBuilder provider(final GitLabAiSelfHostedModelProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitLabAiSelfHostedModelCreateInput build() {
        return new GitLabAiSelfHostedModelCreateInput(clientMutationId, name, model, endpoint, apiToken, identifier, iamRole, provider);
    }
}
