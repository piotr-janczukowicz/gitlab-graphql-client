package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder builder(final GitLabAiCatalogSoftwareFactoryEffectiveVersionFilter from) {
        return new GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogSoftwareFactoryEffectiveVersionFilter build() {
        return new GitLabAiCatalogSoftwareFactoryEffectiveVersionFilter(projectId, groupId);
    }
}
