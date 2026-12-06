package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogFlowUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String name;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String definition;
    private GitLabAiCatalogVersionBump versionBump;

    private GitLabAiCatalogFlowUpdateInputBuilder() {}

    public static GitLabAiCatalogFlowUpdateInputBuilder builder() {
        return new GitLabAiCatalogFlowUpdateInputBuilder();
    }

    public static GitLabAiCatalogFlowUpdateInputBuilder builder(final GitLabAiCatalogFlowUpdateInput from) {
        return new GitLabAiCatalogFlowUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .isPublic(from.isPublic())
                .visibility(from.visibility())
                .release(from.release())
                .definition(from.definition())
                .versionBump(from.versionBump());
    }

    public GitLabAiCatalogFlowUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder definition(final String definition) {
        this.definition = definition;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInputBuilder versionBump(final GitLabAiCatalogVersionBump versionBump) {
        this.versionBump = versionBump;
        return this;
    }

    public GitLabAiCatalogFlowUpdateInput build() {
        return new GitLabAiCatalogFlowUpdateInput(clientMutationId, id, description, name, isPublic, visibility, release, definition, versionBump);
    }
}
