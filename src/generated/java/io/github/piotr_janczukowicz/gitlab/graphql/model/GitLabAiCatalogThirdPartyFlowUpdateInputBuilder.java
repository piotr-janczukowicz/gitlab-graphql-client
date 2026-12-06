package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogThirdPartyFlowUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String name;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String definition;
    private GitLabAiCatalogVersionBump versionBump;

    private GitLabAiCatalogThirdPartyFlowUpdateInputBuilder() {}

    public static GitLabAiCatalogThirdPartyFlowUpdateInputBuilder builder() {
        return new GitLabAiCatalogThirdPartyFlowUpdateInputBuilder();
    }

    public static GitLabAiCatalogThirdPartyFlowUpdateInputBuilder builder(final GitLabAiCatalogThirdPartyFlowUpdateInput from) {
        return new GitLabAiCatalogThirdPartyFlowUpdateInputBuilder()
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

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder definition(final String definition) {
        this.definition = definition;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInputBuilder versionBump(final GitLabAiCatalogVersionBump versionBump) {
        this.versionBump = versionBump;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowUpdateInput build() {
        return new GitLabAiCatalogThirdPartyFlowUpdateInput(clientMutationId, id, description, name, isPublic, visibility, release, definition, versionBump);
    }
}
