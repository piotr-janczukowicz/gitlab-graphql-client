package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicReferenceFilterBuilder {

    private Boolean full;

    private GitLabBoardEpicReferenceFilterBuilder() {}

    public static GitLabBoardEpicReferenceFilterBuilder builder() {
        return new GitLabBoardEpicReferenceFilterBuilder();
    }

    public static GitLabBoardEpicReferenceFilterBuilder builder(final GitLabBoardEpicReferenceFilter from) {
        return new GitLabBoardEpicReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabBoardEpicReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabBoardEpicReferenceFilter build() {
        return new GitLabBoardEpicReferenceFilter(full);
    }
}
