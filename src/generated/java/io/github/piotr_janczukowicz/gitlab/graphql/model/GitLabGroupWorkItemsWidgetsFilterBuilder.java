package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsWidgetsFilterBuilder {

    private Boolean union;

    private GitLabGroupWorkItemsWidgetsFilterBuilder() {}

    public static GitLabGroupWorkItemsWidgetsFilterBuilder builder() {
        return new GitLabGroupWorkItemsWidgetsFilterBuilder();
    }

    public static GitLabGroupWorkItemsWidgetsFilterBuilder builder(final GitLabGroupWorkItemsWidgetsFilter from) {
        return new GitLabGroupWorkItemsWidgetsFilterBuilder()
                .union(from.union());
    }

    public GitLabGroupWorkItemsWidgetsFilterBuilder union(final Boolean union) {
        this.union = union;
        return this;
    }

    public GitLabGroupWorkItemsWidgetsFilter build() {
        return new GitLabGroupWorkItemsWidgetsFilter(union);
    }
}
