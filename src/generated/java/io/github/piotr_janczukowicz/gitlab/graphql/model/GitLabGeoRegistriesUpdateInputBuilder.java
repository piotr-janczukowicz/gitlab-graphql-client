package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoRegistriesUpdateInputBuilder {

    private String clientMutationId;
    private String registryId;
    private GitLabGeoRegistryAction action;

    private GitLabGeoRegistriesUpdateInputBuilder() {}

    public static GitLabGeoRegistriesUpdateInputBuilder builder() {
        return new GitLabGeoRegistriesUpdateInputBuilder();
    }

    public static GitLabGeoRegistriesUpdateInputBuilder builder(final GitLabGeoRegistriesUpdateInput from) {
        return new GitLabGeoRegistriesUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .registryId(from.registryId())
                .action(from.action());
    }

    public GitLabGeoRegistriesUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGeoRegistriesUpdateInputBuilder registryId(final String registryId) {
        this.registryId = registryId;
        return this;
    }

    public GitLabGeoRegistriesUpdateInputBuilder action(final GitLabGeoRegistryAction action) {
        this.action = action;
        return this;
    }

    public GitLabGeoRegistriesUpdateInput build() {
        return new GitLabGeoRegistriesUpdateInput(clientMutationId, registryId, action);
    }
}
