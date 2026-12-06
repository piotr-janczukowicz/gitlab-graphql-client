package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryPaginatedTreeFilterBuilder {

    private String path;
    private Boolean recursive;
    private String ref;
    private GitLabRefType refType;

    private GitLabRepositoryPaginatedTreeFilterBuilder() {}

    public static GitLabRepositoryPaginatedTreeFilterBuilder builder() {
        return new GitLabRepositoryPaginatedTreeFilterBuilder();
    }

    public static GitLabRepositoryPaginatedTreeFilterBuilder builder(final GitLabRepositoryPaginatedTreeFilter from) {
        return new GitLabRepositoryPaginatedTreeFilterBuilder()
                .path(from.path())
                .recursive(from.recursive())
                .ref(from.ref())
                .refType(from.refType());
    }

    public GitLabRepositoryPaginatedTreeFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabRepositoryPaginatedTreeFilterBuilder recursive(final Boolean recursive) {
        this.recursive = recursive;
        return this;
    }

    public GitLabRepositoryPaginatedTreeFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryPaginatedTreeFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabRepositoryPaginatedTreeFilter build() {
        return new GitLabRepositoryPaginatedTreeFilter(path, recursive, ref, refType);
    }
}
