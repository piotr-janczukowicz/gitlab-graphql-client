package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder {

    private GitLabWorkItemRelatedLinkType filter;

    private GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder() {}

    public static GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder builder() {
        return new GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder();
    }

    public static GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder builder(final GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter from) {
        return new GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder filter(final GitLabWorkItemRelatedLinkType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter build() {
        return new GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter(filter);
    }
}
