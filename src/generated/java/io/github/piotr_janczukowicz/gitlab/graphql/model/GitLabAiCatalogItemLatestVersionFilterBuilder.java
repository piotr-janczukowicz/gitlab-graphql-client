package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogItemLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogItemLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogItemLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogItemLatestVersionFilterBuilder builder(final GitLabAiCatalogItemLatestVersionFilter from) {
        return new GitLabAiCatalogItemLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogItemLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogItemLatestVersionFilter build() {
        return new GitLabAiCatalogItemLatestVersionFilter(released);
    }
}
