package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAutocompletedUserWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabAutocompletedUserWorkspacesFilterBuilder() {}

    public static GitLabAutocompletedUserWorkspacesFilterBuilder builder() {
        return new GitLabAutocompletedUserWorkspacesFilterBuilder();
    }

    public static GitLabAutocompletedUserWorkspacesFilterBuilder builder(final GitLabAutocompletedUserWorkspacesFilter from) {
        return new GitLabAutocompletedUserWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabAutocompletedUserWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabAutocompletedUserWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabAutocompletedUserWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabAutocompletedUserWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabAutocompletedUserWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabAutocompletedUserWorkspacesFilter build() {
        return new GitLabAutocompletedUserWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
