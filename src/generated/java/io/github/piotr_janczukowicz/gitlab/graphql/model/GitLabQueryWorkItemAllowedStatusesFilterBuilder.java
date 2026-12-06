package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryWorkItemAllowedStatusesFilterBuilder {

    private String name;

    private GitLabQueryWorkItemAllowedStatusesFilterBuilder() {}

    public static GitLabQueryWorkItemAllowedStatusesFilterBuilder builder() {
        return new GitLabQueryWorkItemAllowedStatusesFilterBuilder();
    }

    public static GitLabQueryWorkItemAllowedStatusesFilterBuilder builder(final GitLabQueryWorkItemAllowedStatusesFilter from) {
        return new GitLabQueryWorkItemAllowedStatusesFilterBuilder()
                .name(from.name());
    }

    public GitLabQueryWorkItemAllowedStatusesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabQueryWorkItemAllowedStatusesFilter build() {
        return new GitLabQueryWorkItemAllowedStatusesFilter(name);
    }
}
