package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryWikiPageFilterBuilder {

    private String slug;
    private String projectId;
    private String namespaceId;

    private GitLabQueryWikiPageFilterBuilder() {}

    public static GitLabQueryWikiPageFilterBuilder builder() {
        return new GitLabQueryWikiPageFilterBuilder();
    }

    public static GitLabQueryWikiPageFilterBuilder builder(final GitLabQueryWikiPageFilter from) {
        return new GitLabQueryWikiPageFilterBuilder()
                .slug(from.slug())
                .projectId(from.projectId())
                .namespaceId(from.namespaceId());
    }

    public GitLabQueryWikiPageFilterBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabQueryWikiPageFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryWikiPageFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryWikiPageFilter build() {
        return new GitLabQueryWikiPageFilter(slug, projectId, namespaceId);
    }
}
