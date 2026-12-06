package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSelfHostedModelConnectionCheckInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabAiAcceptedSelfHostedModels model;
    private String endpoint;
    private String apiToken;
    private String identifier;
    private String iamRole;
    private GitLabAiSelfHostedModelProvider provider;

    private GitLabAiSelfHostedModelConnectionCheckInputBuilder() {}

    public static GitLabAiSelfHostedModelConnectionCheckInputBuilder builder() {
        return new GitLabAiSelfHostedModelConnectionCheckInputBuilder();
    }

    public static GitLabAiSelfHostedModelConnectionCheckInputBuilder builder(final GitLabAiSelfHostedModelConnectionCheckInput from) {
        return new GitLabAiSelfHostedModelConnectionCheckInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .model(from.model())
                .endpoint(from.endpoint())
                .apiToken(from.apiToken())
                .identifier(from.identifier())
                .iamRole(from.iamRole())
                .provider(from.provider());
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder model(final GitLabAiAcceptedSelfHostedModels model) {
        this.model = model;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder iamRole(final String iamRole) {
        this.iamRole = iamRole;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInputBuilder provider(final GitLabAiSelfHostedModelProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitLabAiSelfHostedModelConnectionCheckInput build() {
        return new GitLabAiSelfHostedModelConnectionCheckInput(clientMutationId, name, model, endpoint, apiToken, identifier, iamRole, provider);
    }
}
