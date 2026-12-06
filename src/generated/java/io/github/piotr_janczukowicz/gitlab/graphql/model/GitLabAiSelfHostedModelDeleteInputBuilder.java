package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSelfHostedModelDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAiSelfHostedModelDeleteInputBuilder() {}

    public static GitLabAiSelfHostedModelDeleteInputBuilder builder() {
        return new GitLabAiSelfHostedModelDeleteInputBuilder();
    }

    public static GitLabAiSelfHostedModelDeleteInputBuilder builder(final GitLabAiSelfHostedModelDeleteInput from) {
        return new GitLabAiSelfHostedModelDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAiSelfHostedModelDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiSelfHostedModelDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiSelfHostedModelDeleteInput build() {
        return new GitLabAiSelfHostedModelDeleteInput(clientMutationId, id);
    }
}
