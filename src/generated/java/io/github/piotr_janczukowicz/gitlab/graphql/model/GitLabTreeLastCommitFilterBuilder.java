package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTreeLastCommitFilterBuilder {

    private String path;
    private String ref;
    private GitLabRefType refType;

    private GitLabTreeLastCommitFilterBuilder() {}

    public static GitLabTreeLastCommitFilterBuilder builder() {
        return new GitLabTreeLastCommitFilterBuilder();
    }

    public static GitLabTreeLastCommitFilterBuilder builder(final GitLabTreeLastCommitFilter from) {
        return new GitLabTreeLastCommitFilterBuilder()
                .path(from.path())
                .ref(from.ref())
                .refType(from.refType());
    }

    public GitLabTreeLastCommitFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabTreeLastCommitFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabTreeLastCommitFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabTreeLastCommitFilter build() {
        return new GitLabTreeLastCommitFilter(path, ref, refType);
    }
}
