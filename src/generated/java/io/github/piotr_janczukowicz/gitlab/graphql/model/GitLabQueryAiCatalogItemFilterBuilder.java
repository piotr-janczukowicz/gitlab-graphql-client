package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiCatalogItemFilterBuilder {

    private Boolean showSoftDeleted;

    private GitLabQueryAiCatalogItemFilterBuilder() {}

    public static GitLabQueryAiCatalogItemFilterBuilder builder() {
        return new GitLabQueryAiCatalogItemFilterBuilder();
    }

    public static GitLabQueryAiCatalogItemFilterBuilder builder(final GitLabQueryAiCatalogItemFilter from) {
        return new GitLabQueryAiCatalogItemFilterBuilder()
                .showSoftDeleted(from.showSoftDeleted());
    }

    public GitLabQueryAiCatalogItemFilterBuilder showSoftDeleted(final Boolean showSoftDeleted) {
        this.showSoftDeleted = showSoftDeleted;
        return this;
    }

    public GitLabQueryAiCatalogItemFilter build() {
        return new GitLabQueryAiCatalogItemFilter(showSoftDeleted);
    }
}
