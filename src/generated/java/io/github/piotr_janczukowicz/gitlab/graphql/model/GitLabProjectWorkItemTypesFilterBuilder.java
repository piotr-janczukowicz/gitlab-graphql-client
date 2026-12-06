package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemTypesFilterBuilder {

    private GitLabIssueType name;
    private Boolean onlyAvailable;

    private GitLabProjectWorkItemTypesFilterBuilder() {}

    public static GitLabProjectWorkItemTypesFilterBuilder builder() {
        return new GitLabProjectWorkItemTypesFilterBuilder();
    }

    public static GitLabProjectWorkItemTypesFilterBuilder builder(final GitLabProjectWorkItemTypesFilter from) {
        return new GitLabProjectWorkItemTypesFilterBuilder()
                .name(from.name())
                .onlyAvailable(from.onlyAvailable());
    }

    public GitLabProjectWorkItemTypesFilterBuilder name(final GitLabIssueType name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWorkItemTypesFilterBuilder onlyAvailable(final Boolean onlyAvailable) {
        this.onlyAvailable = onlyAvailable;
        return this;
    }

    public GitLabProjectWorkItemTypesFilter build() {
        return new GitLabProjectWorkItemTypesFilter(name, onlyAvailable);
    }
}
