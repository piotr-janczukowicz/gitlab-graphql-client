package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdEnvironmentDriverBindingInputBuilder {

    private String driverRef;
    private GitLabJson driverConfig;

    private GitLabCdEnvironmentDriverBindingInputBuilder() {}

    public static GitLabCdEnvironmentDriverBindingInputBuilder builder() {
        return new GitLabCdEnvironmentDriverBindingInputBuilder();
    }

    public static GitLabCdEnvironmentDriverBindingInputBuilder builder(final GitLabCdEnvironmentDriverBindingInput from) {
        return new GitLabCdEnvironmentDriverBindingInputBuilder()
                .driverRef(from.driverRef())
                .driverConfig(from.driverConfig());
    }

    public GitLabCdEnvironmentDriverBindingInputBuilder driverRef(final String driverRef) {
        this.driverRef = driverRef;
        return this;
    }

    public GitLabCdEnvironmentDriverBindingInputBuilder driverConfig(final GitLabJson driverConfig) {
        this.driverConfig = driverConfig;
        return this;
    }

    public GitLabCdEnvironmentDriverBindingInput build() {
        return new GitLabCdEnvironmentDriverBindingInput(driverRef, driverConfig);
    }
}
