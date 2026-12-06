package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestAssigneeWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabMergeRequestAssigneeWorkspacesFilterBuilder() {}

    public static GitLabMergeRequestAssigneeWorkspacesFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeWorkspacesFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeWorkspacesFilterBuilder builder(final GitLabMergeRequestAssigneeWorkspacesFilter from) {
        return new GitLabMergeRequestAssigneeWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabMergeRequestAssigneeWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestAssigneeWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabMergeRequestAssigneeWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabMergeRequestAssigneeWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabMergeRequestAssigneeWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabMergeRequestAssigneeWorkspacesFilter build() {
        return new GitLabMergeRequestAssigneeWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
