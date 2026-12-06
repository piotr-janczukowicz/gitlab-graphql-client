package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityCategoryDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabSecurityCategoryDestroyInputBuilder() {}

    public static GitLabSecurityCategoryDestroyInputBuilder builder() {
        return new GitLabSecurityCategoryDestroyInputBuilder();
    }

    public static GitLabSecurityCategoryDestroyInputBuilder builder(final GitLabSecurityCategoryDestroyInput from) {
        return new GitLabSecurityCategoryDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabSecurityCategoryDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityCategoryDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityCategoryDestroyInput build() {
        return new GitLabSecurityCategoryDestroyInput(clientMutationId, id);
    }
}
