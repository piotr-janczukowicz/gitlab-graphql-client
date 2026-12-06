package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceWorkItemTypesFilterBuilder {

    private GitLabIssueType name;
    private Boolean onlyAvailable;

    private GitLabNamespaceWorkItemTypesFilterBuilder() {}

    public static GitLabNamespaceWorkItemTypesFilterBuilder builder() {
        return new GitLabNamespaceWorkItemTypesFilterBuilder();
    }

    public static GitLabNamespaceWorkItemTypesFilterBuilder builder(final GitLabNamespaceWorkItemTypesFilter from) {
        return new GitLabNamespaceWorkItemTypesFilterBuilder()
                .name(from.name())
                .onlyAvailable(from.onlyAvailable());
    }

    public GitLabNamespaceWorkItemTypesFilterBuilder name(final GitLabIssueType name) {
        this.name = name;
        return this;
    }

    public GitLabNamespaceWorkItemTypesFilterBuilder onlyAvailable(final Boolean onlyAvailable) {
        this.onlyAvailable = onlyAvailable;
        return this;
    }

    public GitLabNamespaceWorkItemTypesFilter build() {
        return new GitLabNamespaceWorkItemTypesFilter(name, onlyAvailable);
    }
}
