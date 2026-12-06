package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> userIds;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabQueryWorkspacesFilterBuilder() {}

    public static GitLabQueryWorkspacesFilterBuilder builder() {
        return new GitLabQueryWorkspacesFilterBuilder();
    }

    public static GitLabQueryWorkspacesFilterBuilder builder(final GitLabQueryWorkspacesFilter from) {
        return new GitLabQueryWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .userIds(from.userIds())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabQueryWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabQueryWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabQueryWorkspacesFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabQueryWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabQueryWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabQueryWorkspacesFilter build() {
        return new GitLabQueryWorkspacesFilter(ids, projectIds, actualStates, userIds, agentIds, includeActualStates);
    }
}
