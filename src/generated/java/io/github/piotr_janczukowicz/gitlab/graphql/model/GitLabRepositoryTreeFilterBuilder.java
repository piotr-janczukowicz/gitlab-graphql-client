package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryTreeFilterBuilder {

    private String path;
    private Boolean recursive;
    private String ref;
    private GitLabRefType refType;

    private GitLabRepositoryTreeFilterBuilder() {}

    public static GitLabRepositoryTreeFilterBuilder builder() {
        return new GitLabRepositoryTreeFilterBuilder();
    }

    public static GitLabRepositoryTreeFilterBuilder builder(final GitLabRepositoryTreeFilter from) {
        return new GitLabRepositoryTreeFilterBuilder()
                .path(from.path())
                .recursive(from.recursive())
                .ref(from.ref())
                .refType(from.refType());
    }

    public GitLabRepositoryTreeFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabRepositoryTreeFilterBuilder recursive(final Boolean recursive) {
        this.recursive = recursive;
        return this;
    }

    public GitLabRepositoryTreeFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryTreeFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabRepositoryTreeFilter build() {
        return new GitLabRepositoryTreeFilter(path, recursive, ref, refType);
    }
}
