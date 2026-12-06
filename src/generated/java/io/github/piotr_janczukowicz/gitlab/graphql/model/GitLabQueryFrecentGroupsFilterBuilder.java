package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryFrecentGroupsFilterBuilder {

    private Boolean scopeToOrganization;

    private GitLabQueryFrecentGroupsFilterBuilder() {}

    public static GitLabQueryFrecentGroupsFilterBuilder builder() {
        return new GitLabQueryFrecentGroupsFilterBuilder();
    }

    public static GitLabQueryFrecentGroupsFilterBuilder builder(final GitLabQueryFrecentGroupsFilter from) {
        return new GitLabQueryFrecentGroupsFilterBuilder()
                .scopeToOrganization(from.scopeToOrganization());
    }

    public GitLabQueryFrecentGroupsFilterBuilder scopeToOrganization(final Boolean scopeToOrganization) {
        this.scopeToOrganization = scopeToOrganization;
        return this;
    }

    public GitLabQueryFrecentGroupsFilter build() {
        return new GitLabQueryFrecentGroupsFilter(scopeToOrganization);
    }
}
