package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateCustomDashboardInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String name;
    private String description;
    private GitLabJson config;
    private String namespaceId;

    private GitLabCreateCustomDashboardInputBuilder() {}

    public static GitLabCreateCustomDashboardInputBuilder builder() {
        return new GitLabCreateCustomDashboardInputBuilder();
    }

    public static GitLabCreateCustomDashboardInputBuilder builder(final GitLabCreateCustomDashboardInput from) {
        return new GitLabCreateCustomDashboardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .name(from.name())
                .description(from.description())
                .config(from.config())
                .namespaceId(from.namespaceId());
    }

    public GitLabCreateCustomDashboardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateCustomDashboardInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCreateCustomDashboardInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateCustomDashboardInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateCustomDashboardInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabCreateCustomDashboardInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabCreateCustomDashboardInput build() {
        return new GitLabCreateCustomDashboardInput(clientMutationId, organizationId, name, description, config, namespaceId);
    }
}
