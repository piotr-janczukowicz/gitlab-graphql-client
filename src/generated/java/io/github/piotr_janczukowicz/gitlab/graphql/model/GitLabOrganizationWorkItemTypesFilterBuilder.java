package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationWorkItemTypesFilterBuilder {

    private GitLabIssueType name;
    private Boolean onlyAvailable;

    private GitLabOrganizationWorkItemTypesFilterBuilder() {}

    public static GitLabOrganizationWorkItemTypesFilterBuilder builder() {
        return new GitLabOrganizationWorkItemTypesFilterBuilder();
    }

    public static GitLabOrganizationWorkItemTypesFilterBuilder builder(final GitLabOrganizationWorkItemTypesFilter from) {
        return new GitLabOrganizationWorkItemTypesFilterBuilder()
                .name(from.name())
                .onlyAvailable(from.onlyAvailable());
    }

    public GitLabOrganizationWorkItemTypesFilterBuilder name(final GitLabIssueType name) {
        this.name = name;
        return this;
    }

    public GitLabOrganizationWorkItemTypesFilterBuilder onlyAvailable(final Boolean onlyAvailable) {
        this.onlyAvailable = onlyAvailable;
        return this;
    }

    public GitLabOrganizationWorkItemTypesFilter build() {
        return new GitLabOrganizationWorkItemTypesFilter(name, onlyAvailable);
    }
}
