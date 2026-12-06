package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityCategoryCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean multipleSelection;
    private String name;
    private String namespaceId;

    private GitLabSecurityCategoryCreateInputBuilder() {}

    public static GitLabSecurityCategoryCreateInputBuilder builder() {
        return new GitLabSecurityCategoryCreateInputBuilder();
    }

    public static GitLabSecurityCategoryCreateInputBuilder builder(final GitLabSecurityCategoryCreateInput from) {
        return new GitLabSecurityCategoryCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .multipleSelection(from.multipleSelection())
                .name(from.name())
                .namespaceId(from.namespaceId());
    }

    public GitLabSecurityCategoryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityCategoryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityCategoryCreateInputBuilder multipleSelection(final Boolean multipleSelection) {
        this.multipleSelection = multipleSelection;
        return this;
    }

    public GitLabSecurityCategoryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityCategoryCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabSecurityCategoryCreateInput build() {
        return new GitLabSecurityCategoryCreateInput(clientMutationId, description, multipleSelection, name, namespaceId);
    }
}
