package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogSkillLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogSkillLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogSkillLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogSkillLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogSkillLatestVersionFilterBuilder builder(final GitLabAiCatalogSkillLatestVersionFilter from) {
        return new GitLabAiCatalogSkillLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogSkillLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogSkillLatestVersionFilter build() {
        return new GitLabAiCatalogSkillLatestVersionFilter(released);
    }
}
