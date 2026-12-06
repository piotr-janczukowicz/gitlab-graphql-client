package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryWorkItemsByReferenceFilterBuilder {

    private String contextNamespacePath;

    private GitLabQueryWorkItemsByReferenceFilterBuilder() {}

    public static GitLabQueryWorkItemsByReferenceFilterBuilder builder() {
        return new GitLabQueryWorkItemsByReferenceFilterBuilder();
    }

    public static GitLabQueryWorkItemsByReferenceFilterBuilder builder(final GitLabQueryWorkItemsByReferenceFilter from) {
        return new GitLabQueryWorkItemsByReferenceFilterBuilder()
                .contextNamespacePath(from.contextNamespacePath());
    }

    public GitLabQueryWorkItemsByReferenceFilterBuilder contextNamespacePath(final String contextNamespacePath) {
        this.contextNamespacePath = contextNamespacePath;
        return this;
    }

    public GitLabQueryWorkItemsByReferenceFilter build() {
        return new GitLabQueryWorkItemsByReferenceFilter(contextNamespacePath);
    }
}
