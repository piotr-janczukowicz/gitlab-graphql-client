package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestWorkItemRelationsFilterBuilder {

    private List<GitLabMergeRequestWorkItemLinkType> types;

    private GitLabMergeRequestWorkItemRelationsFilterBuilder() {}

    public static GitLabMergeRequestWorkItemRelationsFilterBuilder builder() {
        return new GitLabMergeRequestWorkItemRelationsFilterBuilder();
    }

    public static GitLabMergeRequestWorkItemRelationsFilterBuilder builder(final GitLabMergeRequestWorkItemRelationsFilter from) {
        return new GitLabMergeRequestWorkItemRelationsFilterBuilder()
                .types(from.types());
    }

    public GitLabMergeRequestWorkItemRelationsFilterBuilder types(final List<GitLabMergeRequestWorkItemLinkType> types) {
        this.types = types;
        return this;
    }

    public GitLabMergeRequestWorkItemRelationsFilter build() {
        return new GitLabMergeRequestWorkItemRelationsFilter(types);
    }
}
