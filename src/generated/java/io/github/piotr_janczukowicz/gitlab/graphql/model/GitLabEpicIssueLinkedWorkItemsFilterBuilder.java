package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicIssueLinkedWorkItemsFilterBuilder {

    private GitLabWorkItemRelatedLinkType filter;

    private GitLabEpicIssueLinkedWorkItemsFilterBuilder() {}

    public static GitLabEpicIssueLinkedWorkItemsFilterBuilder builder() {
        return new GitLabEpicIssueLinkedWorkItemsFilterBuilder();
    }

    public static GitLabEpicIssueLinkedWorkItemsFilterBuilder builder(final GitLabEpicIssueLinkedWorkItemsFilter from) {
        return new GitLabEpicIssueLinkedWorkItemsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabEpicIssueLinkedWorkItemsFilterBuilder filter(final GitLabWorkItemRelatedLinkType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabEpicIssueLinkedWorkItemsFilter build() {
        return new GitLabEpicIssueLinkedWorkItemsFilter(filter);
    }
}
