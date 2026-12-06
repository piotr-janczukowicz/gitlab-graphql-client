package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestReviewerWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabMergeRequestReviewerWorkspacesFilterBuilder() {}

    public static GitLabMergeRequestReviewerWorkspacesFilterBuilder builder() {
        return new GitLabMergeRequestReviewerWorkspacesFilterBuilder();
    }

    public static GitLabMergeRequestReviewerWorkspacesFilterBuilder builder(final GitLabMergeRequestReviewerWorkspacesFilter from) {
        return new GitLabMergeRequestReviewerWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabMergeRequestReviewerWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestReviewerWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabMergeRequestReviewerWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabMergeRequestReviewerWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabMergeRequestReviewerWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabMergeRequestReviewerWorkspacesFilter build() {
        return new GitLabMergeRequestReviewerWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
