package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestAuthorWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabMergeRequestAuthorWorkspacesFilterBuilder() {}

    public static GitLabMergeRequestAuthorWorkspacesFilterBuilder builder() {
        return new GitLabMergeRequestAuthorWorkspacesFilterBuilder();
    }

    public static GitLabMergeRequestAuthorWorkspacesFilterBuilder builder(final GitLabMergeRequestAuthorWorkspacesFilter from) {
        return new GitLabMergeRequestAuthorWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabMergeRequestAuthorWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestAuthorWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabMergeRequestAuthorWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabMergeRequestAuthorWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabMergeRequestAuthorWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabMergeRequestAuthorWorkspacesFilter build() {
        return new GitLabMergeRequestAuthorWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
