package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogThirdPartyFlowCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private String projectId;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String definition;

    private GitLabAiCatalogThirdPartyFlowCreateInputBuilder() {}

    public static GitLabAiCatalogThirdPartyFlowCreateInputBuilder builder() {
        return new GitLabAiCatalogThirdPartyFlowCreateInputBuilder();
    }

    public static GitLabAiCatalogThirdPartyFlowCreateInputBuilder builder(final GitLabAiCatalogThirdPartyFlowCreateInput from) {
        return new GitLabAiCatalogThirdPartyFlowCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .projectId(from.projectId())
                .isPublic(from.isPublic())
                .visibility(from.visibility())
                .release(from.release())
                .definition(from.definition());
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInputBuilder definition(final String definition) {
        this.definition = definition;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowCreateInput build() {
        return new GitLabAiCatalogThirdPartyFlowCreateInput(clientMutationId, description, name, projectId, isPublic, visibility, release, definition);
    }
}
