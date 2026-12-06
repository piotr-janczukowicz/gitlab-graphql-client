package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdEnvironmentDriverBindingCreateInputBuilder {

    private String clientMutationId;
    private String environmentId;
    private GitLabCdEnvironmentDriverBindingInput environmentDriverBinding;

    private GitLabCdEnvironmentDriverBindingCreateInputBuilder() {}

    public static GitLabCdEnvironmentDriverBindingCreateInputBuilder builder() {
        return new GitLabCdEnvironmentDriverBindingCreateInputBuilder();
    }

    public static GitLabCdEnvironmentDriverBindingCreateInputBuilder builder(final GitLabCdEnvironmentDriverBindingCreateInput from) {
        return new GitLabCdEnvironmentDriverBindingCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .environmentId(from.environmentId())
                .environmentDriverBinding(from.environmentDriverBinding());
    }

    public GitLabCdEnvironmentDriverBindingCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdEnvironmentDriverBindingCreateInputBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitLabCdEnvironmentDriverBindingCreateInputBuilder environmentDriverBinding(final GitLabCdEnvironmentDriverBindingInput environmentDriverBinding) {
        this.environmentDriverBinding = environmentDriverBinding;
        return this;
    }

    public GitLabCdEnvironmentDriverBindingCreateInput build() {
        return new GitLabCdEnvironmentDriverBindingCreateInput(clientMutationId, environmentId, environmentDriverBinding);
    }
}
