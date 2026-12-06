package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicLinkedWorkItemsFilterBuilder {

    private GitLabWorkItemRelatedLinkType filter;

    private GitLabBoardEpicLinkedWorkItemsFilterBuilder() {}

    public static GitLabBoardEpicLinkedWorkItemsFilterBuilder builder() {
        return new GitLabBoardEpicLinkedWorkItemsFilterBuilder();
    }

    public static GitLabBoardEpicLinkedWorkItemsFilterBuilder builder(final GitLabBoardEpicLinkedWorkItemsFilter from) {
        return new GitLabBoardEpicLinkedWorkItemsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabBoardEpicLinkedWorkItemsFilterBuilder filter(final GitLabWorkItemRelatedLinkType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabBoardEpicLinkedWorkItemsFilter build() {
        return new GitLabBoardEpicLinkedWorkItemsFilter(filter);
    }
}
