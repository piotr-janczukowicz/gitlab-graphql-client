package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageCreateInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String title;
    private String content;
    private GitLabWikiPageFormat format;
    private String namespaceId;

    private GitLabWikiPageCreateInputBuilder() {}

    public static GitLabWikiPageCreateInputBuilder builder() {
        return new GitLabWikiPageCreateInputBuilder();
    }

    public static GitLabWikiPageCreateInputBuilder builder(final GitLabWikiPageCreateInput from) {
        return new GitLabWikiPageCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .title(from.title())
                .content(from.content())
                .format(from.format())
                .namespaceId(from.namespaceId());
    }

    public GitLabWikiPageCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWikiPageCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWikiPageCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWikiPageCreateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWikiPageCreateInputBuilder format(final GitLabWikiPageFormat format) {
        this.format = format;
        return this;
    }

    public GitLabWikiPageCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabWikiPageCreateInput build() {
        return new GitLabWikiPageCreateInput(clientMutationId, projectId, title, content, format, namespaceId);
    }
}
