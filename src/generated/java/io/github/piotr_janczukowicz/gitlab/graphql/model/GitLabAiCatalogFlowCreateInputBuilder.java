package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogFlowCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private String projectId;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String definition;

    private GitLabAiCatalogFlowCreateInputBuilder() {}

    public static GitLabAiCatalogFlowCreateInputBuilder builder() {
        return new GitLabAiCatalogFlowCreateInputBuilder();
    }

    public static GitLabAiCatalogFlowCreateInputBuilder builder(final GitLabAiCatalogFlowCreateInput from) {
        return new GitLabAiCatalogFlowCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .projectId(from.projectId())
                .isPublic(from.isPublic())
                .visibility(from.visibility())
                .release(from.release())
                .definition(from.definition());
    }

    public GitLabAiCatalogFlowCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogFlowCreateInputBuilder definition(final String definition) {
        this.definition = definition;
        return this;
    }

    public GitLabAiCatalogFlowCreateInput build() {
        return new GitLabAiCatalogFlowCreateInput(clientMutationId, description, name, projectId, isPublic, visibility, release, definition);
    }
}
