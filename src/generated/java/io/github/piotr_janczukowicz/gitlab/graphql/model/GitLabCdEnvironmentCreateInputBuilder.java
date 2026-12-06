package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdEnvironmentCreateInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String name;
    private String description;
    private GitLabCdEnvironmentTier tier;
    private GitLabCdEnvironmentDriverBindingInput environmentDriverBinding;

    private GitLabCdEnvironmentCreateInputBuilder() {}

    public static GitLabCdEnvironmentCreateInputBuilder builder() {
        return new GitLabCdEnvironmentCreateInputBuilder();
    }

    public static GitLabCdEnvironmentCreateInputBuilder builder(final GitLabCdEnvironmentCreateInput from) {
        return new GitLabCdEnvironmentCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .name(from.name())
                .description(from.description())
                .tier(from.tier())
                .environmentDriverBinding(from.environmentDriverBinding());
    }

    public GitLabCdEnvironmentCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdEnvironmentCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCdEnvironmentCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdEnvironmentCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdEnvironmentCreateInputBuilder tier(final GitLabCdEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabCdEnvironmentCreateInputBuilder environmentDriverBinding(final GitLabCdEnvironmentDriverBindingInput environmentDriverBinding) {
        this.environmentDriverBinding = environmentDriverBinding;
        return this;
    }

    public GitLabCdEnvironmentCreateInput build() {
        return new GitLabCdEnvironmentCreateInput(clientMutationId, organizationId, name, description, tier, environmentDriverBinding);
    }
}
