package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCurrentUserWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabCurrentUserWorkspacesFilterBuilder() {}

    public static GitLabCurrentUserWorkspacesFilterBuilder builder() {
        return new GitLabCurrentUserWorkspacesFilterBuilder();
    }

    public static GitLabCurrentUserWorkspacesFilterBuilder builder(final GitLabCurrentUserWorkspacesFilter from) {
        return new GitLabCurrentUserWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabCurrentUserWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabCurrentUserWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabCurrentUserWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabCurrentUserWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabCurrentUserWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabCurrentUserWorkspacesFilter build() {
        return new GitLabCurrentUserWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
