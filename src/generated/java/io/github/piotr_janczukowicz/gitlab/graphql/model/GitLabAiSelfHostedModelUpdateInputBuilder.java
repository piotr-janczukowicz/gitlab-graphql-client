package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSelfHostedModelUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private GitLabAiAcceptedSelfHostedModels model;
    private String endpoint;
    private String apiToken;
    private String identifier;
    private String iamRole;
    private GitLabAiSelfHostedModelProvider provider;

    private GitLabAiSelfHostedModelUpdateInputBuilder() {}

    public static GitLabAiSelfHostedModelUpdateInputBuilder builder() {
        return new GitLabAiSelfHostedModelUpdateInputBuilder();
    }

    public static GitLabAiSelfHostedModelUpdateInputBuilder builder(final GitLabAiSelfHostedModelUpdateInput from) {
        return new GitLabAiSelfHostedModelUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .model(from.model())
                .endpoint(from.endpoint())
                .apiToken(from.apiToken())
                .identifier(from.identifier())
                .iamRole(from.iamRole())
                .provider(from.provider());
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder model(final GitLabAiAcceptedSelfHostedModels model) {
        this.model = model;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder iamRole(final String iamRole) {
        this.iamRole = iamRole;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInputBuilder provider(final GitLabAiSelfHostedModelProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitLabAiSelfHostedModelUpdateInput build() {
        return new GitLabAiSelfHostedModelUpdateInput(clientMutationId, id, name, model, endpoint, apiToken, identifier, iamRole, provider);
    }
}
