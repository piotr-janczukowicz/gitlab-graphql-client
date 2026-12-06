package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogMcpServerSetBlockInputBuilder {

    private String clientMutationId;
    private String id;
    private String groupFullPath;
    private String projectFullPath;
    private Boolean blocked;

    private GitLabAiCatalogMcpServerSetBlockInputBuilder() {}

    public static GitLabAiCatalogMcpServerSetBlockInputBuilder builder() {
        return new GitLabAiCatalogMcpServerSetBlockInputBuilder();
    }

    public static GitLabAiCatalogMcpServerSetBlockInputBuilder builder(final GitLabAiCatalogMcpServerSetBlockInput from) {
        return new GitLabAiCatalogMcpServerSetBlockInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .groupFullPath(from.groupFullPath())
                .projectFullPath(from.projectFullPath())
                .blocked(from.blocked());
    }

    public GitLabAiCatalogMcpServerSetBlockInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogMcpServerSetBlockInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogMcpServerSetBlockInputBuilder groupFullPath(final String groupFullPath) {
        this.groupFullPath = groupFullPath;
        return this;
    }

    public GitLabAiCatalogMcpServerSetBlockInputBuilder projectFullPath(final String projectFullPath) {
        this.projectFullPath = projectFullPath;
        return this;
    }

    public GitLabAiCatalogMcpServerSetBlockInputBuilder blocked(final Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public GitLabAiCatalogMcpServerSetBlockInput build() {
        return new GitLabAiCatalogMcpServerSetBlockInput(clientMutationId, id, groupFullPath, projectFullPath, blocked);
    }
}
