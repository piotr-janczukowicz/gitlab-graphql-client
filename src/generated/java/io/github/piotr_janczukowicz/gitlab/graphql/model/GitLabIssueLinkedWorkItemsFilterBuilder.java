package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueLinkedWorkItemsFilterBuilder {

    private GitLabWorkItemRelatedLinkType filter;

    private GitLabIssueLinkedWorkItemsFilterBuilder() {}

    public static GitLabIssueLinkedWorkItemsFilterBuilder builder() {
        return new GitLabIssueLinkedWorkItemsFilterBuilder();
    }

    public static GitLabIssueLinkedWorkItemsFilterBuilder builder(final GitLabIssueLinkedWorkItemsFilter from) {
        return new GitLabIssueLinkedWorkItemsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabIssueLinkedWorkItemsFilterBuilder filter(final GitLabWorkItemRelatedLinkType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabIssueLinkedWorkItemsFilter build() {
        return new GitLabIssueLinkedWorkItemsFilter(filter);
    }
}
