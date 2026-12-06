package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabClusterAgentWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;

    private GitLabClusterAgentWorkspacesFilterBuilder() {}

    public static GitLabClusterAgentWorkspacesFilterBuilder builder() {
        return new GitLabClusterAgentWorkspacesFilterBuilder();
    }

    public static GitLabClusterAgentWorkspacesFilterBuilder builder(final GitLabClusterAgentWorkspacesFilter from) {
        return new GitLabClusterAgentWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates());
    }

    public GitLabClusterAgentWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabClusterAgentWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabClusterAgentWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabClusterAgentWorkspacesFilter build() {
        return new GitLabClusterAgentWorkspacesFilter(ids, projectIds, actualStates);
    }
}
