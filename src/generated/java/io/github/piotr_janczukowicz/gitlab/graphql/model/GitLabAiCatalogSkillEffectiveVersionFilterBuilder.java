package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogSkillEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogSkillEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogSkillEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogSkillEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogSkillEffectiveVersionFilterBuilder builder(final GitLabAiCatalogSkillEffectiveVersionFilter from) {
        return new GitLabAiCatalogSkillEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogSkillEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogSkillEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogSkillEffectiveVersionFilter build() {
        return new GitLabAiCatalogSkillEffectiveVersionFilter(projectId, groupId);
    }
}
