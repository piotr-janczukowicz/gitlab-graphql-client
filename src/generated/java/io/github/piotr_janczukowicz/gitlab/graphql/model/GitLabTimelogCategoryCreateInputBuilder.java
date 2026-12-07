package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTimelogCategoryCreateInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private String name;
    private String description;

    private GitLabTimelogCategoryCreateInputBuilder() {}

    public static GitLabTimelogCategoryCreateInputBuilder builder() {
        return new GitLabTimelogCategoryCreateInputBuilder();
    }

    public static GitLabTimelogCategoryCreateInputBuilder builder(final GitLabTimelogCategoryCreateInput from) {
        return new GitLabTimelogCategoryCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .name(from.name())
                .description(from.description());
    }

    public GitLabTimelogCategoryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelogCategoryCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabTimelogCategoryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTimelogCategoryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabTimelogCategoryCreateInput build() {
        return new GitLabTimelogCategoryCreateInput(clientMutationId, namespaceId, name, description);
    }
}
