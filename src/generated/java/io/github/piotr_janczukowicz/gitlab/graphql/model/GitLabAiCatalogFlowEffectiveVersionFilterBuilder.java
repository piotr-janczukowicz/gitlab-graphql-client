package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogFlowEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogFlowEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogFlowEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogFlowEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogFlowEffectiveVersionFilterBuilder builder(final GitLabAiCatalogFlowEffectiveVersionFilter from) {
        return new GitLabAiCatalogFlowEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogFlowEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogFlowEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogFlowEffectiveVersionFilter build() {
        return new GitLabAiCatalogFlowEffectiveVersionFilter(projectId, groupId);
    }
}
