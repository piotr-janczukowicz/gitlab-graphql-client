package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageDestroyInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String slug;
    private String namespaceId;

    private GitLabWikiPageDestroyInputBuilder() {}

    public static GitLabWikiPageDestroyInputBuilder builder() {
        return new GitLabWikiPageDestroyInputBuilder();
    }

    public static GitLabWikiPageDestroyInputBuilder builder(final GitLabWikiPageDestroyInput from) {
        return new GitLabWikiPageDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .slug(from.slug())
                .namespaceId(from.namespaceId());
    }

    public GitLabWikiPageDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWikiPageDestroyInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWikiPageDestroyInputBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabWikiPageDestroyInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabWikiPageDestroyInput build() {
        return new GitLabWikiPageDestroyInput(clientMutationId, projectId, slug, namespaceId);
    }
}
