package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdEnvironmentUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private GitLabCdEnvironmentTier tier;

    private GitLabCdEnvironmentUpdateInputBuilder() {}

    public static GitLabCdEnvironmentUpdateInputBuilder builder() {
        return new GitLabCdEnvironmentUpdateInputBuilder();
    }

    public static GitLabCdEnvironmentUpdateInputBuilder builder(final GitLabCdEnvironmentUpdateInput from) {
        return new GitLabCdEnvironmentUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .tier(from.tier());
    }

    public GitLabCdEnvironmentUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdEnvironmentUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdEnvironmentUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdEnvironmentUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdEnvironmentUpdateInputBuilder tier(final GitLabCdEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabCdEnvironmentUpdateInput build() {
        return new GitLabCdEnvironmentUpdateInput(clientMutationId, id, name, description, tier);
    }
}
