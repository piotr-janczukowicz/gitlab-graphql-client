package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogMcpServerBlockStatusFilterBuilder {

    private String groupFullPath;
    private String projectFullPath;

    private GitLabAiCatalogMcpServerBlockStatusFilterBuilder() {}

    public static GitLabAiCatalogMcpServerBlockStatusFilterBuilder builder() {
        return new GitLabAiCatalogMcpServerBlockStatusFilterBuilder();
    }

    public static GitLabAiCatalogMcpServerBlockStatusFilterBuilder builder(final GitLabAiCatalogMcpServerBlockStatusFilter from) {
        return new GitLabAiCatalogMcpServerBlockStatusFilterBuilder()
                .groupFullPath(from.groupFullPath())
                .projectFullPath(from.projectFullPath());
    }

    public GitLabAiCatalogMcpServerBlockStatusFilterBuilder groupFullPath(final String groupFullPath) {
        this.groupFullPath = groupFullPath;
        return this;
    }

    public GitLabAiCatalogMcpServerBlockStatusFilterBuilder projectFullPath(final String projectFullPath) {
        this.projectFullPath = projectFullPath;
        return this;
    }

    public GitLabAiCatalogMcpServerBlockStatusFilter build() {
        return new GitLabAiCatalogMcpServerBlockStatusFilter(groupFullPath, projectFullPath);
    }
}
