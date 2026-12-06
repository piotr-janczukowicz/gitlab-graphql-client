package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAiCatalogItemConsumerForItemFilterBuilder {

    private Boolean includeInherited;

    private GitLabProjectAiCatalogItemConsumerForItemFilterBuilder() {}

    public static GitLabProjectAiCatalogItemConsumerForItemFilterBuilder builder() {
        return new GitLabProjectAiCatalogItemConsumerForItemFilterBuilder();
    }

    public static GitLabProjectAiCatalogItemConsumerForItemFilterBuilder builder(final GitLabProjectAiCatalogItemConsumerForItemFilter from) {
        return new GitLabProjectAiCatalogItemConsumerForItemFilterBuilder()
                .includeInherited(from.includeInherited());
    }

    public GitLabProjectAiCatalogItemConsumerForItemFilterBuilder includeInherited(final Boolean includeInherited) {
        this.includeInherited = includeInherited;
        return this;
    }

    public GitLabProjectAiCatalogItemConsumerForItemFilter build() {
        return new GitLabProjectAiCatalogItemConsumerForItemFilter(includeInherited);
    }
}
