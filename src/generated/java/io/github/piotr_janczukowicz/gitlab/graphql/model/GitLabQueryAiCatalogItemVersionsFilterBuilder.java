package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabQueryAiCatalogItemVersionsFilterBuilder {

    private Instant createdAfter;
    private Boolean excludeDeprecated;

    private GitLabQueryAiCatalogItemVersionsFilterBuilder() {}

    public static GitLabQueryAiCatalogItemVersionsFilterBuilder builder() {
        return new GitLabQueryAiCatalogItemVersionsFilterBuilder();
    }

    public static GitLabQueryAiCatalogItemVersionsFilterBuilder builder(final GitLabQueryAiCatalogItemVersionsFilter from) {
        return new GitLabQueryAiCatalogItemVersionsFilterBuilder()
                .createdAfter(from.createdAfter())
                .excludeDeprecated(from.excludeDeprecated());
    }

    public GitLabQueryAiCatalogItemVersionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabQueryAiCatalogItemVersionsFilterBuilder excludeDeprecated(final Boolean excludeDeprecated) {
        this.excludeDeprecated = excludeDeprecated;
        return this;
    }

    public GitLabQueryAiCatalogItemVersionsFilter build() {
        return new GitLabQueryAiCatalogItemVersionsFilter(createdAfter, excludeDeprecated);
    }
}
