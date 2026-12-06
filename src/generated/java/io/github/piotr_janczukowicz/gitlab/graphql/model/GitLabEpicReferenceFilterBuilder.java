package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicReferenceFilterBuilder {

    private Boolean full;

    private GitLabEpicReferenceFilterBuilder() {}

    public static GitLabEpicReferenceFilterBuilder builder() {
        return new GitLabEpicReferenceFilterBuilder();
    }

    public static GitLabEpicReferenceFilterBuilder builder(final GitLabEpicReferenceFilter from) {
        return new GitLabEpicReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabEpicReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabEpicReferenceFilter build() {
        return new GitLabEpicReferenceFilter(full);
    }
}
