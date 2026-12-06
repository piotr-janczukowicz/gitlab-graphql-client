package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAddOnUserWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabAddOnUserWorkspacesFilterBuilder() {}

    public static GitLabAddOnUserWorkspacesFilterBuilder builder() {
        return new GitLabAddOnUserWorkspacesFilterBuilder();
    }

    public static GitLabAddOnUserWorkspacesFilterBuilder builder(final GitLabAddOnUserWorkspacesFilter from) {
        return new GitLabAddOnUserWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabAddOnUserWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabAddOnUserWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabAddOnUserWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabAddOnUserWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabAddOnUserWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabAddOnUserWorkspacesFilter build() {
        return new GitLabAddOnUserWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
