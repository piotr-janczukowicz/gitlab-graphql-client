package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestLinkedWorkItemsFilterBuilder {

    private List<GitLabMergeRequestWorkItemLinkType> types;

    private GitLabMergeRequestLinkedWorkItemsFilterBuilder() {}

    public static GitLabMergeRequestLinkedWorkItemsFilterBuilder builder() {
        return new GitLabMergeRequestLinkedWorkItemsFilterBuilder();
    }

    public static GitLabMergeRequestLinkedWorkItemsFilterBuilder builder(final GitLabMergeRequestLinkedWorkItemsFilter from) {
        return new GitLabMergeRequestLinkedWorkItemsFilterBuilder()
                .types(from.types());
    }

    public GitLabMergeRequestLinkedWorkItemsFilterBuilder types(final List<GitLabMergeRequestWorkItemLinkType> types) {
        this.types = types;
        return this;
    }

    public GitLabMergeRequestLinkedWorkItemsFilter build() {
        return new GitLabMergeRequestLinkedWorkItemsFilter(types);
    }
}
