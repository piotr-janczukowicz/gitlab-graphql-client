package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogItemEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogItemEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogItemEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogItemEffectiveVersionFilterBuilder builder(final GitLabAiCatalogItemEffectiveVersionFilter from) {
        return new GitLabAiCatalogItemEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogItemEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogItemEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogItemEffectiveVersionFilter build() {
        return new GitLabAiCatalogItemEffectiveVersionFilter(projectId, groupId);
    }
}
