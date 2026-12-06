package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicLinkedWorkItemsFilterBuilder {

    private GitLabWorkItemRelatedLinkType filter;

    private GitLabEpicLinkedWorkItemsFilterBuilder() {}

    public static GitLabEpicLinkedWorkItemsFilterBuilder builder() {
        return new GitLabEpicLinkedWorkItemsFilterBuilder();
    }

    public static GitLabEpicLinkedWorkItemsFilterBuilder builder(final GitLabEpicLinkedWorkItemsFilter from) {
        return new GitLabEpicLinkedWorkItemsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabEpicLinkedWorkItemsFilterBuilder filter(final GitLabWorkItemRelatedLinkType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabEpicLinkedWorkItemsFilter build() {
        return new GitLabEpicLinkedWorkItemsFilter(filter);
    }
}
