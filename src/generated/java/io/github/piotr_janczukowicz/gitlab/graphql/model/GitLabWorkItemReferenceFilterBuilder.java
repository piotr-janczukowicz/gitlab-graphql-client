package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemReferenceFilterBuilder {

    private Boolean full;

    private GitLabWorkItemReferenceFilterBuilder() {}

    public static GitLabWorkItemReferenceFilterBuilder builder() {
        return new GitLabWorkItemReferenceFilterBuilder();
    }

    public static GitLabWorkItemReferenceFilterBuilder builder(final GitLabWorkItemReferenceFilter from) {
        return new GitLabWorkItemReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabWorkItemReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabWorkItemReferenceFilter build() {
        return new GitLabWorkItemReferenceFilter(full);
    }
}
