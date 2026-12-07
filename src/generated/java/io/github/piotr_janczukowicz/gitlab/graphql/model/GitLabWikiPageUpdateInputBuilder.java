package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageUpdateInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String slug;
    private String title;
    private String content;
    private GitLabWikiPageFormat format;
    private String namespaceId;

    private GitLabWikiPageUpdateInputBuilder() {}

    public static GitLabWikiPageUpdateInputBuilder builder() {
        return new GitLabWikiPageUpdateInputBuilder();
    }

    public static GitLabWikiPageUpdateInputBuilder builder(final GitLabWikiPageUpdateInput from) {
        return new GitLabWikiPageUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .slug(from.slug())
                .title(from.title())
                .content(from.content())
                .format(from.format())
                .namespaceId(from.namespaceId());
    }

    public GitLabWikiPageUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder format(final GitLabWikiPageFormat format) {
        this.format = format;
        return this;
    }

    public GitLabWikiPageUpdateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabWikiPageUpdateInput build() {
        return new GitLabWikiPageUpdateInput(clientMutationId, projectId, slug, title, content, format, namespaceId);
    }
}
