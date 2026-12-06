package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateCustomDashboardInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private GitLabJson config;

    private GitLabUpdateCustomDashboardInputBuilder() {}

    public static GitLabUpdateCustomDashboardInputBuilder builder() {
        return new GitLabUpdateCustomDashboardInputBuilder();
    }

    public static GitLabUpdateCustomDashboardInputBuilder builder(final GitLabUpdateCustomDashboardInput from) {
        return new GitLabUpdateCustomDashboardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .config(from.config());
    }

    public GitLabUpdateCustomDashboardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateCustomDashboardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateCustomDashboardInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUpdateCustomDashboardInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateCustomDashboardInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabUpdateCustomDashboardInput build() {
        return new GitLabUpdateCustomDashboardInput(clientMutationId, id, name, description, config);
    }
}
