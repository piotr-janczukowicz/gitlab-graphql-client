package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogAgentLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogAgentLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogAgentLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogAgentLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogAgentLatestVersionFilterBuilder builder(final GitLabAiCatalogAgentLatestVersionFilter from) {
        return new GitLabAiCatalogAgentLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogAgentLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogAgentLatestVersionFilter build() {
        return new GitLabAiCatalogAgentLatestVersionFilter(released);
    }
}
