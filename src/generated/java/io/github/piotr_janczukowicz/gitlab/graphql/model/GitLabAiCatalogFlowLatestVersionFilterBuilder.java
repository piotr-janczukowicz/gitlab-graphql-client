package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogFlowLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogFlowLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogFlowLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogFlowLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogFlowLatestVersionFilterBuilder builder(final GitLabAiCatalogFlowLatestVersionFilter from) {
        return new GitLabAiCatalogFlowLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogFlowLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogFlowLatestVersionFilter build() {
        return new GitLabAiCatalogFlowLatestVersionFilter(released);
    }
}
