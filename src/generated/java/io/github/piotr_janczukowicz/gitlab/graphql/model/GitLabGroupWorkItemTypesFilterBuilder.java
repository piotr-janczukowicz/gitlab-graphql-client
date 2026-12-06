package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemTypesFilterBuilder {

    private GitLabIssueType name;
    private Boolean onlyAvailable;

    private GitLabGroupWorkItemTypesFilterBuilder() {}

    public static GitLabGroupWorkItemTypesFilterBuilder builder() {
        return new GitLabGroupWorkItemTypesFilterBuilder();
    }

    public static GitLabGroupWorkItemTypesFilterBuilder builder(final GitLabGroupWorkItemTypesFilter from) {
        return new GitLabGroupWorkItemTypesFilterBuilder()
                .name(from.name())
                .onlyAvailable(from.onlyAvailable());
    }

    public GitLabGroupWorkItemTypesFilterBuilder name(final GitLabIssueType name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWorkItemTypesFilterBuilder onlyAvailable(final Boolean onlyAvailable) {
        this.onlyAvailable = onlyAvailable;
        return this;
    }

    public GitLabGroupWorkItemTypesFilter build() {
        return new GitLabGroupWorkItemTypesFilter(name, onlyAvailable);
    }
}
