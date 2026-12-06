package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryLastCommitFilterBuilder {

    private String path;
    private String ref;
    private GitLabRefType refType;

    private GitLabRepositoryLastCommitFilterBuilder() {}

    public static GitLabRepositoryLastCommitFilterBuilder builder() {
        return new GitLabRepositoryLastCommitFilterBuilder();
    }

    public static GitLabRepositoryLastCommitFilterBuilder builder(final GitLabRepositoryLastCommitFilter from) {
        return new GitLabRepositoryLastCommitFilterBuilder()
                .path(from.path())
                .ref(from.ref())
                .refType(from.refType());
    }

    public GitLabRepositoryLastCommitFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabRepositoryLastCommitFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryLastCommitFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabRepositoryLastCommitFilter build() {
        return new GitLabRepositoryLastCommitFilter(path, ref, refType);
    }
}
