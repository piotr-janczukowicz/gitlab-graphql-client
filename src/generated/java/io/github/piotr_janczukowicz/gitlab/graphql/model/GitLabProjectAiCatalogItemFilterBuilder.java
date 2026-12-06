package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAiCatalogItemFilterBuilder {

    private Boolean showSoftDeleted;

    private GitLabProjectAiCatalogItemFilterBuilder() {}

    public static GitLabProjectAiCatalogItemFilterBuilder builder() {
        return new GitLabProjectAiCatalogItemFilterBuilder();
    }

    public static GitLabProjectAiCatalogItemFilterBuilder builder(final GitLabProjectAiCatalogItemFilter from) {
        return new GitLabProjectAiCatalogItemFilterBuilder()
                .showSoftDeleted(from.showSoftDeleted());
    }

    public GitLabProjectAiCatalogItemFilterBuilder showSoftDeleted(final Boolean showSoftDeleted) {
        this.showSoftDeleted = showSoftDeleted;
        return this;
    }

    public GitLabProjectAiCatalogItemFilter build() {
        return new GitLabProjectAiCatalogItemFilter(showSoftDeleted);
    }
}
