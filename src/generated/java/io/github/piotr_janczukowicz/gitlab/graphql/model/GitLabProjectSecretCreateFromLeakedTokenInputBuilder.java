package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretCreateFromLeakedTokenInputBuilder {

    private String clientMutationId;
    private String vulnerabilityId;
    private String name;
    private String description;

    private GitLabProjectSecretCreateFromLeakedTokenInputBuilder() {}

    public static GitLabProjectSecretCreateFromLeakedTokenInputBuilder builder() {
        return new GitLabProjectSecretCreateFromLeakedTokenInputBuilder();
    }

    public static GitLabProjectSecretCreateFromLeakedTokenInputBuilder builder(final GitLabProjectSecretCreateFromLeakedTokenInput from) {
        return new GitLabProjectSecretCreateFromLeakedTokenInputBuilder()
                .clientMutationId(from.clientMutationId())
                .vulnerabilityId(from.vulnerabilityId())
                .name(from.name())
                .description(from.description());
    }

    public GitLabProjectSecretCreateFromLeakedTokenInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretCreateFromLeakedTokenInputBuilder vulnerabilityId(final String vulnerabilityId) {
        this.vulnerabilityId = vulnerabilityId;
        return this;
    }

    public GitLabProjectSecretCreateFromLeakedTokenInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSecretCreateFromLeakedTokenInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSecretCreateFromLeakedTokenInput build() {
        return new GitLabProjectSecretCreateFromLeakedTokenInput(clientMutationId, vulnerabilityId, name, description);
    }
}
