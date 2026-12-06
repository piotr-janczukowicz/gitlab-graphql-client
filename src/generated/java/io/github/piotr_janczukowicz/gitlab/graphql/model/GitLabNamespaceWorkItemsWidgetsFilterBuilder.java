package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceWorkItemsWidgetsFilterBuilder {

    private Boolean union;

    private GitLabNamespaceWorkItemsWidgetsFilterBuilder() {}

    public static GitLabNamespaceWorkItemsWidgetsFilterBuilder builder() {
        return new GitLabNamespaceWorkItemsWidgetsFilterBuilder();
    }

    public static GitLabNamespaceWorkItemsWidgetsFilterBuilder builder(final GitLabNamespaceWorkItemsWidgetsFilter from) {
        return new GitLabNamespaceWorkItemsWidgetsFilterBuilder()
                .union(from.union());
    }

    public GitLabNamespaceWorkItemsWidgetsFilterBuilder union(final Boolean union) {
        this.union = union;
        return this;
    }

    public GitLabNamespaceWorkItemsWidgetsFilter build() {
        return new GitLabNamespaceWorkItemsWidgetsFilter(union);
    }
}
