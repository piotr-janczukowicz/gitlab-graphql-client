package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserCoreWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabUserCoreWorkspacesFilterBuilder() {}

    public static GitLabUserCoreWorkspacesFilterBuilder builder() {
        return new GitLabUserCoreWorkspacesFilterBuilder();
    }

    public static GitLabUserCoreWorkspacesFilterBuilder builder(final GitLabUserCoreWorkspacesFilter from) {
        return new GitLabUserCoreWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabUserCoreWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabUserCoreWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabUserCoreWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabUserCoreWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabUserCoreWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabUserCoreWorkspacesFilter build() {
        return new GitLabUserCoreWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
