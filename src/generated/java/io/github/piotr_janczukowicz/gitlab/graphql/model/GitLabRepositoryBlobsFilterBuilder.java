package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryBlobsFilterBuilder {

    private String ref;
    private GitLabRefType refType;

    private GitLabRepositoryBlobsFilterBuilder() {}

    public static GitLabRepositoryBlobsFilterBuilder builder() {
        return new GitLabRepositoryBlobsFilterBuilder();
    }

    public static GitLabRepositoryBlobsFilterBuilder builder(final GitLabRepositoryBlobsFilter from) {
        return new GitLabRepositoryBlobsFilterBuilder()
                .ref(from.ref())
                .refType(from.refType());
    }

    public GitLabRepositoryBlobsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryBlobsFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabRepositoryBlobsFilter build() {
        return new GitLabRepositoryBlobsFilter(ref, refType);
    }
}
