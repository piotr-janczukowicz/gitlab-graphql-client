package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder builder(final GitLabAiCatalogSoftwareFactoryLatestVersionFilter from) {
        return new GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogSoftwareFactoryLatestVersionFilter build() {
        return new GitLabAiCatalogSoftwareFactoryLatestVersionFilter(released);
    }
}
