package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityCategoryUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private String id;
    private String name;
    private String namespaceId;

    private GitLabSecurityCategoryUpdateInputBuilder() {}

    public static GitLabSecurityCategoryUpdateInputBuilder builder() {
        return new GitLabSecurityCategoryUpdateInputBuilder();
    }

    public static GitLabSecurityCategoryUpdateInputBuilder builder(final GitLabSecurityCategoryUpdateInput from) {
        return new GitLabSecurityCategoryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .id(from.id())
                .name(from.name())
                .namespaceId(from.namespaceId());
    }

    public GitLabSecurityCategoryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityCategoryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityCategoryUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityCategoryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityCategoryUpdateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabSecurityCategoryUpdateInput build() {
        return new GitLabSecurityCategoryUpdateInput(clientMutationId, description, id, name, namespaceId);
    }
}
