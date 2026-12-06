package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogAgentEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogAgentEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogAgentEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogAgentEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogAgentEffectiveVersionFilterBuilder builder(final GitLabAiCatalogAgentEffectiveVersionFilter from) {
        return new GitLabAiCatalogAgentEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogAgentEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogAgentEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogAgentEffectiveVersionFilter build() {
        return new GitLabAiCatalogAgentEffectiveVersionFilter(projectId, groupId);
    }
}
